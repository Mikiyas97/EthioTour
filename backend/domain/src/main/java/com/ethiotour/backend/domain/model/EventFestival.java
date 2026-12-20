package com.ethiotour.backend.domain.model;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Framework-agnostic Ethiopian event and festival domain model.
 */
public class EventFestival {

    private final UUID id;
    private final String slug;
    private final String name;
    private final String region;
    private final String category;
    private final String eventMonth;
    private final LocalDate eventDate;
    private final String location;
    private final String summary;
    private final String description;
    private final String imageUrl;
    private final Instant createdAt;
    private final Instant updatedAt;

    public EventFestival(
            UUID id,
            String slug,
            String name,
            String region,
            String category,
            String eventMonth,
            LocalDate eventDate,
            String location,
            String summary,
            String description,
            String imageUrl,
            Instant createdAt,
            Instant updatedAt
    ) {
        this.id = id;
        this.slug = slug;
        this.name = name;
        this.region = region;
        this.category = category;
        this.eventMonth = eventMonth;
        this.eventDate = eventDate;
        this.location = location;
        this.summary = summary;
        this.description = description;
        this.imageUrl = imageUrl;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getId() {
        return id;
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

    public String getEventMonth() {
        return eventMonth;
    }

    public LocalDate getEventDate() {
        return eventDate;
    }

    public String getLocation() {
        return location;
    }

    public String getSummary() {
        return summary;
    }

    public String getDescription() {
        return description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
