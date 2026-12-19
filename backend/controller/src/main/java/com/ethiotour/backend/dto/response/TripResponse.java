package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.valueobject.CatalogItemSummary;
import com.ethiotour.backend.domain.valueobject.CatalogItemSummary.CatalogKey;
import com.ethiotour.backend.service.TripService.TripView;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record TripResponse(
        UUID id,
        UUID userId,
        String title,
        LocalDate startDate,
        LocalDate endDate,
        String notes,
        List<TripItemResponse> items,
        Instant createdAt,
        Instant updatedAt
) {

    public static TripResponse fromView(TripView view) {
        var trip = view.trip();
        List<TripItemResponse> itemDtos = trip.getItems().stream()
                .map(item -> {
                    CatalogItemSummary summary = view.itemSummaries()
                            .get(new CatalogKey(item.getContentType(), item.getItemId()));
                    return new TripItemResponse(
                            item.getId(),
                            item.getContentType(),
                            item.getItemId(),
                            item.getDayNumber(),
                            summary
                    );
                })
                .toList();
        return new TripResponse(
                trip.getId(),
                trip.getUserId(),
                trip.getTitle(),
                trip.getStartDate(),
                trip.getEndDate(),
                trip.getNotes(),
                itemDtos,
                trip.getCreatedAt(),
                trip.getUpdatedAt()
        );
    }

    public record TripItemResponse(
            UUID id,
            ContentType contentType,
            UUID itemId,
            int dayNumber,
            CatalogItemSummary itemSummary
    ) {
    }
}
