package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.TourPackage;
import com.ethiotour.backend.domain.valueobject.PackagePricingCalculator;
import com.ethiotour.backend.domain.valueobject.TourItineraryDay;
import com.ethiotour.backend.service.repository.TourPackageRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/**
 * Coordinates administrator CRUD operations for curated tour packages.
 */
@Service
public class AdminTourPackageService {

    private static final Map<String, String> ALLOWED_SORT_FIELDS = Map.of(
            "name", "name",
            "region", "region",
            "category", "category",
            "durationDays", "durationDays",
            "basePriceUsd", "basePriceUsd",
            "createdAt", "createdAt",
            "updatedAt", "updatedAt"
    );

    private final TourPackageRepository tourPackageRepository;

    public AdminTourPackageService(TourPackageRepository tourPackageRepository) {
        this.tourPackageRepository = tourPackageRepository;
    }

    @Transactional(readOnly = true)
    public Page<TourPackage> listPackages(
            String query,
            Integer durationDays,
            String category,
            String region,
            int page,
            int size,
            String sort
    ) {
        Pageable pageable = CatalogQuerySupport.buildPageable(page, size, sort, ALLOWED_SORT_FIELDS, "name");
        return tourPackageRepository.findAll(
                normalizeOptional(query),
                durationDays,
                normalizeOptional(category),
                normalizeOptional(region),
                false,
                pageable
        );
    }

    @Transactional(readOnly = true)
    public TourPackage getById(UUID id) {
        return tourPackageRepository.findById(id)
                .orElseThrow(() -> new DomainException(DomainErrorCode.NOT_FOUND, "Tour package not found: " + id));
    }

    @Transactional
    public TourPackage create(
            String slug,
            String name,
            String region,
            String category,
            int durationDays,
            BigDecimal basePriceUsd,
            BigDecimal pricePerPersonEtb,
            String summary,
            String description,
            String highlights,
            String imageUrl,
            String durationLabel,
            String difficulty,
            List<UUID> destinationIds,
            List<String> inclusions,
            List<String> exclusions,
            List<TourItineraryDay> itinerary,
            boolean featured,
            boolean published
    ) {
        String normalizedSlug = normalizeRequired(slug, "Slug").toLowerCase(Locale.ROOT);
        if (tourPackageRepository.existsBySlug(normalizedSlug)) {
            throw new DomainException(DomainErrorCode.CONFLICT, "Tour package slug already exists: " + normalizedSlug);
        }
        int safeDays = Math.max(1, durationDays);
        BigDecimal effectiveEtb = resolveEtbPrice(pricePerPersonEtb, basePriceUsd);
        BigDecimal effectiveUsd = resolveUsdPrice(basePriceUsd, effectiveEtb);

        Instant now = Instant.now();
        TourPackage created = new TourPackage(
                UUID.randomUUID(),
                normalizedSlug,
                normalizeRequired(name, "Name"),
                normalizeRequired(region, "Region"),
                normalizeRequired(category, "Category"),
                safeDays,
                effectiveUsd,
                normalizeRequired(summary, "Summary"),
                normalizeRequired(description, "Description"),
                normalizeOptional(highlights),
                normalizeOptional(imageUrl),
                normalizeOptional(durationLabel) != null ? durationLabel.trim() : safeDays + " Days",
                effectiveEtb,
                normalizeOptional(difficulty) != null ? difficulty.trim() : "Moderate",
                destinationIds,
                inclusions,
                exclusions,
                itinerary,
                featured,
                published,
                now,
                now
        );
        return tourPackageRepository.save(created);
    }

    @Transactional
    public TourPackage update(
            UUID id,
            String slug,
            String name,
            String region,
            String category,
            int durationDays,
            BigDecimal basePriceUsd,
            BigDecimal pricePerPersonEtb,
            String summary,
            String description,
            String highlights,
            String imageUrl,
            String durationLabel,
            String difficulty,
            List<UUID> destinationIds,
            List<String> inclusions,
            List<String> exclusions,
            List<TourItineraryDay> itinerary,
            boolean featured,
            boolean published
    ) {
        TourPackage existing = getById(id);
        String normalizedSlug = normalizeRequired(slug, "Slug").toLowerCase(Locale.ROOT);
        if (!existing.slug().equalsIgnoreCase(normalizedSlug) && tourPackageRepository.existsBySlug(normalizedSlug)) {
            throw new DomainException(DomainErrorCode.CONFLICT, "Tour package slug already exists: " + normalizedSlug);
        }
        int safeDays = Math.max(1, durationDays);
        BigDecimal effectiveEtb = resolveEtbPrice(pricePerPersonEtb, basePriceUsd);
        BigDecimal effectiveUsd = resolveUsdPrice(basePriceUsd, effectiveEtb);

        TourPackage updated = new TourPackage(
                existing.id(),
                normalizedSlug,
                normalizeRequired(name, "Name"),
                normalizeRequired(region, "Region"),
                normalizeRequired(category, "Category"),
                safeDays,
                effectiveUsd,
                normalizeRequired(summary, "Summary"),
                normalizeRequired(description, "Description"),
                normalizeOptional(highlights),
                normalizeOptional(imageUrl),
                normalizeOptional(durationLabel) != null ? durationLabel.trim() : safeDays + " Days",
                effectiveEtb,
                normalizeOptional(difficulty) != null ? difficulty.trim() : "Moderate",
                destinationIds,
                inclusions,
                exclusions,
                itinerary,
                featured,
                published,
                existing.createdAt(),
                Instant.now()
        );
        return tourPackageRepository.save(updated);
    }

    @Transactional
    public TourPackage updatePublishStatus(UUID id, boolean published) {
        TourPackage existing = getById(id);
        TourPackage updated = new TourPackage(
                existing.id(), existing.slug(), existing.name(), existing.region(), existing.category(),
                existing.durationDays(), existing.basePriceUsd(), existing.summary(), existing.description(),
                existing.highlights(), existing.imageUrl(), existing.durationLabel(), existing.pricePerPersonEtb(),
                existing.difficulty(), existing.destinationIds(), existing.inclusions(), existing.exclusions(),
                existing.itinerary(), existing.featured(), published, existing.createdAt(), Instant.now()
        );
        return tourPackageRepository.save(updated);
    }

    @Transactional
    public void delete(UUID id) {
        getById(id);
        tourPackageRepository.deleteById(id);
    }

    private BigDecimal resolveEtbPrice(BigDecimal priceEtb, BigDecimal priceUsd) {
        if (priceEtb != null && priceEtb.compareTo(BigDecimal.ZERO) > 0) {
            return priceEtb.setScale(2, RoundingMode.HALF_UP);
        }
        if (priceUsd != null && priceUsd.compareTo(BigDecimal.ZERO) >= 0) {
            return priceUsd.multiply(PackagePricingCalculator.DEFAULT_USD_TO_ETB_RATE).setScale(2, RoundingMode.HALF_UP);
        }
        return BigDecimal.ZERO;
    }

    private BigDecimal resolveUsdPrice(BigDecimal priceUsd, BigDecimal priceEtb) {
        if (priceUsd != null && priceUsd.compareTo(BigDecimal.ZERO) >= 0) {
            return priceUsd.setScale(2, RoundingMode.HALF_UP);
        }
        if (priceEtb != null && priceEtb.compareTo(BigDecimal.ZERO) > 0) {
            return priceEtb.divide(PackagePricingCalculator.DEFAULT_USD_TO_ETB_RATE, 2, RoundingMode.HALF_UP);
        }
        return BigDecimal.ZERO;
    }

    private String normalizeRequired(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, fieldName + " must not be blank");
        }
        return value.trim();
    }

    private String normalizeOptional(String value) {
        return (value == null || value.isBlank()) ? null : value.trim();
    }
}
