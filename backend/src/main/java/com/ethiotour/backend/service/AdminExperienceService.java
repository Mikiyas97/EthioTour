package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.model.Experience;
import com.ethiotour.backend.repository.DestinationRepository;
import com.ethiotour.backend.repository.ExperienceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Administrator write operations for tourism experiences.
 */
@Service
public class AdminExperienceService {

    private static final String RESOURCE = "Experience";

    private final ExperienceRepository experienceRepository;
    private final DestinationRepository destinationRepository;

    public AdminExperienceService(
            ExperienceRepository experienceRepository,
            DestinationRepository destinationRepository
    ) {
        this.experienceRepository = experienceRepository;
        this.destinationRepository = destinationRepository;
    }

    @Transactional
    public Experience create(
            String slug,
            String name,
            String region,
            String category,
            UUID destinationId,
            int durationHours,
            BigDecimal priceUsd,
            String summary,
            String description,
            String imageUrl
    ) {
        String normalizedSlug = AdminCatalogValidation.normalizeSlug(slug);
        AdminCatalogValidation.ensureSlugAvailable(
                experienceRepository.existsBySlug(normalizedSlug), RESOURCE, normalizedSlug);
        verifyDestinationExists(destinationId);

        Experience experience = Experience.create(
                normalizedSlug, name, region, category, destinationId,
                durationHours, priceUsd, summary, description, imageUrl
        );
        return experienceRepository.save(experience);
    }

    @Transactional
    public Experience update(
            UUID id,
            String slug,
            String name,
            String region,
            String category,
            UUID destinationId,
            int durationHours,
            BigDecimal priceUsd,
            String summary,
            String description,
            String imageUrl
    ) {
        Experience existing = experienceRepository.findById(id)
                .orElseThrow(() -> AdminCatalogValidation.notFound(RESOURCE, id));

        String normalizedSlug = AdminCatalogValidation.normalizeSlug(slug);
        AdminCatalogValidation.ensureSlugAvailable(
                experienceRepository.existsBySlugAndIdNot(normalizedSlug, id), RESOURCE, normalizedSlug);
        verifyDestinationExists(destinationId);

        existing.update(
                normalizedSlug, name, region, category, destinationId,
                durationHours, priceUsd, summary, description, imageUrl
        );
        return experienceRepository.save(existing);
    }

    @Transactional
    public void delete(UUID id) {
        Experience existing = experienceRepository.findById(id)
                .orElseThrow(() -> AdminCatalogValidation.notFound(RESOURCE, id));
        experienceRepository.deleteById(existing.getId());
    }

    private void verifyDestinationExists(UUID destinationId) {
        if (destinationId != null && !destinationRepository.existsById(destinationId)) {
            throw AdminCatalogValidation.notFound("Destination", destinationId);
        }
    }
}
