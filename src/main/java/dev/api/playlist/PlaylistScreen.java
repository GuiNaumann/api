package dev.api.playlist;

import dev.api.screen.Screen;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="playlist_screens")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PlaylistScreen {
    @EmbeddedId
    private PlaylistScreenId id;

    @ManyToOne @MapsId("playlistId") @JoinColumn(name="playlist_id")
    private Playlist playlist;

    @ManyToOne @JoinColumn(name="screen_id")
    private Screen screen;

    @Column(nullable=false) private Integer seconds;
}

