package com.ethiotour.backend.domain.model;

import java.util.List;
import java.util.UUID;

/**
 * Framework-agnostic domain model representing a reference travel guide section.
 */
public record TravelGuideSection(
        UUID id,
        String slug,
        String title,
        String summary,
        List<String> points,
        int sortOrder
) {
    public TravelGuideSection {
        points = points == null ? List.of() : List.copyOf(points);
    }
}
