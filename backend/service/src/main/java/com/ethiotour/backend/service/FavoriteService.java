package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.Favorite;
import com.ethiotour.backend.domain.valueobject.CatalogItemSummary;
import com.ethiotour.backend.domain.valueobject.CatalogItemSummary.CatalogKey;
import com.ethiotour.backend.service.repository.FavoriteCatalogRepository;
import com.ethiotour.backend.service.repository.FavoriteRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

/**
 * Coordinates visitor favorite creation, toggling, batch-enriched listing, and ownership-enforced removal.
 */
@Service
public class FavoriteService {

    public static final int MAX_PAGE_SIZE = 100;

    private final FavoriteRepository favoriteRepository;
    private final FavoriteCatalogRepository favoriteCatalogRepository;

    public FavoriteService(
            FavoriteRepository favoriteRepository,
            FavoriteCatalogRepository favoriteCatalogRepository
    ) {
        this.favoriteRepository = favoriteRepository;
        this.favoriteCatalogRepository = favoriteCatalogRepository;
    }

    @Transactional
    public FavoriteView addFavorite(
            UUID visitorId,
            ContentType contentType,
            UUID contentId,
            String metadataSnapshot,
            String notes
    ) {
        validateSupportedType(contentType);
        if (contentId == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Content ID must not be null");
        }

        CatalogItemSummary summary = favoriteCatalogRepository.findSummary(contentType, contentId)
                .orElseThrow(() -> new DomainException(
                        DomainErrorCode.NOT_FOUND,
                        contentType.name() + " not found: " + contentId
                ));

        if (favoriteRepository.existsByVisitorIdAndContentTypeAndContentId(visitorId, contentType, contentId)) {
            throw new DomainException(DomainErrorCode.CONFLICT, "Item is already saved in favorites");
        }

        String effectiveSnapshot = (metadataSnapshot != null && !metadataSnapshot.isBlank())
                ? metadataSnapshot
                : summary.toMetadataSnapshotJson();

        Favorite created = Favorite.create(visitorId, contentType, contentId, effectiveSnapshot, notes);
        Favorite saved = favoriteRepository.save(created);
        return new FavoriteView(saved, summary);
    }

    @Transactional
    public ToggleFavoriteResult toggleFavorite(UUID visitorId, ContentType contentType, UUID contentId) {
        validateSupportedType(contentType);
        if (contentId == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Content ID must not be null");
        }

        Optional<Favorite> existing = favoriteRepository.findByVisitorIdAndContentTypeAndContentId(
                visitorId, contentType, contentId
        );
        if (existing.isPresent()) {
            favoriteRepository.deleteById(existing.get().getId());
            return new ToggleFavoriteResult(false, null);
        }

        FavoriteView added = addFavorite(visitorId, contentType, contentId, null, null);
        return new ToggleFavoriteResult(true, added);
    }

    @Transactional(readOnly = true)
    public Page<FavoriteView> listFavorites(UUID visitorId, int page, int size) {
        return listFavorites(visitorId, null, page, size);
    }

    @Transactional(readOnly = true)
    public Page<FavoriteView> listFavorites(UUID visitorId, ContentType contentType, int page, int size) {
        if (page < 0) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Page index must be 0 or greater");
        }
        if (size < 1 || size > MAX_PAGE_SIZE) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    "Page size must be between 1 and " + MAX_PAGE_SIZE
            );
        }
        if (contentType != null) {
            validateSupportedType(contentType);
        }

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(Sort.Order.desc("createdAt"), Sort.Order.asc("id"))
        );
        Page<Favorite> favorites = contentType != null
                ? favoriteRepository.findByVisitorIdAndContentType(visitorId, contentType, pageable)
                : favoriteRepository.findByVisitorId(visitorId, pageable);

        Set<UUID> destinationIds = new HashSet<>();
        Set<UUID> experienceIds = new HashSet<>();
        Set<UUID> tourPackageIds = new HashSet<>();
        Set<UUID> accommodationIds = new HashSet<>();
        for (Favorite favorite : favorites.getContent()) {
            switch (favorite.getContentType()) {
                case DESTINATION -> destinationIds.add(favorite.getContentId());
                case EXPERIENCE -> experienceIds.add(favorite.getContentId());
                case TOUR_PACKAGE -> tourPackageIds.add(favorite.getContentId());
                case ACCOMMODATION -> accommodationIds.add(favorite.getContentId());
                default -> { }
            }
        }

        Map<CatalogKey, CatalogItemSummary> summaries = favoriteCatalogRepository.findSummariesBatch(
                destinationIds,
                experienceIds,
                tourPackageIds,
                accommodationIds
        );

        return favorites.map(favorite -> new FavoriteView(
                favorite,
                summaries.get(new CatalogKey(favorite.getContentType(), favorite.getContentId()))
        ));
    }

    @Transactional
    public void removeFavorite(UUID visitorId, UUID favoriteId) {
        Favorite favorite = favoriteRepository.findById(favoriteId)
                .orElseThrow(() -> new DomainException(
                        DomainErrorCode.NOT_FOUND,
                        "Favorite not found: " + favoriteId
                ));

        if (!favorite.getVisitorId().equals(visitorId)) {
            throw new DomainException(
                    DomainErrorCode.FORBIDDEN,
                    "You do not have permission to remove this favorite"
            );
        }

        favoriteRepository.deleteById(favoriteId);
    }

    private void validateSupportedType(ContentType contentType) {
        if (contentType != ContentType.DESTINATION
                && contentType != ContentType.EXPERIENCE
                && contentType != ContentType.TOUR_PACKAGE
                && contentType != ContentType.ACCOMMODATION) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    "Favorites only support DESTINATION, EXPERIENCE, TOUR_PACKAGE, or ACCOMMODATION content types"
            );
        }
    }

    public record FavoriteView(Favorite favorite, CatalogItemSummary itemSummary) {
    }

    public record ToggleFavoriteResult(boolean favorited, FavoriteView favorite) {
    }
}
