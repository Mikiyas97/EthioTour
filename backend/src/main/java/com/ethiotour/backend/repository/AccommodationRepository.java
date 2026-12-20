package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.model.Accommodation;

import java.util.Optional;
import java.util.UUID;

/**
 * Persistence boundary for accommodations.
 */
public interface AccommodationRepository {

    Optional<Accommodation> findById(UUID id);

    boolean existsBySlug(String slug);

    boolean existsBySlugAndIdNot(String slug, UUID id);

    Accommodation save(Accommodation accommodation);

    void deleteById(UUID id);
}
