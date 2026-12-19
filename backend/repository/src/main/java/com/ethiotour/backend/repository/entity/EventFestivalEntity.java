package com.ethiotour.backend.repository.entity;

import com.ethiotour.backend.domain.model.EventFestival;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "events_festivals")
public class EventFestivalEntity extends BaseCatalogEntity {

    @Column(name = "event_month", nullable = false, length = 40)
    private String eventMonth;

    @Column(name = "event_date")
    private LocalDate eventDate;

    @Column(nullable = false, length = 180)
    private String location;

    protected EventFestivalEntity() {
    }

    public void apply(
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

    public String getEventMonth() {
        return eventMonth;
    }

    public LocalDate getEventDate() {
        return eventDate;
    }

    public String getLocation() {
        return location;
    }

    public static EventFestivalEntity fromDomain(EventFestival event) {
        EventFestivalEntity entity = new EventFestivalEntity();
        entity.apply(
                event.getId(),
                event.getSlug(),
                event.getName(),
                event.getRegion(),
                event.getCategory(),
                event.getEventMonth(),
                event.getEventDate(),
                event.getLocation(),
                event.getSummary(),
                event.getDescription(),
                event.getImageUrl(),
                event.getCreatedAt(),
                event.getUpdatedAt()
        );
        return entity;
    }

    public EventFestival toDomain() {
        return new EventFestival(
                id,
                slug,
                name,
                region,
                category,
                eventMonth,
                eventDate,
                location,
                summary,
                description,
                imageUrl,
                createdAt,
                updatedAt
        );
    }
}
