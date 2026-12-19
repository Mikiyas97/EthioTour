package com.ethiotour.backend.repository;

import com.ethiotour.backend.service.repository.FoodCultureRepository;
import com.ethiotour.backend.domain.model.FoodCultureItem;
import com.ethiotour.backend.repository.entity.FoodCultureEntity;
import com.ethiotour.backend.repository.jpa.FoodCultureJpaRepository;
import com.ethiotour.backend.repository.specification.CatalogSpecifications;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/**
 * JPA-backed implementation of {@link FoodCultureRepository}.
 */
@Repository
public class JpaFoodCultureRepository implements FoodCultureRepository {

    private final FoodCultureJpaRepository foodCultureJpaRepository;

    public JpaFoodCultureRepository(FoodCultureJpaRepository foodCultureJpaRepository) {
        this.foodCultureJpaRepository = foodCultureJpaRepository;
    }

    @Override
    public Page<FoodCultureItem> findAll(String query, String category, String region, Pageable pageable) {
        Specification<FoodCultureEntity> spec = CatalogSpecifications.combineAnd(
                CatalogSpecifications.searchText(query, "name", "summary", "description", "itemType", "region", "category"),
                CatalogSpecifications.equalIgnoreCase("category", category),
                CatalogSpecifications.equalIgnoreCase("region", region)
        );
        return foodCultureJpaRepository.findAll(spec, pageable).map(FoodCultureEntity::toDomain);
    }

    @Override
    public Optional<FoodCultureItem> findById(UUID id) {
        return foodCultureJpaRepository.findById(id).map(FoodCultureEntity::toDomain);
    }

    @Override
    public Optional<FoodCultureItem> findBySlug(String slug) {
        return foodCultureJpaRepository.findBySlug(slug).map(FoodCultureEntity::toDomain);
    }
}
