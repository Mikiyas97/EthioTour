package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.model.Accommodation;
import com.ethiotour.backend.repository.AccommodationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Administrator write operations for accommodations.
 */
@Service
public class AdminAccommodationService {

    private static final String RESOURCE = "Accommodation";

    private final AccommodationRepository accommodationRepository;

    public AdminAccommodationService(AccommodationRepository accommodationRepository) {
        this.accommodationRepository = accommodationRepository;
    }

    @Transactional
    public Accommodation create(
            String slug,
            String name,
            String region,
            String category,
            String accommodationType,
            String priceTier,
            BigDecimal nightlyRateUsd,
            String summary,
            String description,
            String imageUrl
    ) {
        String normalizedSlug = AdminCatalogValidation.normalizeSlug(slug);
        AdminCatalogValidation.ensureSlugAvailable(
                accommodationRepository.existsBySlug(normalizedSlug), RESOURCE, normalizedSlug);

        Accommodation accommodation = Accommodation.create(
                normalizedSlug, name, region, category,
                accommodationType, priceTier, nightlyRateUsd, summary, description, imageUrl
        );
        return accommodationRepository.save(accommodation);
    }

    @Transactional
    public Accommodation update(
            UUID id,
            String slug,
            String name,
            String region,
            String category,
            String accommodationType,
            String priceTier,
            BigDecimal nightlyRateUsd,
            String summary,
            String description,
            String imageUrl
    ) {
        Accommodation existing = accommodationRepository.findById(id)
                .orElseThrow(() -> AdminCatalogValidation.notFound(RESOURCE, id));

        String normalizedSlug = AdminCatalogValidation.normalizeSlug(slug);
        AdminCatalogValidation.ensureSlugAvailable(
                accommodationRepository.existsBySlugAndIdNot(normalizedSlug, id), RESOURCE, normalizedSlug);

        existing.update(
                normalizedSlug, name, region, category,
                accommodationType, priceTier, nightlyRateUsd, summary, description, imageUrl
        );
        return accommodationRepository.save(existing);
    }

    @Transactional
    public void delete(UUID id) {
        Accommodation existing = accommodationRepository.findById(id)
                .orElseThrow(() -> AdminCatalogValidation.notFound(RESOURCE, id));
        accommodationRepository.deleteById(existing.getId());
    }
}
