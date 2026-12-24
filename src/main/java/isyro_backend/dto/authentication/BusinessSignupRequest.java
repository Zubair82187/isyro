package isyro_backend.dto.authentication;

import isyro_backend.enums.BusinessType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class BusinessSignupRequest {

    @NotBlank
    @Email
    @Size(min = 3, max = 50)
    private String username;

    @NotBlank
    @Size(min = 8, max = 72)
    private String password;

    @NotBlank
    private String name;

    private BusinessType businessType;
    private String description;
    // Optional contact email for the business profile; username is the account email/login.
    @Email
    private String contactEmail;
    private String mobileNumber;
    private String address;
    private String city;
    private String state;
    private String pincode;
    private String website;
    private String instagram;
    private String whatsapp;
}
