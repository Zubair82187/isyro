package isyro_backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "otp_challenge", uniqueConstraints =
        @UniqueConstraint(name = "uk_otp_challenge_username", columnNames = "username"))
@Getter
@Setter
@NoArgsConstructor
public class OtpChallenge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false)
    private String emailCodeHash;


    @Column(nullable = false)
    private Instant emailExpiresAt;


    @Column(nullable = false)
    private Instant emailLastSentAt;


    @Column(nullable = false)
    private int emailAttempts = 0;

    @Column(nullable = false)
    private int emailSendCount = 0;

}
