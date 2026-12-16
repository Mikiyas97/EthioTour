package com.ethiotour.backend.repository;

import com.ethiotour.backend.service.repository.FavoriteCatalogRepository;
import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.valueobject.CatalogItemSummary;
import com.ethiotour.backend.domain.valueobject.CatalogItemSummary.CatalogKey;
import com.ethiotour.backend.repository.entity.AccommodationEntity;
import com.ethiotour.backend.repository.entity.BaseCatalogEntity;
import com.ethiotour.backend.repository.entity.DestinationEntity;
import com.ethiotour.backend.repository.entity.ExperienceEntity;
import com.ethiotour.backend.repository.entity.TourPackageEntity;
import com.ethiotour.backend.repository.jpa.AccommodationJpaRepository;
import com.ethiotour.backend.repository.jpa.DestinationJpaRepository;
import com.ethiotour.backend.repository.jpa.ExperienceJpaRepository;
import com.ethiotour.backend.repository.jpa.TourPackageJpaRepository;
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
    private final TourPackageJpaRepository tourPackageJpaRepository;
    private final AccommodationJpaRepository accommodationJpaRepository;

    public JpaFavoriteCatalogRepository(
            DestinationJpaRepository destinationJpaRepository,
            ExperienceJpaRepository experienceJpaRepository,
            TourPackageJpaRepository tourPackageJpaRepository,
            AccommodationJpaRepository accommodationJpaRepository
    ) {
        this.destinationJpaRepository = destinationJpaRepository;
        this.experienceJpaRepository = experienceJpaRepository;
        this.tourPackageJpaRepository = tourPackageJpaRepository;
        this.accommodationJpaRepository = accommodationJpaRepository;
    }

    @Override
    public Optional<CatalogItemSummary> findSummary(ContentType contentType, UUID contentId) {
        if (contentType == null || contentId == null) {
            return Optional.empty();
        }
        return switch (contentType) {
            case DESTINATION -> destinationJpaRepository.findById(contentId)
                    .map(e -> toSummary(ContentType.DESTINATION, e));
            case EXPERIENCE -> experienceJpaRepository.findById(contentId)
                    .map(e -> toSummary(ContentType.EXPERIENCE, e));
            case TOUR_PACKAGE -> tourPackageJpaRepository.findById(contentId)
                    .map(e -> toSummary(ContentType.TOUR_PACKAGE, e));
            case ACCOMMODATION -> accommodationJpaRepository.findById(contentId)
                    .map(e -> toSummary(ContentType.ACCOMMODATION, e));
            default -> Optional.empty();
        };
    }

    @Override
    public Map<CatalogKey, CatalogItemSummary> findSummariesBatch(
            Set<UUID> destinationIds,
            Set<UUID> experienceIds,
            Set<UUID> tourPackageIds,
            Set<UUID> accommodationIds
    ) {
        Map<CatalogKey, CatalogItemSummary> summaries = new HashMap<>();

        if (destinationIds != null && !destinationIds.isEmpty()) {
            for (DestinationEntity entity : destinationJpaRepository.findAllById(destinationIds)) {
                putSummary(summaries, ContentType.DESTINATION, entity);
            }
        }
        if (experienceIds != null && !experienceIds.isEmpty()) {
            for (ExperienceEntity entity : experienceJpaRepository.findAllById(experienceIds)) {
                putSummary(summaries, ContentType.EXPERIENCE, entity);
            }
        }
        if (tourPackageIds != null && !tourPackageIds.isEmpty()) {
            for (TourPackageEntity entity : tourPackageJpaRepository.findAllById(tourPackageIds)) {
                putSummary(summaries, ContentType.TOUR_PACKAGE, entity);
            }
        }
        if (accommodationIds != null && !accommodationIds.isEmpty()) {
            for (AccommodationEntity entity : accommodationJpaRepository.findAllById(accommodationIds)) {
                putSummary(summaries, ContentType.ACCOMMODATION, entity);
            }
        }

        return summaries;
    }

    private void putSummary(Map<CatalogKey, CatalogItemSummary> map, ContentType type, BaseCatalogEntity entity) {
        CatalogItemSummary summary = toSummary(type, entity);
        map.put(summary.key(), summary);
    }

    private CatalogItemSummary toSummary(ContentType type, BaseCatalogEntity entity) {
        return new CatalogItemSummary(
                entity.getId(),
                type,
                entity.getSlug(),
                entity.getName(),
                entity.getRegion(),
                entity.getCategory(),
                entity.getSummary(),
                entity.getImageUrl()
        );
    }
}
