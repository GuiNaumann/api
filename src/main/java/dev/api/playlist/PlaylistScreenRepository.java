package dev.api.playlist;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PlaylistScreenRepository extends JpaRepository<PlaylistScreen, PlaylistScreenId> {
    List<PlaylistScreen> findByPlaylist_IdOrderById_Order(Long playlistId);
}
