package com.ethiotour.backend.repository.entity;

import com.ethiotour.backend.domain.model.Destination;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.Arrays;
import java.util.List;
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

    public static DestinationEntity fromDomain(Destination destination) {
        DestinationEntity entity = new DestinationEntity();
        String joinedHighlights = destination.getHighlights().isEmpty()
                ? null
                : String.join(",", destination.getHighlights());
        entity.apply(
                destination.getId(),
                destination.getCode(),
                destination.getSlug(),
                destination.getName(),
                destination.getRegion(),
                destination.getCategory(),
                destination.getSummary(),
                destination.getDescription(),
                joinedHighlights,
                destination.getBestTimeToVisit(),
                destination.getImageUrl(),
                destination.isFeatured(),
                destination.getCreatedAt(),
                destination.getUpdatedAt()
        );
        return entity;
    }

    public Destination toDomain() {
        List<String> parsedHighlights = (highlights == null || highlights.isBlank())
                ? List.of()
                : Arrays.stream(highlights.split(","))
                        .map(String::trim)
                        .filter(item -> !item.isEmpty())
                        .toList();
        return new Destination(
                id,
                code,
                slug,
                name,
                region,
                category,
                summary,
                description,
                parsedHighlights,
                bestTimeToVisit,
                imageUrl,
                featured,
                createdAt,
                updatedAt
        );
    }
}
