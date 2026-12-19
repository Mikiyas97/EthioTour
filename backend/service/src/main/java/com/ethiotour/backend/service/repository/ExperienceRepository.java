package com.ethiotour.backend.service.repository;

import com.ethiotour.backend.domain.model.Experience;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

/**
 * Persistence boundary for public tourism experiences.
 */
public interface ExperienceRepository {

    Page<Experience> findAll(String query, String category, String region, UUID destinationId, Pageable pageable);

    Optional<Experience> findById(UUID id);

    Optional<Experience> findBySlug(String slug);
}
