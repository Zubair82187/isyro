package isyro_backend.dto.business;

import isyro_backend.enums.BusinessType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class BusinessRequest {

    // Business information
    @NonNull
    private String name;

    @NonNull
    @Enumerated(EnumType.STRING)
    private BusinessType businessType;

    @NonNull
    private String description;

    // Contact information
    @NonNull
    private String phone;


    private String email;

    // Address
    @NonNull
    private String address;

    @NonNull
    private String city;

    @NonNull
    private String state;

    @NonNull
    private String pincode;

    // Online presence
    private String whatsapp;
}
