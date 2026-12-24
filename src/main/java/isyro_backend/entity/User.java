package isyro_backend.entity;


import isyro_backend.enums.Authority;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    private String phone;

    private String address;

    @Column(nullable = false)
    private boolean verified = false;


    @Enumerated(EnumType.STRING)
    private Authority authority =  Authority.USER;

    @OneToOne
    @JoinColumn(name = "business_id")
    private Business business;
}
