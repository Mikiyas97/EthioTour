package com.ethiotour.backend.domain.model;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * Framework-agnostic Ethiopian tourism destination domain model.
 */
public class Destination {

    private final UUID id;
    private final String code;
    private final String slug;
    private final String name;
    private final String region;
    private final String category;
    private final String summary;
    private final String description;
    private final List<String> highlights;
    private final String bestTimeToVisit;
    private final String imageUrl;
    private final boolean featured;
    private final Instant createdAt;
    private final Instant updatedAt;

    public Destination(
            UUID id,
            String code,
            String slug,
            String name,
            String region,
            String category,
            String summary,
            String description,
            List<String> highlights,
            String bestTimeToVisit,
            String imageUrl,
            boolean featured,
            Instant createdAt,
            Instant updatedAt
    ) {
        this.id = id;
        this.code = code;
        this.slug = slug;
        this.name = name;
        this.region = region;
        this.category = category;
        this.summary = summary;
        this.description = description;
        this.highlights = highlights == null ? List.of() : List.copyOf(highlights);
        this.bestTimeToVisit = bestTimeToVisit;
        this.imageUrl = imageUrl;
        this.featured = featured;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getSlug() {
        return slug;
    }

    public String getName() {
        return name;
    }

    public String getRegion() {
        return region;
    }

    public String getCategory() {
        return category;
    }

    public String getSummary() {
        return summary;
    }

    public String getDescription() {
        return description;
    }

    public List<String> getHighlights() {
        return highlights;
    }

    public String getBestTimeToVisit() {
        return bestTimeToVisit;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public boolean isFeatured() {
        return featured;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
