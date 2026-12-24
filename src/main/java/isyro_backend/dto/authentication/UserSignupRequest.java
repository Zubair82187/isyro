package isyro_backend.dto.authentication;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserSignupRequest {

    @NotNull(message = "Name can not be null")
    private String name;

    @NotNull(message = "username can not be null")
    @Email
    @Size(min = 3, max = 50)
    private String username;

    @NotNull(message = "password can not be null")
    @Size(min = 8, max = 72)
    private String password;

    private String phone;
    private String address;
}
