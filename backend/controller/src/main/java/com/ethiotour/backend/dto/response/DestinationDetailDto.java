package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.model.Destination;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * Full destination detail projection returned by single-destination lookup endpoints.
 */
public record DestinationDetailDto(
        UUID id,
        String code,
        String slug,
        String name,
        String region,
        String category,
        List<String> categories,
        String summary,
        String description,
        String culturalNote,
        String safetyGuideline,
        String ticketPriceRaw,
        BigDecimal entryFeeEtb,
        String openingHoursRaw,
        String openingHoursDisplay,
        List<String> highlights,
        String bestTimeToVisit,
        String imageUrl,
        List<String> gallery,
        boolean unesco,
        boolean featured,
        boolean published,
        Instant createdAt,
        Instant updatedAt
) {

    public static DestinationDetailDto fromDomain(Destination destination) {
        return new DestinationDetailDto(
                destination.getId(),
                destination.getCode(),
                destination.getSlug(),
                destination.getName(),
                destination.getRegion(),
                destination.getCategory(),
                destination.getCategories(),
                destination.getSummary(),
                destination.getDescription(),
                destination.getCulturalNote(),
                destination.getSafetyGuideline(),
                destination.getTicketPriceRaw(),
                destination.getEntryFeeEtb(),
                destination.getOpeningHoursRaw(),
                destination.getOpeningHoursDisplay(),
                destination.getHighlights(),
                destination.getBestTimeToVisit(),
                destination.getImageUrl(),
                destination.getGallery(),
                destination.isUnesco(),
                destination.isFeatured(),
                destination.isPublished(),
                destination.getCreatedAt(),
                destination.getUpdatedAt()
        );
    }
}
