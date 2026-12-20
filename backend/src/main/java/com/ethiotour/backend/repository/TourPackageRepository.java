package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.model.TourPackage;

import java.util.Optional;
import java.util.UUID;

/**
 * Persistence boundary for tour packages.
 */
public interface TourPackageRepository {

    Optional<TourPackage> findById(UUID id);

    boolean existsBySlug(String slug);

    boolean existsBySlugAndIdNot(String slug, UUID id);

    TourPackage save(TourPackage tourPackage);

    void deleteById(UUID id);
}
