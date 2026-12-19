package com.ethiotour.backend.repository.entity;

import com.ethiotour.backend.domain.enums.ItineraryStatus;
import com.ethiotour.backend.domain.enums.PreferredCurrency;
import com.ethiotour.backend.domain.model.Itinerary;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

/**
 * JPA entity mapping the {@code itineraries} table.
 */
@Entity
@Table(name = "itineraries")
public class ItineraryEntity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(name = "user_id", nullable = false, updatable = false)
    private UUID userId;

    @Column(nullable = false, length = 180)
    private String title;

    @Column(length = 1000)
    private String description;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "preferred_currency", nullable = false, length = 10)
    private PreferredCurrency preferredCurrency;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 32)
    private ItineraryStatus status;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected ItineraryEntity() {
    }

    public static ItineraryEntity fromDomain(Itinerary itinerary) {
        ItineraryEntity entity = new ItineraryEntity();
        entity.id = itinerary.getId();
        entity.userId = itinerary.getUserId();
        entity.title = itinerary.getTitle();
        entity.description = itinerary.getDescription();
        entity.startDate = itinerary.getStartDate();
        entity.endDate = itinerary.getEndDate();
        entity.preferredCurrency = itinerary.getPreferredCurrency();
        entity.status = itinerary.getStatus();
        entity.createdAt = itinerary.getCreatedAt();
        entity.updatedAt = itinerary.getUpdatedAt();
        return entity;
    }

    public Itinerary toDomain() {
        return new Itinerary(
                id,
                userId,
                title,
                description,
                startDate,
                endDate,
                preferredCurrency,
                status,
                createdAt,
                updatedAt
        );
    }
}
