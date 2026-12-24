package isyro_backend.controller;

import isyro_backend.dto.authentication.LoginRequest;
import isyro_backend.dto.authentication.LoginResponse;
import isyro_backend.dto.authentication.ResendOtpRequest;
import isyro_backend.dto.authentication.UserSignupRequest;
import isyro_backend.dto.authentication.VerifySignupRequest;
import isyro_backend.enums.Authority;
import isyro_backend.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Slf4j
@RestController
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/user/register")
    public ResponseEntity<Map<String, String>> signup(@RequestBody UserSignupRequest request) {
        authService.signup(request, Authority.USER);
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(Map.of("message", "Verification code sent to the account email"));
    }

    @PostMapping("/business/register")
    public ResponseEntity<Map<String, String>> registerBusiness(@Valid @RequestBody UserSignupRequest request) {
        authService.signup(request, Authority.BUSINESS);
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(Map.of("message", "Verification code sent to the account email"));
    }

    @PostMapping("/admin/register")
    public ResponseEntity<Map<String, String>> registerAdmin(@Valid @RequestBody UserSignupRequest request) {
        authService.signup(request, Authority.ADMIN);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message", "Admin account registered"));
    }

    @PostMapping("/user/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @PostMapping("/user/verify")
    public ResponseEntity<Map<String, String>> verify(@Valid @RequestBody VerifySignupRequest request) {
        authService.verifySignup(request);
        return ResponseEntity.ok(Map.of("message", "Email address verified. You can now log in."));
    }

    @PostMapping("/user/resendOTP")
    public ResponseEntity<Map<String, String>> resendOtp(@Valid @RequestBody ResendOtpRequest request) {
        authService.resendOtp(request);
        return ResponseEntity.ok(Map.of("message", "Verification code sent by email"));
    }
}
