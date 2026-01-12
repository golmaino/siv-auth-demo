package at.fhburgenland.siv.sivauth.user;

import at.fhburgenland.siv.sivauth.security.HashAlgorithm;
import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "users", uniqueConstraints = {
        @UniqueConstraint(name = "uk_users_email", columnNames = "email")
})
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 320)
    private String email;

    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private HashAlgorithm algorithm;

    protected User() {
        // JPA
    }

    public User(String email, String passwordHash, HashAlgorithm algorithm) {
        this.email = email;
        this.passwordHash = passwordHash;
        this.algorithm = algorithm;
    }

    public HashAlgorithm getAlgorithm() {
        return algorithm;
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setEmail(String email) {
        this.email = email == null ? null : email.toLowerCase().trim();
    }


    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }
}
