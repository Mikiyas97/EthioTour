package com.ethiotour.backend.domain.model;

import com.ethiotour.backend.domain.valueobject.CatalogSlug;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Framework-independent domain model for an event or festival catalog entry.
 */
public class EventFestival {

    private final UUID id;
    private String slug;
    private String name;
    private String region;
    private String category;
    private String eventMonth;
    private LocalDate eventDate;
    private String location;
    private String summary;
    private String description;
    private String imageUrl;
    private final Instant createdAt;
    private Instant updatedAt;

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
        Instant now = Instant.now();
        this.id = id != null ? id : UUID.randomUUID();
        this.slug = CatalogSlug.normalizeAndValidate(slug);
        this.name = CatalogSlug.normalizeRequiredText(name, "Name", 180);
        this.region = CatalogSlug.normalizeRequiredText(region, "Region", 100);
        this.category = CatalogSlug.normalizeRequiredText(category, "Category", 80);
        this.eventMonth = CatalogSlug.normalizeRequiredText(eventMonth, "Event month", 40);
        this.eventDate = eventDate;
        this.location = CatalogSlug.normalizeRequiredText(location, "Location", 180);
        this.summary = CatalogSlug.normalizeRequiredText(summary, "Summary", 500);
        this.description = CatalogSlug.normalizeRequiredText(description, "Description", 0);
        this.imageUrl = CatalogSlug.normalizeOptionalText(imageUrl, "Image URL", 500);
        this.createdAt = createdAt != null ? createdAt : now;
        this.updatedAt = updatedAt != null ? updatedAt : this.createdAt;
    }

    public static EventFestival create(
            String slug,
            String name,
            String region,
            String category,
            String eventMonth,
            LocalDate eventDate,
            String location,
            String summary,
            String description,
            String imageUrl
    ) {
        Instant now = Instant.now();
        return new EventFestival(
                UUID.randomUUID(), slug, name, region, category,
                eventMonth, eventDate, location, summary, description, imageUrl, now, now
        );
    }

    public void update(
            String slug,
            String name,
            String region,
            String category,
            String eventMonth,
            LocalDate eventDate,
            String location,
            String summary,
            String description,
            String imageUrl
    ) {
        this.slug = CatalogSlug.normalizeAndValidate(slug);
        this.name = CatalogSlug.normalizeRequiredText(name, "Name", 180);
        this.region = CatalogSlug.normalizeRequiredText(region, "Region", 100);
        this.category = CatalogSlug.normalizeRequiredText(category, "Category", 80);
        this.eventMonth = CatalogSlug.normalizeRequiredText(eventMonth, "Event month", 40);
        this.eventDate = eventDate;
        this.location = CatalogSlug.normalizeRequiredText(location, "Location", 180);
        this.summary = CatalogSlug.normalizeRequiredText(summary, "Summary", 500);
        this.description = CatalogSlug.normalizeRequiredText(description, "Description", 0);
        this.imageUrl = CatalogSlug.normalizeOptionalText(imageUrl, "Image URL", 500);
        this.updatedAt = Instant.now();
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
