package dev.api.user;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="\"user\"")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AppUser {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;

    @Column(name="user_name", nullable=false) private String userName;
    @Column(name="user_email", nullable=false) private String userEmail;
    @Column(name="password_hash", nullable=false) private String passwordHash;

    @Column(name="is_active") private Short isActive; // smallint
    // ... adicione outros campos se precisar usar
}
