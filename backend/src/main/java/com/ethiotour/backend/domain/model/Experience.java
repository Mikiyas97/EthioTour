package com.ethiotour.backend.domain.model;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.valueobject.CatalogSlug;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.UUID;

/**
 * Framework-independent domain model for a bookable/discoverable tourism experience.
 */
public class Experience {

    private final UUID id;
    private String slug;
    private String name;
    private String region;
    private String category;
    private UUID destinationId;
    private int durationHours;
    private BigDecimal priceUsd;
    private String summary;
    private String description;
    private String imageUrl;
    private final Instant createdAt;
    private Instant updatedAt;

    public Experience(
            UUID id,
            String slug,
            String name,
            String region,
            String category,
            UUID destinationId,
            int durationHours,
            BigDecimal priceUsd,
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
        this.destinationId = destinationId;
        this.durationHours = validatePositiveInt(durationHours, "Duration hours");
        this.priceUsd = normalizeNonNegativePrice(priceUsd, "Price USD");
        this.summary = CatalogSlug.normalizeRequiredText(summary, "Summary", 500);
        this.description = CatalogSlug.normalizeRequiredText(description, "Description", 0);
        this.imageUrl = CatalogSlug.normalizeOptionalText(imageUrl, "Image URL", 500);
        this.createdAt = createdAt != null ? createdAt : now;
        this.updatedAt = updatedAt != null ? updatedAt : this.createdAt;
    }

    public static Experience create(
            String slug,
            String name,
            String region,
            String category,
            UUID destinationId,
            int durationHours,
            BigDecimal priceUsd,
            String summary,
            String description,
            String imageUrl
    ) {
        Instant now = Instant.now();
        return new Experience(
                UUID.randomUUID(), slug, name, region, category, destinationId,
                durationHours, priceUsd, summary, description, imageUrl, now, now
        );
    }

    public void update(
            String slug,
            String name,
            String region,
            String category,
            UUID destinationId,
            int durationHours,
            BigDecimal priceUsd,
            String summary,
            String description,
            String imageUrl
    ) {
        this.slug = CatalogSlug.normalizeAndValidate(slug);
        this.name = CatalogSlug.normalizeRequiredText(name, "Name", 180);
        this.region = CatalogSlug.normalizeRequiredText(region, "Region", 100);
        this.category = CatalogSlug.normalizeRequiredText(category, "Category", 80);
        this.destinationId = destinationId;
        this.durationHours = validatePositiveInt(durationHours, "Duration hours");
        this.priceUsd = normalizeNonNegativePrice(priceUsd, "Price USD");
        this.summary = CatalogSlug.normalizeRequiredText(summary, "Summary", 500);
        this.description = CatalogSlug.normalizeRequiredText(description, "Description", 0);
        this.imageUrl = CatalogSlug.normalizeOptionalText(imageUrl, "Image URL", 500);
        this.updatedAt = Instant.now();
    }

    private static int validatePositiveInt(int value, String fieldName) {
        if (value <= 0) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, fieldName + " must be greater than zero");
        }
        return value;
    }

    private static BigDecimal normalizeNonNegativePrice(BigDecimal value, String fieldName) {
        if (value == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, fieldName + " is required");
        }
        if (value.compareTo(BigDecimal.ZERO) < 0) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, fieldName + " must not be negative");
        }
        return value.setScale(2, RoundingMode.HALF_UP);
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

    public UUID getDestinationId() {
        return destinationId;
    }

    public int getDurationHours() {
        return durationHours;
    }

    public BigDecimal getPriceUsd() {
        return priceUsd;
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
