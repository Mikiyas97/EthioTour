package com.ethiotour.backend.service.repository;

import com.ethiotour.backend.domain.model.Experience;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

/**
 * Persistence boundary for tourism experiences.
 */
public interface ExperienceRepository {

    default Page<Experience> findAll(String query, String category, String region, UUID destinationId, Pageable pageable) {
        return findAll(query, category, region, destinationId, true, pageable);
    }

    Page<Experience> findAll(
            String query,
            String category,
            String region,
            UUID destinationId,
            boolean publishedOnly,
            Pageable pageable
    );

    Optional<Experience> findById(UUID id);

    Optional<Experience> findBySlug(String slug);

    boolean existsBySlug(String slug);

    Experience save(Experience experience);

    void deleteById(UUID id);
}
