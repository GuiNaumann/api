package dev.api.playlist;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record PlaylistCreateDTO(@NotBlank String name,
                                Short statusCode,
                                Boolean isActive,
                                @NotNull List<PlaylistItemDTO> items) {}
