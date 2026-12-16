package com.ethiotour.backend.domain.valueobject;

import java.util.UUID;

/**
 * Represents one day stop in a tour package itinerary.
 */
public record TourItineraryDay(
        int day,
        String title,
        UUID destinationId,
        String description
) {
}
