package com.ethiotour.backend.repository.entity;

import com.ethiotour.backend.domain.model.ItineraryDay;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

/**
 * JPA entity mapping the {@code itinerary_days} table.
 */
@Entity
@Table(name = "itinerary_days")
public class ItineraryDayEntity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(name = "itinerary_id", nullable = false, updatable = false)
    private UUID itineraryId;

    @Column(name = "day_number", nullable = false)
    private int dayNumber;

    @Column(name = "day_date", nullable = false)
    private LocalDate dayDate;

    @Column(nullable = false, length = 180)
    private String title;

    @Column(length = 180)
    private String location;

    @Column(length = 2000)
    private String notes;

    @Column(name = "destination_id")
    private UUID destinationId;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected ItineraryDayEntity() {
    }

    public static ItineraryDayEntity fromDomain(ItineraryDay day) {
        ItineraryDayEntity entity = new ItineraryDayEntity();
        entity.id = day.getId();
        entity.itineraryId = day.getItineraryId();
        entity.dayNumber = day.getDayNumber();
        entity.dayDate = day.getDayDate();
        entity.title = day.getTitle();
        entity.location = day.getLocation();
        entity.notes = day.getNotes();
        entity.destinationId = day.getDestinationId();
        entity.createdAt = day.getCreatedAt();
        entity.updatedAt = day.getUpdatedAt();
        return entity;
    }

    public ItineraryDay toDomain() {
        return new ItineraryDay(
                id,
                itineraryId,
                dayNumber,
                dayDate,
                title,
                location,
                notes,
                destinationId,
                createdAt,
                updatedAt
        );
    }
}
