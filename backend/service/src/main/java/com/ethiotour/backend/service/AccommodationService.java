package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.model.Accommodation;
import com.ethiotour.backend.service.repository.AccommodationRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

/**
 * Coordinates informational accommodation catalog browsing and detail retrieval.
 */
@Service
public class AccommodationService {

    private static final Map<String, String> ALLOWED_SORT_FIELDS = Map.ofEntries(
            Map.entry("name", "name"),
            Map.entry("region", "region"),
            Map.entry("category", "category"),
            Map.entry("type", "accommodationType"),
            Map.entry("accommodationType", "accommodationType"),
            Map.entry("accommodation_type", "accommodationType"),
            Map.entry("priceTier", "priceTier"),
            Map.entry("price_tier", "priceTier"),
            Map.entry("nightlyRateUsd", "nightlyRateUsd"),
            Map.entry("nightly_rate_usd", "nightlyRateUsd"),
            Map.entry("createdAt", "createdAt"),
            Map.entry("created_at", "createdAt"),
            Map.entry("updatedAt", "updatedAt"),
            Map.entry("updated_at", "updatedAt")
    );

    private final AccommodationRepository accommodationRepository;

    public AccommodationService(AccommodationRepository accommodationRepository) {
        this.accommodationRepository = accommodationRepository;
    }

    @Transactional(readOnly = true)
    public Page<Accommodation> listAccommodations(
            String query,
            String region,
            String accommodationType,
            String priceTier,
            int page,
            int size,
            String sort
    ) {
        Pageable pageable = CatalogQuerySupport.buildPageable(page, size, sort, ALLOWED_SORT_FIELDS, "name");
        return accommodationRepository.findAll(query, region, accommodationType, priceTier, pageable);
    }

    @Transactional(readOnly = true)
    public Accommodation getAccommodation(String idOrSlug) {
        return CatalogQuerySupport.resolveByIdOrSlug(
                idOrSlug,
                accommodationRepository::findById,
                accommodationRepository::findBySlug,
                "Accommodation"
        );
    }
}
