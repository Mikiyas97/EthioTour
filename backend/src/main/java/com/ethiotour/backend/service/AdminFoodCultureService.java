package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.model.FoodCulture;
import com.ethiotour.backend.repository.FoodCultureRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * Administrator write operations for food and culture catalog entries.
 */
@Service
public class AdminFoodCultureService {

    private static final String RESOURCE = "Food and culture item";

    private final FoodCultureRepository foodCultureRepository;

    public AdminFoodCultureService(FoodCultureRepository foodCultureRepository) {
        this.foodCultureRepository = foodCultureRepository;
    }

    @Transactional
    public FoodCulture create(
            String slug,
            String name,
            String region,
            String category,
            String itemType,
            String summary,
            String description,
            String imageUrl
    ) {
        String normalizedSlug = AdminCatalogValidation.normalizeSlug(slug);
        AdminCatalogValidation.ensureSlugAvailable(
                foodCultureRepository.existsBySlug(normalizedSlug), RESOURCE, normalizedSlug);

        FoodCulture item = FoodCulture.create(
                normalizedSlug, name, region, category,
                itemType, summary, description, imageUrl
        );
        return foodCultureRepository.save(item);
    }

    @Transactional
    public FoodCulture update(
            UUID id,
            String slug,
            String name,
            String region,
            String category,
            String itemType,
            String summary,
            String description,
            String imageUrl
    ) {
        FoodCulture existing = foodCultureRepository.findById(id)
                .orElseThrow(() -> AdminCatalogValidation.notFound(RESOURCE, id));

        String normalizedSlug = AdminCatalogValidation.normalizeSlug(slug);
        AdminCatalogValidation.ensureSlugAvailable(
                foodCultureRepository.existsBySlugAndIdNot(normalizedSlug, id), RESOURCE, normalizedSlug);

        existing.update(
                normalizedSlug, name, region, category,
                itemType, summary, description, imageUrl
        );
        return foodCultureRepository.save(existing);
    }

    @Transactional
    public void delete(UUID id) {
        FoodCulture existing = foodCultureRepository.findById(id)
                .orElseThrow(() -> AdminCatalogValidation.notFound(RESOURCE, id));
        foodCultureRepository.deleteById(existing.getId());
    }
}
