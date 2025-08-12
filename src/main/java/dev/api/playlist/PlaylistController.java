package dev.api.playlist;

import dev.api.common.CurrentUser;
import dev.api.screen.ScreenRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController @RequestMapping("/api/playlists")
public class PlaylistController {
    private final PlaylistRepository repo;
    private final PlaylistScreenRepository linkRepo;
    private final ScreenRepository screenRepo;
    private final CurrentUser cu;

    public PlaylistController(PlaylistRepository repo, PlaylistScreenRepository linkRepo, ScreenRepository screenRepo, CurrentUser cu){
        this.repo = repo; this.linkRepo = linkRepo; this.screenRepo = screenRepo; this.cu = cu;
    }

    @GetMapping
    public List<PlaylistResponse> list(Authentication auth){
        var u = cu.require(auth);
        return repo.findByUser_Id(u.getId()).stream()
                .map(p -> new PlaylistResponse(p.getId(), p.getName(), p.getStatusCode(), p.getIsActive()))
                .toList();
    }

    @PostMapping @Transactional
    public PlaylistResponse create(@Valid @RequestBody PlaylistCreateDTO dto, Authentication auth){
        var u = cu.require(auth);
        var p = repo.save(Playlist.builder()
                .user(u).name(dto.name())
                .statusCode(dto.statusCode()).isActive(Boolean.TRUE.equals(dto.isActive()))
                .build());

        upsertItems(p, dto.items());
        return new PlaylistResponse(p.getId(), p.getName(), p.getStatusCode(), p.getIsActive());
    }

    @PutMapping("/{id}") @Transactional
    public PlaylistResponse update(@PathVariable Long id, @Valid @RequestBody PlaylistCreateDTO dto, Authentication auth){
        var u = cu.require(auth);
        var p = repo.findById(id).orElseThrow();
        if (!p.getUser().getId().equals(u.getId())) throw new RuntimeException("forbidden");

        p.setName(dto.name()); p.setStatusCode(dto.statusCode()); p.setIsActive(dto.isActive());
        repo.save(p);

        // reset & re-add (simples e consistente com PK (playlist_id, order))
        var existing = linkRepo.findByPlaylist_IdOrderById_Order(p.getId());
        linkRepo.deleteAll(existing);
        upsertItems(p, dto.items());

        return new PlaylistResponse(p.getId(), p.getName(), p.getStatusCode(), p.getIsActive());
    }

    @DeleteMapping("/{id}") @Transactional
    public void delete(@PathVariable Long id, Authentication auth){
        var u = cu.require(auth);
        var p = repo.findById(id).orElseThrow();
        if (!p.getUser().getId().equals(u.getId())) throw new RuntimeException("forbidden");
        // cascade on delete já remove os itens
        repo.delete(p);
    }

    private void upsertItems(Playlist p, List<PlaylistItemDTO> items){
        for (var it : items){
            var screen = screenRepo.findById(it.screenId()).orElseThrow();
            var id = new PlaylistScreenId(p.getId(), it.order());
            linkRepo.save(PlaylistScreen.builder()
                    .id(id).playlist(p).screen(screen)
                    .seconds(it.seconds()).build());
        }
    }
}
