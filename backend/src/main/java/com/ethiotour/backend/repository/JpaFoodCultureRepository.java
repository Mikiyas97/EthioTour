package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.model.FoodCulture;
import com.ethiotour.backend.repository.entity.FoodCultureEntity;
import com.ethiotour.backend.repository.jpa.FoodCultureJpaRepository;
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
    public Optional<FoodCulture> findById(UUID id) {
        return foodCultureJpaRepository.findById(id).map(FoodCultureEntity::toDomain);
    }

    @Override
    public boolean existsBySlug(String slug) {
        return foodCultureJpaRepository.existsBySlug(slug);
    }

    @Override
    public boolean existsBySlugAndIdNot(String slug, UUID id) {
        return foodCultureJpaRepository.existsBySlugAndIdNot(slug, id);
    }

    @Override
    public FoodCulture save(FoodCulture item) {
        return foodCultureJpaRepository.save(FoodCultureEntity.fromDomain(item)).toDomain();
    }

    @Override
    public void deleteById(UUID id) {
        foodCultureJpaRepository.deleteById(id);
    }
}
