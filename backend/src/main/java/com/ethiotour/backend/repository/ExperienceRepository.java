package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.model.Experience;

import java.util.Optional;
import java.util.UUID;

/**
 * Persistence boundary for tourism experiences.
 */
public interface ExperienceRepository {

    Optional<Experience> findById(UUID id);

    boolean existsBySlug(String slug);

    boolean existsBySlugAndIdNot(String slug, UUID id);

    Experience save(Experience experience);

    void deleteById(UUID id);
}
