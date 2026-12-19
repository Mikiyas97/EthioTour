package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.enums.PreferredCurrency;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.TourPackage;
import com.ethiotour.backend.domain.valueobject.PackagePriceEstimate;
import com.ethiotour.backend.domain.valueobject.PackagePricingCalculator;
import com.ethiotour.backend.service.repository.TourPackageRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

/**
 * Coordinates tour package discovery, detail retrieval, and price estimation.
 */
@Service
public class TourPackageService {

    private static final Map<String, String> ALLOWED_SORT_FIELDS = Map.ofEntries(
            Map.entry("name", "name"),
            Map.entry("region", "region"),
            Map.entry("category", "category"),
            Map.entry("durationDays", "durationDays"),
            Map.entry("duration", "durationDays"),
            Map.entry("duration_days", "durationDays"),
            Map.entry("basePriceUsd", "basePriceUsd"),
            Map.entry("base_price_usd", "basePriceUsd"),
            Map.entry("createdAt", "createdAt"),
            Map.entry("created_at", "createdAt"),
            Map.entry("updatedAt", "updatedAt"),
            Map.entry("updated_at", "updatedAt")
    );

    private final TourPackageRepository tourPackageRepository;

    public TourPackageService(TourPackageRepository tourPackageRepository) {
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
        if (durationDays != null && durationDays < 1) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Duration days must be at least 1");
        }
        Pageable pageable = CatalogQuerySupport.buildPageable(page, size, sort, ALLOWED_SORT_FIELDS, "name");
        return tourPackageRepository.findAll(query, durationDays, category, region, pageable);
    }

    @Transactional(readOnly = true)
    public TourPackage getPackage(String idOrSlug) {
        return CatalogQuerySupport.resolveByIdOrSlug(
                idOrSlug,
                tourPackageRepository::findById,
                tourPackageRepository::findBySlug,
                "Tour package"
        );
    }

    @Transactional(readOnly = true)
    public PackageEstimateView estimatePackage(String idOrSlug, int travelers, String rawCurrency) {
        PreferredCurrency currency = PackagePricingCalculator.parseCurrencyOrDefault(rawCurrency);
        if (travelers < 1) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Travelers must be at least 1");
        }
        TourPackage tourPackage = getPackage(idOrSlug);
        PackagePriceEstimate estimate = PackagePricingCalculator.calculate(
                tourPackage.basePriceUsd(),
                travelers,
                currency
        );
        return new PackageEstimateView(tourPackage, estimate);
    }

    public record PackageEstimateView(TourPackage tourPackage, PackagePriceEstimate estimate) {
    }
}
