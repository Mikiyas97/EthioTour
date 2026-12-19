package com.ethiotour.backend.service.repository;

import com.ethiotour.backend.domain.model.Accommodation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

/**
 * Persistence boundary for informational accommodation listings.
 */
public interface AccommodationRepository {

    Page<Accommodation> findAll(
            String query,
            String region,
            String accommodationType,
            String priceTier,
            Pageable pageable
    );

    Optional<Accommodation> findById(UUID id);

    Optional<Accommodation> findBySlug(String slug);
}
