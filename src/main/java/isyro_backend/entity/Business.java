package isyro_backend.entity;


import isyro_backend.enums.BusinessType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.Set;

@Entity
@Data
@Table(name = "businesses")
@AllArgsConstructor
@NoArgsConstructor
public class Business {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    // Business information
    @NonNull
    @Column(nullable = false)
    private String name;

    @NonNull
    @Enumerated(EnumType.STRING)
    @Column(name = "business_type")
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
    private String instagram;
    private String facebook;

    // Store hours
    private LocalTime openingTime;

    private LocalTime closingTime;

    @ElementCollection(targetClass = DayOfWeek.class)
    @CollectionTable(name = "weekly_off_days", joinColumns = @JoinColumn(name = "business_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "off_day", nullable = false)
    private Set<DayOfWeek> weeklyOffDays;

    private String logo;
    private String cover;
}