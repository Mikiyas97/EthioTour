package com.ethiotour.backend.repository;

import com.ethiotour.backend.service.repository.FavoriteCatalogRepository;
import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.valueobject.CatalogItemSummary;
import com.ethiotour.backend.domain.valueobject.CatalogItemSummary.CatalogKey;
import com.ethiotour.backend.repository.entity.DestinationEntity;
import com.ethiotour.backend.repository.entity.ExperienceEntity;
import com.ethiotour.backend.repository.jpa.DestinationJpaRepository;
import com.ethiotour.backend.repository.jpa.ExperienceJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

/**
 * JPA-backed implementation of {@link FavoriteCatalogRepository} using batch {@code IN} queries.
 */
@Repository
public class JpaFavoriteCatalogRepository implements FavoriteCatalogRepository {

    private final DestinationJpaRepository destinationJpaRepository;
    private final ExperienceJpaRepository experienceJpaRepository;

    public JpaFavoriteCatalogRepository(
            DestinationJpaRepository destinationJpaRepository,
            ExperienceJpaRepository experienceJpaRepository
    ) {
        this.destinationJpaRepository = destinationJpaRepository;
        this.experienceJpaRepository = experienceJpaRepository;
    }

    @Override
    public Optional<CatalogItemSummary> findSummary(ContentType contentType, UUID contentId) {
        if (contentType == null || contentId == null) {
            return Optional.empty();
        }
        return switch (contentType) {
            case DESTINATION -> destinationJpaRepository.findById(contentId).map(this::toDestinationSummary);
            case EXPERIENCE -> experienceJpaRepository.findById(contentId).map(this::toExperienceSummary);
            default -> Optional.empty();
        };
    }

    @Override
    public Map<CatalogKey, CatalogItemSummary> findSummariesBatch(
            Set<UUID> destinationIds,
            Set<UUID> experienceIds
    ) {
        Map<CatalogKey, CatalogItemSummary> summaries = new HashMap<>();

        if (destinationIds != null && !destinationIds.isEmpty()) {
            for (DestinationEntity entity : destinationJpaRepository.findAllById(destinationIds)) {
                CatalogItemSummary summary = toDestinationSummary(entity);
                summaries.put(summary.key(), summary);
            }
        }

        if (experienceIds != null && !experienceIds.isEmpty()) {
            for (ExperienceEntity entity : experienceJpaRepository.findAllById(experienceIds)) {
                CatalogItemSummary summary = toExperienceSummary(entity);
                summaries.put(summary.key(), summary);
            }
        }

        return summaries;
    }

    private CatalogItemSummary toDestinationSummary(DestinationEntity entity) {
        return new CatalogItemSummary(
                entity.getId(),
                ContentType.DESTINATION,
                entity.getSlug(),
                entity.getName(),
                entity.getRegion(),
                entity.getCategory(),
                entity.getSummary(),
                entity.getImageUrl()
        );
    }

    private CatalogItemSummary toExperienceSummary(ExperienceEntity entity) {
        return new CatalogItemSummary(
                entity.getId(),
                ContentType.EXPERIENCE,
                entity.getSlug(),
                entity.getName(),
                entity.getRegion(),
                entity.getCategory(),
                entity.getSummary(),
                entity.getImageUrl()
        );
    }
}
