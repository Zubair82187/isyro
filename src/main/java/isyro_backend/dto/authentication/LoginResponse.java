package isyro_backend.dto.authentication;


import isyro_backend.enums.BusinessType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponse {

    private long id;
    private String username;
    private String name;
    private BusinessType businessType;
    private String description;

    private String phone;
    private String email;

    private String address;
    private String city;
    private String state;
    private String pincode;

    private String website;
    private String instagram;
    private String whatsapp;
}