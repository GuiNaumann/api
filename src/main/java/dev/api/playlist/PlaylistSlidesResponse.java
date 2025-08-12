package dev.api.playlist;

import java.util.List;

public record PlaylistSlidesResponse(Long playlistId, String name, List<SlideDTO> slides) {}
