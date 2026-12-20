package com.ethiotour.backend.repository.entity;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.model.TripItem;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "trip_items")
public class TripItemEntity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trip_id", nullable = false)
    private TripEntity trip;

    @Enumerated(EnumType.STRING)
    @Column(name = "content_type", nullable = false, length = 32)
    private ContentType contentType;

    @Column(name = "item_id", nullable = false)
    private UUID itemId;

    @Column(name = "day_number", nullable = false)
    private int dayNumber;

    protected TripItemEntity() {
    }

    public TripItemEntity(UUID id, TripEntity trip, ContentType contentType, UUID itemId, int dayNumber) {
        this.id = id;
        this.trip = trip;
        this.contentType = contentType;
        this.itemId = itemId;
        this.dayNumber = dayNumber;
    }

    public TripItem toDomain() {
        return new TripItem(id, contentType, itemId, dayNumber);
    }
}
