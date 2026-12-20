package com.ethiotour.backend.domain.model;

import com.ethiotour.backend.domain.valueobject.CatalogSlug;

import java.time.Instant;
import java.util.Locale;
import java.util.UUID;

/**
 * Framework-independent domain model for a tourism destination catalog entry.
 */
public class Destination {

    private final UUID id;
    private String code;
    private String slug;
    private String name;
    private String region;
    private String category;
    private String summary;
    private String description;
    private String highlights;
    private String bestTimeToVisit;
    private String imageUrl;
    private boolean featured;
    private final Instant createdAt;
    private Instant updatedAt;

    public Destination(
            UUID id,
            String code,
            String slug,
            String name,
            String region,
            String category,
            String summary,
            String description,
            String highlights,
            String bestTimeToVisit,
            String imageUrl,
            boolean featured,
            Instant createdAt,
            Instant updatedAt
    ) {
        Instant now = Instant.now();
        this.id = id != null ? id : UUID.randomUUID();
        this.code = normalizeCode(code);
        this.slug = CatalogSlug.normalizeAndValidate(slug);
        this.name = CatalogSlug.normalizeRequiredText(name, "Name", 180);
        this.region = CatalogSlug.normalizeRequiredText(region, "Region", 100);
        this.category = CatalogSlug.normalizeRequiredText(category, "Category", 80);
        this.summary = CatalogSlug.normalizeRequiredText(summary, "Summary", 500);
        this.description = CatalogSlug.normalizeRequiredText(description, "Description", 0);
        this.highlights = CatalogSlug.normalizeOptionalText(highlights, "Highlights", 0);
        this.bestTimeToVisit = CatalogSlug.normalizeOptionalText(bestTimeToVisit, "Best time to visit", 150);
        this.imageUrl = CatalogSlug.normalizeOptionalText(imageUrl, "Image URL", 500);
        this.featured = featured;
        this.createdAt = createdAt != null ? createdAt : now;
        this.updatedAt = updatedAt != null ? updatedAt : this.createdAt;
    }

    public static Destination create(
            String code,
            String slug,
            String name,
            String region,
            String category,
            String summary,
            String description,
            String highlights,
            String bestTimeToVisit,
            String imageUrl,
            boolean featured
    ) {
        Instant now = Instant.now();
        return new Destination(
                UUID.randomUUID(), code, slug, name, region, category,
                summary, description, highlights, bestTimeToVisit, imageUrl, featured, now, now
        );
    }

    public void update(
            String code,
            String slug,
            String name,
            String region,
            String category,
            String summary,
            String description,
            String highlights,
            String bestTimeToVisit,
            String imageUrl,
            boolean featured
    ) {
        this.code = normalizeCode(code);
        this.slug = CatalogSlug.normalizeAndValidate(slug);
        this.name = CatalogSlug.normalizeRequiredText(name, "Name", 180);
        this.region = CatalogSlug.normalizeRequiredText(region, "Region", 100);
        this.category = CatalogSlug.normalizeRequiredText(category, "Category", 80);
        this.summary = CatalogSlug.normalizeRequiredText(summary, "Summary", 500);
        this.description = CatalogSlug.normalizeRequiredText(description, "Description", 0);
        this.highlights = CatalogSlug.normalizeOptionalText(highlights, "Highlights", 0);
        this.bestTimeToVisit = CatalogSlug.normalizeOptionalText(bestTimeToVisit, "Best time to visit", 150);
        this.imageUrl = CatalogSlug.normalizeOptionalText(imageUrl, "Image URL", 500);
        this.featured = featured;
        this.updatedAt = Instant.now();
    }

    private static String normalizeCode(String rawCode) {
        return CatalogSlug.normalizeRequiredText(rawCode, "Code", 32).toUpperCase(Locale.ROOT);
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

    public String getHighlights() {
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
