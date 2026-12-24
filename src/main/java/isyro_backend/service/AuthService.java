package isyro_backend.service;

import isyro_backend.dto.authentication.LoginRequest;
import isyro_backend.dto.authentication.LoginResponse;
import isyro_backend.dto.authentication.ResendOtpRequest;
import isyro_backend.dto.authentication.UserSignupRequest;
import isyro_backend.dto.authentication.VerifySignupRequest;
import isyro_backend.entity.Business;
import isyro_backend.entity.OtpChallenge;
import isyro_backend.entity.User;
import isyro_backend.enums.Authority;
import isyro_backend.exceptions.BusinessAlreadyExistsException;
import isyro_backend.exceptions.InvalidCredentialsException;
import isyro_backend.exceptions.NotFoundException;
import isyro_backend.mapper.UserMapper;
import isyro_backend.otp_service.OtpDeliveryService;
import isyro_backend.repository.AuthRepository;
import isyro_backend.repository.BusinessRepository;
import isyro_backend.repository.OtpChallengeRepository;
import isyro_backend.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Locale;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private static final Duration OTP_LIFETIME = Duration.ofMinutes(10);
    private static final Duration OTP_RESEND_COOLDOWN = Duration.ofSeconds(60);
    private static final Duration OTP_SEND_LIMIT_COOLDOWN = Duration.ofHours(1);
    private static final int MAX_OTP_ATTEMPTS = 5;
    private static final int MAX_OTP_SENDS = 5;

    private final AuthRepository authRepository;
    private final BusinessRepository businessRepository;
    private final OtpChallengeRepository otpChallengeRepository;
    private final UserMapper userMapper;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final List<OtpDeliveryService> otpDeliveryServices;
    private final SecureRandom secureRandom = new SecureRandom();

    @Value("${jwt.expiration}")
    private long jwtExpirationMs;

    @Transactional
    public void signup(UserSignupRequest request, Authority authority) {
        User user = userMapper.toUser(request);
        if (authority == null) {
            throw new NotFoundException("Authority not found");
        }
        user.setAuthority(authority);

        String username = user.getUsername().trim().toLowerCase(Locale.ROOT);
        user.setUsername(username);
        if (authRepository.existsByUsername(username)) {
            throw new BusinessAlreadyExistsException("Username already exists");
        }

        if (authority == Authority.BUSINESS) {
            Business business = new Business();
            business.setName(request.getName());
            log.info("business created for user :{}", user.getUsername());
            Business savedBusiness = businessRepository.save(business);
            user.setBusiness(savedBusiness);
            log.info("user created for user :{}", user.getUsername());
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        authRepository.save(user);

        if (authority == Authority.ADMIN) {
            return;
        }

        OtpChallenge challenge = new OtpChallenge();
        challenge.setUsername(user.getUsername());
        sendNewEmailCode(user, challenge, Instant.now());
        otpChallengeRepository.save(challenge);
    }

    @Transactional(noRollbackFor = InvalidCredentialsException.class)
    public void verifySignup(VerifySignupRequest request) {
        OtpChallenge challenge = otpChallengeRepository.findByUsernameForUpdate(request.getUsername())
                .orElseThrow(() -> new InvalidCredentialsException("No active verification code for this account"));

        Instant now = Instant.now();
        if (challenge.getEmailExpiresAt() == null || !challenge.getEmailExpiresAt().isAfter(now)) {
            throw new InvalidCredentialsException("Verification code has expired; request a new code");
        }
        if (challenge.getEmailAttempts() >= MAX_OTP_ATTEMPTS) {
            throw new InvalidCredentialsException("Too many incorrect codes; request a new code");
        }
        if (!passwordEncoder.matches(request.getEmailOtp(), challenge.getEmailCodeHash())) {
            challenge.setEmailAttempts(challenge.getEmailAttempts() + 1);
            otpChallengeRepository.save(challenge);
            throw new InvalidCredentialsException("Invalid verification code");
        }

        User user = authRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new InvalidCredentialsException("Account not found"));
        user.setVerified(true);
        authRepository.save(user);
        otpChallengeRepository.delete(challenge);
    }

    @Transactional
    public void resendOtp(ResendOtpRequest request) {
        if (!"EMAIL".equalsIgnoreCase(request.getChannel())) {
            throw new IllegalArgumentException("Only email verification codes can be resent");
        }

        User user = authRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new InvalidCredentialsException("Account not found"));
        if (user.isVerified()) {
            throw new IllegalArgumentException("Account is already verified");
        }

        OtpChallenge challenge = otpChallengeRepository.findByUsernameForUpdate(user.getUsername())
                .orElseThrow(() -> new InvalidCredentialsException("No pending verification for this account"));
        Instant now = Instant.now();
        if (challenge.getEmailSendCount() >= MAX_OTP_SENDS) {
            Instant limitResetAt = challenge.getEmailLastSentAt().plus(OTP_SEND_LIMIT_COOLDOWN);
            if (limitResetAt.isAfter(now)) {
                throw new IllegalArgumentException("Maximum OTP requests reached; try again after one hour");
            }
            challenge.setEmailSendCount(0);
        }
        if (challenge.getEmailLastSentAt() != null
                && challenge.getEmailLastSentAt().plus(OTP_RESEND_COOLDOWN).isAfter(now)) {
            throw new IllegalArgumentException("Please wait before requesting another code");
        }

        sendNewEmailCode(user, challenge, now);
        otpChallengeRepository.save(challenge);
    }

    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest request) {
        User user = authRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid username"));
        if (!user.isVerified()) {
            throw new InvalidCredentialsException("Verify your email address before logging in");
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new InvalidCredentialsException("Invalid password");
        }

        LoginResponse response = userMapper.toLoginResponse(user);
        response.setAccessToken(jwtUtil.generateToken(user.getUsername()));
        response.setTokenType("Bearer");
        response.setExpiresIn(jwtExpirationMs / 1000);
        return response;
    }

    private void sendNewEmailCode(User user, OtpChallenge challenge, Instant now) {
        OtpDeliveryService emailDelivery = otpDeliveryServices.stream()
                .filter(service -> service.supports(OtpDeliveryService.Channel.EMAIL))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Email OTP delivery is not configured"));

        String otp = String.format("%06d", secureRandom.nextInt(1_000_000));
        challenge.setEmailCodeHash(passwordEncoder.encode(otp));
        challenge.setEmailExpiresAt(now.plus(OTP_LIFETIME));
        challenge.setEmailLastSentAt(now);
        challenge.setEmailAttempts(1);
        challenge.setEmailSendCount(challenge.getEmailSendCount() + 1);

        emailDelivery.send(user.getUsername(), otp);
    }
}
