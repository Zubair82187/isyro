package isyro_backend.entity;


import isyro_backend.enums.Availability;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private Long price;

    @Column(nullable = false)
    private List<String> images;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Availability availability;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "business", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Business business;
}
