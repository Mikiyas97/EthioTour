package com.ethiotour.backend.repository.entity;

import com.ethiotour.backend.domain.model.Destination;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "destinations")
public class DestinationEntity extends BaseCatalogEntity {

    @Column(nullable = false, unique = true, length = 32)
    private String code;

    @Column(columnDefinition = "TEXT")
    private String highlights;

    @Column(name = "best_time_to_visit", length = 150)
    private String bestTimeToVisit;

    @Column(nullable = false)
    private boolean featured;

    protected DestinationEntity() {
    }

    public static DestinationEntity fromDomain(Destination destination) {
        DestinationEntity entity = new DestinationEntity();
        entity.apply(
                destination.getId(),
                destination.getCode(),
                destination.getSlug(),
                destination.getName(),
                destination.getRegion(),
                destination.getCategory(),
                destination.getSummary(),
                destination.getDescription(),
                destination.getHighlights(),
                destination.getBestTimeToVisit(),
                destination.getImageUrl(),
                destination.isFeatured(),
                destination.getCreatedAt(),
                destination.getUpdatedAt()
        );
        return entity;
    }

    public Destination toDomain() {
        return new Destination(
                id, code, slug, name, region, category,
                summary, description, highlights, bestTimeToVisit, imageUrl, featured, createdAt, updatedAt
        );
    }

    public void apply(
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
        this.id = id;
        this.code = code;
        this.slug = slug;
        this.name = name;
        this.region = region;
        this.category = category;
        this.summary = summary;
        this.description = description;
        this.highlights = highlights;
        this.bestTimeToVisit = bestTimeToVisit;
        this.imageUrl = imageUrl;
        this.featured = featured;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public String getCode() {
        return code;
    }

    public String getHighlights() {
        return highlights;
    }

    public String getBestTimeToVisit() {
        return bestTimeToVisit;
    }

    public boolean isFeatured() {
        return featured;
    }
}
