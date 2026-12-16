package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.valueobject.CatalogItemSummary;
import com.ethiotour.backend.service.FavoriteService.FavoriteView;

import java.time.Instant;
import java.util.UUID;

/**
 * Saved favorite entry enriched with batch-loaded catalog summary metadata.
 */
public record FavoriteResponse(
        UUID id,
        UUID visitorId,
        ContentType contentType,
        UUID contentId,
        String metadataSnapshot,
        String notes,
        Instant createdAt,
        CatalogSummaryDto item
) {

    public static FavoriteResponse fromView(FavoriteView view) {
        var favorite = view.favorite();
        return new FavoriteResponse(
                favorite.getId(),
                favorite.getVisitorId(),
                favorite.getContentType(),
                favorite.getContentId(),
                favorite.getMetadataSnapshot(),
                favorite.getNotes(),
                favorite.getCreatedAt(),
                CatalogSummaryDto.fromDomain(view.itemSummary())
        );
    }

    public record CatalogSummaryDto(
            UUID id,
            String slug,
            String name,
            String region,
            String category,
            String summary,
            String imageUrl
    ) {
        public static CatalogSummaryDto fromDomain(CatalogItemSummary item) {
            if (item == null) {
                return null;
            }
            return new CatalogSummaryDto(
                    item.id(),
                    item.slug(),
                    item.name(),
                    item.region(),
                    item.category(),
                    item.summary(),
                    item.imageUrl()
            );
        }
    }
}
