package com.ethiotour.backend.service.repository;

import com.ethiotour.backend.domain.model.TourPackage;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

/**
 * Persistence boundary for public tour packages.
 */
public interface TourPackageRepository {

    Page<TourPackage> findAll(String query, Integer durationDays, String category, String region, Pageable pageable);

    Optional<TourPackage> findById(UUID id);

    Optional<TourPackage> findBySlug(String slug);
}
