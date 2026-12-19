package com.ethiotour.backend.repository.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "tour_itinerary_days")
public class TourItineraryDayEntity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tour_package_id", nullable = false)
    private TourPackageEntity tourPackage;

    @Column(name = "day_number", nullable = false)
    private int dayNumber;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(name = "destination_id")
    private UUID destinationId;

    @Column(columnDefinition = "TEXT")
    private String description;

    protected TourItineraryDayEntity() {
    }

    public TourItineraryDayEntity(
            UUID id,
            TourPackageEntity tourPackage,
            int dayNumber,
            String title,
            UUID destinationId,
            String description
    ) {
        this.id = id;
        this.tourPackage = tourPackage;
        this.dayNumber = dayNumber;
        this.title = title;
        this.destinationId = destinationId;
        this.description = description;
    }

    public int getDayNumber() {
        return dayNumber;
    }

    public String getTitle() {
        return title;
    }

    public UUID getDestinationId() {
        return destinationId;
    }

    public String getDescription() {
        return description;
    }
}
