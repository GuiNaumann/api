package dev.api.playlist;

import jakarta.validation.constraints.NotNull;

public record PlaylistItemDTO(@NotNull Long screenId,
                              @NotNull Integer order,
                              @NotNull Integer seconds) {}
