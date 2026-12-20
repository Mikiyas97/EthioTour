package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.model.Destination;

import java.util.Optional;
import java.util.UUID;

/**
 * Persistence boundary for tourism destinations.
 */
public interface DestinationRepository {

    Optional<Destination> findById(UUID id);

    boolean existsById(UUID id);

    boolean existsBySlug(String slug);

    boolean existsBySlugAndIdNot(String slug, UUID id);

    boolean existsByCodeIgnoreCase(String code);

    boolean existsByCodeIgnoreCaseAndIdNot(String code, UUID id);

    Destination save(Destination destination);

    void deleteById(UUID id);
}
