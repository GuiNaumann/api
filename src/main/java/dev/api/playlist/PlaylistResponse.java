package dev.api.playlist;

public record PlaylistResponse(Long id, String name, Short statusCode, Boolean isActive) {}
