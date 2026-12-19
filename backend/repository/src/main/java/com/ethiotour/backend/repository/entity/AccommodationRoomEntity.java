package com.ethiotour.backend.repository.entity;

import com.ethiotour.backend.domain.valueobject.HotelRoom;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "accommodation_rooms")
public class AccommodationRoomEntity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "accommodation_id", nullable = false)
    private AccommodationEntity accommodation;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(nullable = false)
    private int capacity;

    @Column(name = "price_per_night_etb", nullable = false, precision = 12, scale = 2)
    private BigDecimal pricePerNightEtb;

    @Column(name = "available_count", nullable = false)
    private int availableCount;

    protected AccommodationRoomEntity() {
    }

    public AccommodationRoomEntity(
            UUID id,
            AccommodationEntity accommodation,
            String name,
            int capacity,
            BigDecimal pricePerNightEtb,
            int availableCount
    ) {
        this.id = id;
        this.accommodation = accommodation;
        this.name = name;
        this.capacity = capacity;
        this.pricePerNightEtb = pricePerNightEtb;
        this.availableCount = availableCount;
    }

    public HotelRoom toDomain() {
        return new HotelRoom(id, name, capacity, pricePerNightEtb, availableCount);
    }
}
