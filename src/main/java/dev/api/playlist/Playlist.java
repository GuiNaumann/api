package dev.api.playlist;

import dev.api.user.AppUser;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="playlists")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Playlist {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;

    @ManyToOne(optional=false) @JoinColumn(name="id_user")
    private AppUser user;

    @Column(nullable=false) private String name;
    @Column(name="status_code") private Short statusCode;
    @Column(name="is_active") private Boolean isActive;
}
