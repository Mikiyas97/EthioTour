package com.ethiotour.backend.domain.model;

import com.ethiotour.backend.domain.valueobject.CatalogSlug;

import java.time.Instant;
import java.util.UUID;

/**
 * Framework-independent domain model for a food and culture catalog entry.
 */
public class FoodCulture {

    private final UUID id;
    private String slug;
    private String name;
    private String region;
    private String category;
    private String itemType;
    private String summary;
    private String description;
    private String imageUrl;
    private final Instant createdAt;
    private Instant updatedAt;

    public FoodCulture(
            UUID id,
            String slug,
            String name,
            String region,
            String category,
            String itemType,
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
        this.itemType = CatalogSlug.normalizeRequiredText(itemType, "Item type", 60);
        this.summary = CatalogSlug.normalizeRequiredText(summary, "Summary", 500);
        this.description = CatalogSlug.normalizeRequiredText(description, "Description", 0);
        this.imageUrl = CatalogSlug.normalizeOptionalText(imageUrl, "Image URL", 500);
        this.createdAt = createdAt != null ? createdAt : now;
        this.updatedAt = updatedAt != null ? updatedAt : this.createdAt;
    }

    public static FoodCulture create(
            String slug,
            String name,
            String region,
            String category,
            String itemType,
            String summary,
            String description,
            String imageUrl
    ) {
        Instant now = Instant.now();
        return new FoodCulture(
                UUID.randomUUID(), slug, name, region, category,
                itemType, summary, description, imageUrl, now, now
        );
    }

    public void update(
            String slug,
            String name,
            String region,
            String category,
            String itemType,
            String summary,
            String description,
            String imageUrl
    ) {
        this.slug = CatalogSlug.normalizeAndValidate(slug);
        this.name = CatalogSlug.normalizeRequiredText(name, "Name", 180);
        this.region = CatalogSlug.normalizeRequiredText(region, "Region", 100);
        this.category = CatalogSlug.normalizeRequiredText(category, "Category", 80);
        this.itemType = CatalogSlug.normalizeRequiredText(itemType, "Item type", 60);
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

    public String getItemType() {
        return itemType;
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
