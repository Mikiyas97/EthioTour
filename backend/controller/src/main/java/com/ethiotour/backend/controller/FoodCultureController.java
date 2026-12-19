package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.model.FoodCultureItem;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.FoodCultureResponse;
import com.ethiotour.backend.dto.response.PagedResponse;
import com.ethiotour.backend.service.FoodCultureService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Public endpoints for exploring Ethiopian culinary and cultural heritage items.
 */
@RestController
@RequestMapping("/api/v1/food-culture")
@Tag(name = "Food & Culture", description = "Public Ethiopian food and cultural heritage catalog endpoints")
public class FoodCultureController {

    private final FoodCultureService foodCultureService;

    public FoodCultureController(FoodCultureService foodCultureService) {
        this.foodCultureService = foodCultureService;
    }

    @GetMapping
    @Operation(
            summary = "List food and culture items",
            description = "Returns a paginated, allowlist-sorted list of culinary and cultural items filterable by query text, category, and region."
    )
    public ResponseEntity<ApiResponse<PagedResponse<FoodCultureResponse>>> listFoodCulture(
            @Parameter(description = "Keyword search across name, summary, description, itemType, region, and category")
            @RequestParam(required = false) String q,
            @Parameter(description = "Case-insensitive category filter")
            @RequestParam(required = false) String category,
            @Parameter(description = "Case-insensitive region filter")
            @RequestParam(required = false) String region,
            @Parameter(description = "Zero-based page index")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size (1-100)")
            @RequestParam(defaultValue = "20") int size,
            @Parameter(description = "Sort expression 'field' or 'field,asc|desc' (allowed: name, region, category, itemType, createdAt, updatedAt)")
            @RequestParam(required = false) String sort
    ) {
        Page<FoodCultureItem> items = foodCultureService.listFoodCulture(q, category, region, page, size, sort);
        return ResponseEntity.ok(ApiResponse.ok(PagedResponse.from(items, FoodCultureResponse::fromDomain)));
    }

    @GetMapping("/{idOrSlug}")
    @Operation(
            summary = "Get food and culture item details",
            description = "Retrieves a single food or culture catalog item by its UUID or slug."
    )
    public ResponseEntity<ApiResponse<FoodCultureResponse>> getFoodCulture(@PathVariable String idOrSlug) {
        FoodCultureItem item = foodCultureService.getFoodCulture(idOrSlug);
        return ResponseEntity.ok(ApiResponse.ok(FoodCultureResponse.fromDomain(item)));
    }
}
