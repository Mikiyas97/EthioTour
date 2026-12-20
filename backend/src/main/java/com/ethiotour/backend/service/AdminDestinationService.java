package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.model.Destination;
import com.ethiotour.backend.repository.DestinationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;
import java.util.UUID;

/**
 * Administrator write operations for tourism destinations.
 */
@Service
public class AdminDestinationService {

    private static final String RESOURCE = "Destination";

    private final DestinationRepository destinationRepository;

    public AdminDestinationService(DestinationRepository destinationRepository) {
        this.destinationRepository = destinationRepository;
    }

    @Transactional
    public Destination create(
            String code,
            String slug,
            String name,
            String region,
            String category,
            String summary,
            String description,
            String highlights,
            String bestTimeToVisit,
            String imageUrl,
            boolean featured
    ) {
        String normalizedSlug = AdminCatalogValidation.normalizeSlug(slug);
        String normalizedCode = code == null ? "" : code.trim().toUpperCase(Locale.ROOT);
        AdminCatalogValidation.ensureSlugAvailable(
                destinationRepository.existsBySlug(normalizedSlug), RESOURCE, normalizedSlug);
        AdminCatalogValidation.ensureCodeAvailable(
                destinationRepository.existsByCodeIgnoreCase(normalizedCode), RESOURCE, normalizedCode);

        Destination destination = Destination.create(
                normalizedCode, normalizedSlug, name, region, category,
                summary, description, highlights, bestTimeToVisit, imageUrl, featured
        );
        return destinationRepository.save(destination);
    }

    @Transactional
    public Destination update(
            UUID id,
            String code,
            String slug,
            String name,
            String region,
            String category,
            String summary,
            String description,
            String highlights,
            String bestTimeToVisit,
            String imageUrl,
            boolean featured
    ) {
        Destination existing = destinationRepository.findById(id)
                .orElseThrow(() -> AdminCatalogValidation.notFound(RESOURCE, id));

        String normalizedSlug = AdminCatalogValidation.normalizeSlug(slug);
        String normalizedCode = code == null ? "" : code.trim().toUpperCase(Locale.ROOT);
        AdminCatalogValidation.ensureSlugAvailable(
                destinationRepository.existsBySlugAndIdNot(normalizedSlug, id), RESOURCE, normalizedSlug);
        AdminCatalogValidation.ensureCodeAvailable(
                destinationRepository.existsByCodeIgnoreCaseAndIdNot(normalizedCode, id), RESOURCE, normalizedCode);

        existing.update(
                normalizedCode, normalizedSlug, name, region, category,
                summary, description, highlights, bestTimeToVisit, imageUrl, featured
        );
        return destinationRepository.save(existing);
    }

    @Transactional
    public void delete(UUID id) {
        Destination existing = destinationRepository.findById(id)
                .orElseThrow(() -> AdminCatalogValidation.notFound(RESOURCE, id));
        destinationRepository.deleteById(existing.getId());
    }
}
