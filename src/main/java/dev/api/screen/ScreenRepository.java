package dev.api.screen;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ScreenRepository extends JpaRepository<Screen, Long> {
    List<Screen> findByUser_Id(Long userId);
}
