package com.ethiotour.backend.service.repository;

import com.ethiotour.backend.domain.model.Accommodation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

/**
 * Persistence boundary for accommodation listings.
 */
public interface AccommodationRepository {

    default Page<Accommodation> findAll(
            String query,
            String region,
            String accommodationType,
            String priceTier,
            Pageable pageable
    ) {
        return findAll(query, region, accommodationType, priceTier, true, pageable);
    }

    Page<Accommodation> findAll(
            String query,
            String region,
            String accommodationType,
            String priceTier,
            boolean publishedOnly,
            Pageable pageable
    );

    Optional<Accommodation> findById(UUID id);

    Optional<Accommodation> findBySlug(String slug);

    boolean existsBySlug(String slug);

    Accommodation save(Accommodation accommodation);

    void deleteById(UUID id);

    long countAll();
}
