package com.ethiotour.backend.service.repository;

import com.ethiotour.backend.domain.model.EventFestival;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

/**
 * Persistence boundary for Ethiopian events and festivals catalog operations.
 */
public interface EventFestivalRepository {

    Page<EventFestival> search(String query, String region, String eventMonth, Pageable pageable);

    Optional<EventFestival> findById(UUID id);

    Optional<EventFestival> findBySlug(String slug);

    boolean existsBySlug(String slug);

    EventFestival save(EventFestival event);

    void deleteById(UUID id);
}
