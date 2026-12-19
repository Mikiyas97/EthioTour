package com.ethiotour.backend.repository.entity;

import com.ethiotour.backend.domain.model.Accommodation;
import com.ethiotour.backend.domain.valueobject.HotelRoom;
import com.ethiotour.backend.domain.valueobject.PackagePricingCalculator;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "accommodations")
public class AccommodationEntity extends BaseCatalogEntity {

    @Column(name = "accommodation_type", nullable = false, length = 60)
    private String accommodationType;

    @Column(name = "price_tier", nullable = false, length = 40)
    private String priceTier;

    @Column(name = "nightly_rate_usd", nullable = false, precision = 12, scale = 2)
    private BigDecimal nightlyRateUsd;

    @Column(name = "destination_ids", columnDefinition = "TEXT")
    private String destinationIds;

    @Column(name = "price_range_display", length = 100)
    private String priceRangeDisplay;

    @Column(name = "min_price_etb", precision = 12, scale = 2)
    private BigDecimal minPriceEtb;

    @Column(name = "max_price_etb", precision = 12, scale = 2)
    private BigDecimal maxPriceEtb;

    @Column(nullable = false, precision = 3, scale = 2)
    private BigDecimal rating = new BigDecimal("4.50");

    @Column(columnDefinition = "TEXT")
    private String amenities;

    @Column(columnDefinition = "TEXT")
    private String gallery;

    @Column(nullable = false)
    private boolean featured;

    @Column(nullable = false)
    private boolean published = true;

    @OneToMany(mappedBy = "accommodation", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @OrderBy("pricePerNightEtb ASC")
    private List<AccommodationRoomEntity> rooms = new ArrayList<>();

    protected AccommodationEntity() {
    }

    public static AccommodationEntity fromDomain(Accommodation hotel) {
        AccommodationEntity entity = new AccommodationEntity();
        entity.id = hotel.id();
        entity.slug = hotel.slug();
        entity.name = hotel.name();
        entity.region = hotel.region();
        entity.category = hotel.category();
        entity.accommodationType = hotel.accommodationType();
        entity.priceTier = hotel.priceTier();
        entity.nightlyRateUsd = hotel.nightlyRateUsd();
        entity.summary = hotel.summary();
        entity.description = hotel.description();
        entity.imageUrl = hotel.imageUrl();
        entity.destinationIds = EntityCodec.joinUuids(hotel.destinationIds());
        entity.priceRangeDisplay = hotel.priceRangeDisplay();
        entity.minPriceEtb = hotel.minPriceEtb();
        entity.maxPriceEtb = hotel.maxPriceEtb();
        entity.rating = hotel.rating() != null ? hotel.rating() : new BigDecimal("4.50");
        entity.amenities = EntityCodec.joinPipe(hotel.amenities());
        entity.gallery = EntityCodec.joinPipe(hotel.gallery());
        entity.featured = hotel.featured();
        entity.published = hotel.published();
        entity.createdAt = hotel.createdAt();
        entity.updatedAt = hotel.updatedAt();
        entity.rooms.clear();
        for (HotelRoom room : hotel.rooms()) {
            entity.rooms.add(new AccommodationRoomEntity(
                    room.id() != null ? room.id() : UUID.randomUUID(),
                    entity,
                    room.name(),
                    room.capacity(),
                    room.pricePerNightEtb(),
                    room.availableCount()
            ));
        }
        return entity;
    }

    public Accommodation toDomain() {
        BigDecimal fallbackEtb = nightlyRateUsd != null
                ? nightlyRateUsd.multiply(PackagePricingCalculator.DEFAULT_USD_TO_ETB_RATE)
                : BigDecimal.ZERO;
        BigDecimal effectiveMin = minPriceEtb != null ? minPriceEtb : fallbackEtb;
        BigDecimal effectiveMax = maxPriceEtb != null ? maxPriceEtb : effectiveMin;
        return new Accommodation(
                id,
                slug,
                name,
                region,
                category,
                accommodationType,
                priceTier,
                nightlyRateUsd,
                summary,
                description,
                imageUrl,
                EntityCodec.splitUuids(destinationIds),
                priceRangeDisplay,
                effectiveMin,
                effectiveMax,
                rating,
                EntityCodec.splitPipe(amenities),
                EntityCodec.splitPipe(gallery),
                rooms.stream().map(AccommodationRoomEntity::toDomain).toList(),
                featured,
                published,
                createdAt,
                updatedAt
        );
    }
}
