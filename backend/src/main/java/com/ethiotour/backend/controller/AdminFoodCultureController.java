package com.ethiotour.backend.controller;

import com.ethiotour.backend.dto.request.AdminFoodCultureRequest;
import com.ethiotour.backend.dto.response.AdminFoodCultureResponse;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.service.AdminFoodCultureService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

/**
 * Administrator endpoints for creating, updating, and deleting food and culture items.
 */
@RestController
@RequestMapping("/api/v1/admin/food-culture")
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin Food & Culture", description = "Administrator CRUD endpoints for food and culture catalog items")
@SecurityRequirement(name = "bearerAuth")
public class AdminFoodCultureController {

    private final AdminFoodCultureService adminFoodCultureService;

    public AdminFoodCultureController(AdminFoodCultureService adminFoodCultureService) {
        this.adminFoodCultureService = adminFoodCultureService;
    }

    @PostMapping
    @Operation(summary = "Create food and culture item", description = "Creates a new food and culture catalog item. Requires ADMIN role.")
    public ResponseEntity<ApiResponse<AdminFoodCultureResponse>> create(
            @Valid @RequestBody AdminFoodCultureRequest request
    ) {
        var created = adminFoodCultureService.create(
                request.slug(),
                request.name(),
                request.region(),
                request.category(),
                request.itemType(),
                request.summary(),
                request.description(),
                request.imageUrl()
        );
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Food and culture item created", AdminFoodCultureResponse.fromDomain(created)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update food and culture item", description = "Updates an existing food and culture item by ID. Requires ADMIN role.")
    public ResponseEntity<ApiResponse<AdminFoodCultureResponse>> update(
            @PathVariable UUID id,
            @Valid @RequestBody AdminFoodCultureRequest request
    ) {
        var updated = adminFoodCultureService.update(
                id,
                request.slug(),
                request.name(),
                request.region(),
                request.category(),
                request.itemType(),
                request.summary(),
                request.description(),
                request.imageUrl()
        );
        return ResponseEntity.ok(ApiResponse.ok("Food and culture item updated", AdminFoodCultureResponse.fromDomain(updated)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete food and culture item", description = "Deletes a food and culture item by ID. Requires ADMIN role.")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        adminFoodCultureService.delete(id);
        return ResponseEntity.ok(ApiResponse.ok("Food and culture item deleted", null));
    }
}
