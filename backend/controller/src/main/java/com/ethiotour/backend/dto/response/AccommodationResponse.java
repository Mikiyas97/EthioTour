package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.model.Accommodation;
import com.ethiotour.backend.domain.valueobject.HotelRoom;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * Accommodation catalog listing and room tiers returned to web and desktop clients.
 */
public record AccommodationResponse(
        UUID id,
        String slug,
        String name,
        String region,
        String category,
        String accommodationType,
        String priceTier,
        BigDecimal nightlyRateUsd,
        String summary,
        String description,
        String imageUrl,
        List<UUID> destinationIds,
        String priceRangeDisplay,
        BigDecimal minPriceEtb,
        BigDecimal maxPriceEtb,
        BigDecimal rating,
        List<String> amenities,
        List<String> gallery,
        List<HotelRoom> rooms,
        boolean featured,
        boolean published,
        Instant createdAt,
        Instant updatedAt
) {

    public static AccommodationResponse fromDomain(Accommodation accommodation) {
        return new AccommodationResponse(
                accommodation.id(),
                accommodation.slug(),
                accommodation.name(),
                accommodation.region(),
                accommodation.category(),
                accommodation.accommodationType(),
                accommodation.priceTier(),
                accommodation.nightlyRateUsd(),
                accommodation.summary(),
                accommodation.description(),
                accommodation.imageUrl(),
                accommodation.destinationIds(),
                accommodation.priceRangeDisplay(),
                accommodation.minPriceEtb(),
                accommodation.maxPriceEtb(),
                accommodation.rating(),
                accommodation.amenities(),
                accommodation.gallery(),
                accommodation.rooms(),
                accommodation.featured(),
                accommodation.published(),
                accommodation.createdAt(),
                accommodation.updatedAt()
        );
    }
}
