package com.ethiotour.backend.repository.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

import java.time.Instant;
import java.util.UUID;

/**
 * Shared catalog persistence columns across tourism content tables.
 */
@MappedSuperclass
public abstract class BaseCatalogEntity {

    @Id
    @Column(nullable = false, updatable = false)
    protected UUID id;

    @Column(nullable = false, unique = true, length = 150)
    protected String slug;

    @Column(nullable = false, length = 180)
    protected String name;

    @Column(nullable = false, length = 100)
    protected String region;

    @Column(nullable = false, length = 80)
    protected String category;

    @Column(nullable = false, length = 500)
    protected String summary;

    @Column(nullable = false, columnDefinition = "TEXT")
    protected String description;

    @Column(name = "image_url", length = 500)
    protected String imageUrl;

    @Column(name = "created_at", nullable = false, updatable = false)
    protected Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    protected Instant updatedAt;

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
