package com.ethiotour.backend.domain.valueobject;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Represents a room tier option for an accommodation listing.
 */
public record HotelRoom(
        UUID id,
        String name,
        int capacity,
        BigDecimal pricePerNightEtb,
        int availableCount
) {
}
