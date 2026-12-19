package com.ethiotour.backend.service.repository;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.valueobject.CatalogItemSummary;
import com.ethiotour.backend.domain.valueobject.CatalogItemSummary.CatalogKey;

import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

/**
 * Persistence boundary for validating and batch-loading catalog metadata across favorites and trips.
 */
public interface FavoriteCatalogRepository {

    Optional<CatalogItemSummary> findSummary(ContentType contentType, UUID contentId);

    default Map<CatalogKey, CatalogItemSummary> findSummariesBatch(Set<UUID> destinationIds, Set<UUID> experienceIds) {
        return findSummariesBatch(destinationIds, experienceIds, Set.of(), Set.of());
    }

    Map<CatalogKey, CatalogItemSummary> findSummariesBatch(
            Set<UUID> destinationIds,
            Set<UUID> experienceIds,
            Set<UUID> tourPackageIds,
            Set<UUID> accommodationIds
    );
}
