package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.model.EventFestival;

import java.util.Optional;
import java.util.UUID;

/**
 * Persistence boundary for events and festivals.
 */
public interface EventFestivalRepository {

    Optional<EventFestival> findById(UUID id);

    boolean existsBySlug(String slug);

    boolean existsBySlugAndIdNot(String slug, UUID id);

    EventFestival save(EventFestival event);

    void deleteById(UUID id);
}
