package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.model.TourPackage;
import com.ethiotour.backend.repository.TourPackageRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Administrator write operations for tour packages.
 */
@Service
public class AdminTourPackageService {

    private static final String RESOURCE = "Tour package";

    private final TourPackageRepository tourPackageRepository;

    public AdminTourPackageService(TourPackageRepository tourPackageRepository) {
        this.tourPackageRepository = tourPackageRepository;
    }

    @Transactional
    public TourPackage create(
            String slug,
            String name,
            String region,
            String category,
            int durationDays,
            BigDecimal basePriceUsd,
            String summary,
            String description,
            String highlights,
            String imageUrl
    ) {
        String normalizedSlug = AdminCatalogValidation.normalizeSlug(slug);
        AdminCatalogValidation.ensureSlugAvailable(
                tourPackageRepository.existsBySlug(normalizedSlug), RESOURCE, normalizedSlug);

        TourPackage tourPackage = TourPackage.create(
                normalizedSlug, name, region, category, durationDays,
                basePriceUsd, summary, description, highlights, imageUrl
        );
        return tourPackageRepository.save(tourPackage);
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
            String summary,
            String description,
            String highlights,
            String imageUrl
    ) {
        TourPackage existing = tourPackageRepository.findById(id)
                .orElseThrow(() -> AdminCatalogValidation.notFound(RESOURCE, id));

        String normalizedSlug = AdminCatalogValidation.normalizeSlug(slug);
        AdminCatalogValidation.ensureSlugAvailable(
                tourPackageRepository.existsBySlugAndIdNot(normalizedSlug, id), RESOURCE, normalizedSlug);

        existing.update(
                normalizedSlug, name, region, category, durationDays,
                basePriceUsd, summary, description, highlights, imageUrl
        );
        return tourPackageRepository.save(existing);
    }

    @Transactional
    public void delete(UUID id) {
        TourPackage existing = tourPackageRepository.findById(id)
                .orElseThrow(() -> AdminCatalogValidation.notFound(RESOURCE, id));
        tourPackageRepository.deleteById(existing.getId());
    }
}
