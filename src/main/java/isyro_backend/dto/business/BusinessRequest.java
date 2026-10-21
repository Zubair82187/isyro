package isyro_backend.dto.business;

import isyro_backend.enums.BusinessType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.springframework.web.multipart.MultipartFile;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.Set;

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


    @Email(message = "Please enter a valid email")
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
    private String instagram;
    private String facebook;

    private LocalTime openingTime;

    private LocalTime closingTime;

    private Set<DayOfWeek> weeklyOffDays;

    private String logo;
    private String cover;
}
