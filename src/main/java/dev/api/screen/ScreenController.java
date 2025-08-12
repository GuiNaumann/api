package dev.api.screen;

import dev.api.common.CurrentUser;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/screens")
public class ScreenController {
    private final ScreenRepository repo;
    private final CurrentUser cu;

    public ScreenController(ScreenRepository repo, CurrentUser cu){ this.repo = repo; this.cu = cu; }

    @GetMapping
    public List<ScreenResponse> list(Authentication auth){
        var u = cu.require(auth);
        return repo.findByUser_Id(u.getId()).stream()
                .map(s -> new ScreenResponse(s.getId(), s.getName(), s.getImageBase64(), s.getStatusCode(), s.getIsActive()))
                .toList();
    }

    @PostMapping
    public ScreenResponse create(@Valid @RequestBody ScreenCreateDTO dto, Authentication auth){
        var u = cu.require(auth);
        var s = repo.save(Screen.builder()
                .user(u)
                .name(dto.name())
                .imageBase64(dto.imageBase64())
                .statusCode(dto.statusCode())
                .isActive(Boolean.TRUE.equals(dto.isActive()))
                .build());
        return new ScreenResponse(s.getId(), s.getName(), s.getImageBase64(), s.getStatusCode(), s.getIsActive());
    }

    @PutMapping("/{id}")
    public ScreenResponse update(@PathVariable Long id, @Valid @RequestBody ScreenCreateDTO dto, Authentication auth){
        var u = cu.require(auth);
        var s = repo.findById(id).orElseThrow();
        if (!s.getUser().getId().equals(u.getId())) throw new RuntimeException("forbidden");
        s.setName(dto.name()); s.setImageBase64(dto.imageBase64());
        s.setStatusCode(dto.statusCode()); s.setIsActive(dto.isActive());
        repo.save(s);
        return new ScreenResponse(s.getId(), s.getName(), s.getImageBase64(), s.getStatusCode(), s.getIsActive());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id, Authentication auth){
        var u = cu.require(auth);
        var s = repo.findById(id).orElseThrow();
        if (!s.getUser().getId().equals(u.getId())) throw new RuntimeException("forbidden");
        repo.delete(s);
    }
}
