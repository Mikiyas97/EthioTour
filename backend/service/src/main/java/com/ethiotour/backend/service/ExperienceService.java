package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.model.Experience;
import com.ethiotour.backend.service.repository.ExperienceRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.UUID;

/**
 * Coordinates public tourism experience search, pagination, and detail lookup.
 */
@Service
public class ExperienceService {

    private static final Map<String, String> ALLOWED_SORT_FIELDS = Map.ofEntries(
            Map.entry("name", "name"),
            Map.entry("region", "region"),
            Map.entry("category", "category"),
            Map.entry("durationHours", "durationHours"),
            Map.entry("duration_hours", "durationHours"),
            Map.entry("priceUsd", "priceUsd"),
            Map.entry("price_usd", "priceUsd"),
            Map.entry("createdAt", "createdAt"),
            Map.entry("created_at", "createdAt"),
            Map.entry("updatedAt", "updatedAt"),
            Map.entry("updated_at", "updatedAt")
    );

    private final ExperienceRepository experienceRepository;

    public ExperienceService(ExperienceRepository experienceRepository) {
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
        return experienceRepository.findAll(query, category, region, destinationId, pageable);
    }

    @Transactional(readOnly = true)
    public Experience getExperience(String idOrSlug) {
        return CatalogQuerySupport.resolveByIdOrSlug(
                idOrSlug,
                experienceRepository::findById,
                experienceRepository::findBySlug,
                "Experience"
        );
    }
}
