package dev.api.screen;

public record ScreenResponse(
        Long id,
        String name,
        String imageBase64,
        Short statusCode,
        Boolean isActive
) {}
