package com.ethiotour.backend.repository.entity;

import com.ethiotour.backend.domain.model.FoodCulture;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "food_culture")
public class FoodCultureEntity extends BaseCatalogEntity {

    @Column(name = "item_type", nullable = false, length = 60)
    private String itemType;

    protected FoodCultureEntity() {
    }

    public static FoodCultureEntity fromDomain(FoodCulture item) {
        FoodCultureEntity entity = new FoodCultureEntity();
        entity.apply(
                item.getId(),
                item.getSlug(),
                item.getName(),
                item.getRegion(),
                item.getCategory(),
                item.getItemType(),
                item.getSummary(),
                item.getDescription(),
                item.getImageUrl(),
                item.getCreatedAt(),
                item.getUpdatedAt()
        );
        return entity;
    }

    public FoodCulture toDomain() {
        return new FoodCulture(
                id, slug, name, region, category,
                itemType, summary, description, imageUrl, createdAt, updatedAt
        );
    }

    public void apply(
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
        this.id = id;
        this.slug = slug;
        this.name = name;
        this.region = region;
        this.category = category;
        this.itemType = itemType;
        this.summary = summary;
        this.description = description;
        this.imageUrl = imageUrl;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public String getItemType() {
        return itemType;
    }
}
