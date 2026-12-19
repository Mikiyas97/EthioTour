package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.model.Destination;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

/**
 * Compact destination projection returned by collection listing endpoints.
 */
public record DestinationSummaryDto(
        UUID id,
        String code,
        String slug,
        String name,
        String region,
        String category,
        List<String> categories,
        String summary,
        String imageUrl,
        String ticketPriceRaw,
        BigDecimal entryFeeEtb,
        String bestTimeToVisit,
        boolean unesco,
        boolean featured,
        boolean published
) {

    public static DestinationSummaryDto fromDomain(Destination destination) {
        return new DestinationSummaryDto(
                destination.getId(),
                destination.getCode(),
                destination.getSlug(),
                destination.getName(),
                destination.getRegion(),
                destination.getCategory(),
                destination.getCategories(),
                destination.getSummary(),
                destination.getImageUrl(),
                destination.getTicketPriceRaw(),
                destination.getEntryFeeEtb(),
                destination.getBestTimeToVisit(),
                destination.isUnesco(),
                destination.isFeatured(),
                destination.isPublished()
        );
    }
}
