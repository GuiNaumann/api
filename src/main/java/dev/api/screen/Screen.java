package dev.api.screen;

import dev.api.user.AppUser;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="screens")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Screen {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;

    @ManyToOne(optional=false) @JoinColumn(name="id_user")
    private AppUser user;

    @Column(nullable=false) private String name;
    @Column(name="image_url") private String imageBase64; // vamos guardar base64 aqui
    @Column(name="status_code") private Short statusCode;
    @Column(name="is_active") private Boolean isActive;
}
