package com.ethiotour.backend.service.repository;

import com.ethiotour.backend.domain.model.TourPackage;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

/**
 * Persistence boundary for tour packages.
 */
public interface TourPackageRepository {

    default Page<TourPackage> findAll(String query, Integer durationDays, String category, String region, Pageable pageable) {
        return findAll(query, durationDays, category, region, true, pageable);
    }

    Page<TourPackage> findAll(
            String query,
            Integer durationDays,
            String category,
            String region,
            boolean publishedOnly,
            Pageable pageable
    );

    Optional<TourPackage> findById(UUID id);

    Optional<TourPackage> findBySlug(String slug);

    boolean existsBySlug(String slug);

    TourPackage save(TourPackage tourPackage);

    void deleteById(UUID id);

    long countPublished();
}
