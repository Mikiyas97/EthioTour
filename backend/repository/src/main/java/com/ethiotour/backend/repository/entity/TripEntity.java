package com.ethiotour.backend.repository.entity;

import com.ethiotour.backend.domain.model.Trip;
import com.ethiotour.backend.domain.model.TripItem;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "trips")
public class TripEntity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @OneToMany(mappedBy = "trip", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @OrderBy("dayNumber ASC")
    private List<TripItemEntity> items = new ArrayList<>();

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected TripEntity() {
    }

    public static TripEntity fromDomain(Trip trip) {
        TripEntity entity = new TripEntity();
        entity.id = trip.getId();
        entity.userId = trip.getUserId();
        entity.title = trip.getTitle();
        entity.startDate = trip.getStartDate();
        entity.endDate = trip.getEndDate();
        entity.notes = trip.getNotes();
        entity.createdAt = trip.getCreatedAt();
        entity.updatedAt = trip.getUpdatedAt();
        entity.items.clear();
        for (TripItem item : trip.getItems()) {
            entity.items.add(new TripItemEntity(
                    item.getId(),
                    entity,
                    item.getContentType(),
                    item.getItemId(),
                    item.getDayNumber()
            ));
        }
        return entity;
    }

    public Trip toDomain() {
        return new Trip(
                id,
                userId,
                title,
                startDate,
                endDate,
                notes,
                items.stream().map(TripItemEntity::toDomain).toList(),
                createdAt,
                updatedAt
        );
    }
}
