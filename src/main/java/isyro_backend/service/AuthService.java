package isyro_backend.service;


import isyro_backend.dto.authentication.LoginRequest;
import isyro_backend.dto.authentication.LoginResponse;
import isyro_backend.dto.authentication.SignupRequest;
import isyro_backend.entity.User;
import isyro_backend.exceptions.BusinessAlreadyExistsException;
import isyro_backend.exceptions.InvalidCredentialsException;
import isyro_backend.mapper.UserMapper;
import isyro_backend.repository.AuthRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthService {

    private final AuthRepository authRepository;
    private final UserMapper userMapper;
    private final BCryptPasswordEncoder passwordEncoder;


    // SIGN UP
    public void signup(SignupRequest request) {

        if (authRepository.existsByUsername(request.getUsername())) {
            throw new BusinessAlreadyExistsException(
                    "Username already exists"
            );
        }

        if (request.getEmail() != null &&
                authRepository.existsByEmail(request.getEmail())) {

            throw new BusinessAlreadyExistsException(
                    "Email already exists"
            );
        }

        User user = userMapper.toEntity(request);

        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        authRepository.save(user);
    }


    // SIGN IN
    public LoginResponse signin(LoginRequest request) {

        User business = authRepository
                .findByUsername(request.getUsername())
                .orElseThrow(() ->
                        new InvalidCredentialsException(
                                "Invalid username or password"
                        )
                );

        if (!passwordEncoder.matches(
                request.getPassword(),
                business.getPassword()
        )) {
            throw new InvalidCredentialsException(
                    "Invalid username or password"
            );
        }

        return userMapper.toLoginResponse(business);
    }
}