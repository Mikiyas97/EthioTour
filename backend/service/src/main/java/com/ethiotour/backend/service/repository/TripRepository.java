package com.ethiotour.backend.service.repository;

import com.ethiotour.backend.domain.model.Trip;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Persistence boundary for visitor trip itineraries.
 */
public interface TripRepository {

    Trip save(Trip trip);

    Optional<Trip> findById(UUID id);

    List<Trip> findByUserId(UUID userId);

    void deleteById(UUID id);
}
