package isyro_backend.dto.business;

import isyro_backend.enums.BusinessType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BusinessResponse {
    private long id;
    private String name;
    private BusinessType businessType;
    private String description;
    private String phone;
    private String email;
    private String address;
    private String city;
    private String state;
    private String pincode;
    private String whatsapp;
    private LocalTime openingTime;
    private LocalTime closingTime;
    private Set<DayOfWeek> weeklyOffDays;
    private String logo;
    private String cover;
}
