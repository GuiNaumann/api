package dev.api.playlist;

import jakarta.persistence.Embeddable;
import lombok.*;
import java.io.Serializable;

@Embeddable
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode
public class PlaylistScreenId implements Serializable {
    private Long playlistId;
    @jakarta.persistence.Column(name="\"order\"")
    private Integer order; // 1..n
}
