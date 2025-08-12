package dev.api.screen;

import jakarta.validation.constraints.NotBlank;

public record ScreenCreateDTO(
        @NotBlank String name,
        @NotBlank String imageBase64,
        Short statusCode,
        Boolean isActive
) {}
