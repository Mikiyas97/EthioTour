package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.model.EventFestival;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Full event and festival detail projection returned by single-event lookup endpoints.
 */
public record EventFestivalDetailDto(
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

    public static EventFestivalDetailDto fromDomain(EventFestival event) {
        return new EventFestivalDetailDto(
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
