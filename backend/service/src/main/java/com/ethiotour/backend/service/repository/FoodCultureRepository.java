package com.ethiotour.backend.service.repository;

import com.ethiotour.backend.domain.model.FoodCultureItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

/**
 * Persistence boundary for public food and culture items.
 */
public interface FoodCultureRepository {

    Page<FoodCultureItem> findAll(String query, String category, String region, Pageable pageable);

    Optional<FoodCultureItem> findById(UUID id);

    Optional<FoodCultureItem> findBySlug(String slug);
}
