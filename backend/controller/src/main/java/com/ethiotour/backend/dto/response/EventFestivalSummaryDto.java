package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.model.EventFestival;

import java.time.LocalDate;
import java.util.UUID;

/**
 * Compact event and festival projection returned by collection listing endpoints.
 */
public record EventFestivalSummaryDto(
        UUID id,
        String slug,
        String name,
        String region,
        String category,
        String eventMonth,
        LocalDate eventDate,
        String location,
        String summary,
        String imageUrl
) {

    public static EventFestivalSummaryDto fromDomain(EventFestival event) {
        return new EventFestivalSummaryDto(
                event.getId(),
                event.getSlug(),
                event.getName(),
                event.getRegion(),
                event.getCategory(),
                event.getEventMonth(),
                event.getEventDate(),
                event.getLocation(),
                event.getSummary(),
                event.getImageUrl()
        );
    }
}
