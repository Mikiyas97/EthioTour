package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.model.Itinerary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Persistence boundary for travel itineraries.
 */
public interface ItineraryRepository {

    Itinerary save(Itinerary itinerary);

    Optional<Itinerary> findById(UUID id);

    Optional<Itinerary> findByIdAndUserId(UUID id, UUID userId);

    List<Itinerary> findAllByUserId(UUID userId);

    Page<Itinerary> findByUserId(UUID userId, Pageable pageable);

    boolean existsByIdAndUserId(UUID id, UUID userId);

    void deleteById(UUID id);
}
