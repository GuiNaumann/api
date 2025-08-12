package dev.api.publicapi;

import dev.api.playlist.*;
import dev.api.screen.Screen;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/public")
public class PublicPlaylistController {
    private final PlaylistRepository playlistRepo;
    private final PlaylistScreenRepository linkRepo;

    public PublicPlaylistController(PlaylistRepository playlistRepo, PlaylistScreenRepository linkRepo){
        this.playlistRepo = playlistRepo; this.linkRepo = linkRepo;
    }

    @GetMapping("/playlists/{id}/slides")
    public PlaylistSlidesResponse getSlides(@PathVariable Long id){
        var p = playlistRepo.findById(id).orElseThrow();
        var links = linkRepo.findByPlaylist_IdOrderById_Order(id);
        List<SlideDTO> slides = links.stream().map(l -> {
            Screen s = l.getScreen();
            return new SlideDTO(s.getId(), s.getName(), s.getImageBase64(), l.getId().getOrder(), l.getSeconds());
        }).toList();
        return new PlaylistSlidesResponse(p.getId(), p.getName(), slides);
    }
}
