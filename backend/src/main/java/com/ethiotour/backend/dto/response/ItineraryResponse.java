package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.enums.ItineraryStatus;
import com.ethiotour.backend.domain.enums.PreferredCurrency;
import com.ethiotour.backend.domain.model.Itinerary;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

/**
 * REST response projection for a travel itinerary.
 */
public record ItineraryResponse(
        UUID id,
        UUID userId,
        String title,
        String description,
        LocalDate startDate,
        LocalDate endDate,
        long totalDays,
        PreferredCurrency preferredCurrency,
        ItineraryStatus status,
        Instant createdAt,
        Instant updatedAt
) {

    public static ItineraryResponse fromDomain(Itinerary itinerary) {
        return new ItineraryResponse(
                itinerary.getId(),
                itinerary.getUserId(),
                itinerary.getTitle(),
                itinerary.getDescription(),
                itinerary.getStartDate(),
                itinerary.getEndDate(),
                itinerary.totalDays(),
                itinerary.getPreferredCurrency(),
                itinerary.getStatus(),
                itinerary.getCreatedAt(),
                itinerary.getUpdatedAt()
        );
    }
}
