package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.model.FoodCulture;

import java.util.Optional;
import java.util.UUID;

/**
 * Persistence boundary for food and culture items.
 */
public interface FoodCultureRepository {

    Optional<FoodCulture> findById(UUID id);

    boolean existsBySlug(String slug);

    boolean existsBySlugAndIdNot(String slug, UUID id);

    FoodCulture save(FoodCulture item);

    void deleteById(UUID id);
}
