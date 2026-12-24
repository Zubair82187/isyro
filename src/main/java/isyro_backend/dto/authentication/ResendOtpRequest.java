package isyro_backend.dto.authentication;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class ResendOtpRequest {

    @NotBlank
    private String username;

    @NotBlank
    @Pattern(regexp = "^EMAIL$", flags = Pattern.Flag.CASE_INSENSITIVE,
            message = "Only email verification codes can be resent")
    private String channel;
}
