package isyro_backend.dto.authentication;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class VerifySignupRequest {

    @NotBlank
    private String username;

    @NotBlank
    @Pattern(regexp = "^\\d{6}$")
    private String emailOtp;
}
