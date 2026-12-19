package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.model.FoodCultureItem;
import com.ethiotour.backend.service.repository.FoodCultureRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

/**
 * Coordinates public food and culture catalog search and detail retrieval.
 */
@Service
public class FoodCultureService {

    private static final Map<String, String> ALLOWED_SORT_FIELDS = Map.ofEntries(
            Map.entry("name", "name"),
            Map.entry("region", "region"),
            Map.entry("category", "category"),
            Map.entry("itemType", "itemType"),
            Map.entry("item_type", "itemType"),
            Map.entry("createdAt", "createdAt"),
            Map.entry("created_at", "createdAt"),
            Map.entry("updatedAt", "updatedAt"),
            Map.entry("updated_at", "updatedAt")
    );

    private final FoodCultureRepository foodCultureRepository;

    public FoodCultureService(FoodCultureRepository foodCultureRepository) {
        this.foodCultureRepository = foodCultureRepository;
    }

    @Transactional(readOnly = true)
    public Page<FoodCultureItem> listFoodCulture(
            String query,
            String category,
            String region,
            int page,
            int size,
            String sort
    ) {
        Pageable pageable = CatalogQuerySupport.buildPageable(page, size, sort, ALLOWED_SORT_FIELDS, "name");
        return foodCultureRepository.findAll(query, category, region, pageable);
    }

    @Transactional(readOnly = true)
    public FoodCultureItem getFoodCulture(String idOrSlug) {
        return CatalogQuerySupport.resolveByIdOrSlug(
                idOrSlug,
                foodCultureRepository::findById,
                foodCultureRepository::findBySlug,
                "Food and culture item"
        );
    }
}
