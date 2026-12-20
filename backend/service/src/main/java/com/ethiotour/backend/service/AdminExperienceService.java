package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.Experience;
import com.ethiotour.backend.service.repository.ExperienceRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/**
 * Coordinates administrator CRUD operations for tourism experiences.
 */
@Service
public class AdminExperienceService {

    private static final Map<String, String> ALLOWED_SORT_FIELDS = Map.of(
            "name", "name",
            "region", "region",
            "category", "category",
            "durationHours", "durationHours",
            "priceUsd", "priceUsd",
            "createdAt", "createdAt",
            "updatedAt", "updatedAt"
    );

    private final ExperienceRepository experienceRepository;

    public AdminExperienceService(ExperienceRepository experienceRepository) {
        this.experienceRepository = experienceRepository;
    }

    @Transactional(readOnly = true)
    public Page<Experience> listExperiences(
            String query,
            String category,
            String region,
            UUID destinationId,
            int page,
            int size,
            String sort
    ) {
        Pageable pageable = CatalogQuerySupport.buildPageable(page, size, sort, ALLOWED_SORT_FIELDS, "name");
        return experienceRepository.findAll(
                normalizeOptional(query),
                normalizeOptional(category),
                normalizeOptional(region),
                destinationId,
                false,
                pageable
        );
    }

    @Transactional(readOnly = true)
    public Experience getById(UUID id) {
        return experienceRepository.findById(id)
                .orElseThrow(() -> new DomainException(DomainErrorCode.NOT_FOUND, "Experience not found: " + id));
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
            String imageUrl,
            String locationLabel,
            String durationLabel,
            String bestTime,
            String practicalInfo,
            boolean featured,
            boolean published
    ) {
        String normalizedSlug = normalizeRequired(slug, "Slug").toLowerCase(Locale.ROOT);
        if (experienceRepository.existsBySlug(normalizedSlug)) {
            throw new DomainException(DomainErrorCode.CONFLICT, "Experience slug already exists: " + normalizedSlug);
        }
        Instant now = Instant.now();
        Experience created = new Experience(
                UUID.randomUUID(),
                normalizedSlug,
                normalizeRequired(name, "Name"),
                normalizeRequired(region, "Region"),
                normalizeRequired(category, "Category"),
                destinationId,
                Math.max(1, durationHours),
                priceUsd != null ? priceUsd : BigDecimal.ZERO,
                normalizeRequired(summary, "Summary"),
                normalizeRequired(description, "Description"),
                normalizeOptional(imageUrl),
                normalizeOptional(locationLabel) != null ? locationLabel.trim() : region.trim(),
                normalizeOptional(durationLabel) != null ? durationLabel.trim() : Math.max(1, durationHours) + " hours",
                normalizeOptional(bestTime),
                normalizeOptional(practicalInfo),
                featured,
                published,
                now,
                now
        );
        return experienceRepository.save(created);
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
            String imageUrl,
            String locationLabel,
            String durationLabel,
            String bestTime,
            String practicalInfo,
            boolean featured,
            boolean published
    ) {
        Experience existing = getById(id);
        String normalizedSlug = normalizeRequired(slug, "Slug").toLowerCase(Locale.ROOT);
        if (!existing.slug().equalsIgnoreCase(normalizedSlug) && experienceRepository.existsBySlug(normalizedSlug)) {
            throw new DomainException(DomainErrorCode.CONFLICT, "Experience slug already exists: " + normalizedSlug);
        }
        Experience updated = new Experience(
                existing.id(),
                normalizedSlug,
                normalizeRequired(name, "Name"),
                normalizeRequired(region, "Region"),
                normalizeRequired(category, "Category"),
                destinationId,
                Math.max(1, durationHours),
                priceUsd != null ? priceUsd : existing.priceUsd(),
                normalizeRequired(summary, "Summary"),
                normalizeRequired(description, "Description"),
                normalizeOptional(imageUrl),
                normalizeOptional(locationLabel) != null ? locationLabel.trim() : region.trim(),
                normalizeOptional(durationLabel) != null ? durationLabel.trim() : Math.max(1, durationHours) + " hours",
                normalizeOptional(bestTime),
                normalizeOptional(practicalInfo),
                featured,
                published,
                existing.createdAt(),
                Instant.now()
        );
        return experienceRepository.save(updated);
    }

    @Transactional
    public Experience updatePublishStatus(UUID id, boolean published) {
        Experience existing = getById(id);
        Experience updated = new Experience(
                existing.id(), existing.slug(), existing.name(), existing.region(), existing.category(),
                existing.destinationId(), existing.durationHours(), existing.priceUsd(),
                existing.summary(), existing.description(), existing.imageUrl(),
                existing.locationLabel(), existing.durationLabel(), existing.bestTime(), existing.practicalInfo(),
                existing.featured(), published, existing.createdAt(), Instant.now()
        );
        return experienceRepository.save(updated);
    }

    @Transactional
    public void delete(UUID id) {
        getById(id);
        experienceRepository.deleteById(id);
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
