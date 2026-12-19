package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.model.ItineraryDay;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

/**
 * REST response projection for a scheduled itinerary day.
 */
public record ItineraryDayResponse(
        UUID id,
        UUID itineraryId,
        int dayNumber,
        LocalDate dayDate,
        String title,
        String location,
        String notes,
        UUID destinationId,
        Instant createdAt,
        Instant updatedAt
) {

    public static ItineraryDayResponse fromDomain(ItineraryDay day) {
        return new ItineraryDayResponse(
                day.getId(),
                day.getItineraryId(),
                day.getDayNumber(),
                day.getDayDate(),
                day.getTitle(),
                day.getLocation(),
                day.getNotes(),
                day.getDestinationId(),
                day.getCreatedAt(),
                day.getUpdatedAt()
        );
    }
}
