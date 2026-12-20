package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.model.EventFestival;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Response payload representing an event or festival managed via admin endpoints.
 */
public record AdminEventFestivalResponse(
        UUID id,
        String slug,
        String name,
        String region,
        String category,
        String eventMonth,
        LocalDate eventDate,
        String location,
        String summary,
        String description,
        String imageUrl,
        Instant createdAt,
        Instant updatedAt
) {

    public static AdminEventFestivalResponse fromDomain(EventFestival event) {
        return new AdminEventFestivalResponse(
                event.getId(),
                event.getSlug(),
                event.getName(),
                event.getRegion(),
                event.getCategory(),
                event.getEventMonth(),
                event.getEventDate(),
                event.getLocation(),
                event.getSummary(),
                event.getDescription(),
                event.getImageUrl(),
                event.getCreatedAt(),
                event.getUpdatedAt()
        );
    }
}
