package com.ethiotour.backend.service.repository;

import com.ethiotour.backend.domain.model.Region;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Persistence boundary for Ethiopian tourism regions.
 */
public interface RegionRepository {

    List<Region> findAll();

    Optional<Region> findById(UUID id);

    Optional<Region> findBySlug(String slug);
}
