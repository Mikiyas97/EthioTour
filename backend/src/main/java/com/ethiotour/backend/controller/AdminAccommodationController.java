package com.ethiotour.backend.controller;

import com.ethiotour.backend.dto.request.AdminAccommodationRequest;
import com.ethiotour.backend.dto.response.AdminAccommodationResponse;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.service.AdminAccommodationService;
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
 * Administrator endpoints for creating, updating, and deleting accommodations.
 */
@RestController
@RequestMapping("/api/v1/admin/accommodations")
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin Accommodations", description = "Administrator CRUD endpoints for accommodations")
@SecurityRequirement(name = "bearerAuth")
public class AdminAccommodationController {

    private final AdminAccommodationService adminAccommodationService;

    public AdminAccommodationController(AdminAccommodationService adminAccommodationService) {
        this.adminAccommodationService = adminAccommodationService;
    }

    @PostMapping
    @Operation(summary = "Create accommodation", description = "Creates a new accommodation catalog item. Requires ADMIN role.")
    public ResponseEntity<ApiResponse<AdminAccommodationResponse>> create(
            @Valid @RequestBody AdminAccommodationRequest request
    ) {
        var created = adminAccommodationService.create(
                request.slug(),
                request.name(),
                request.region(),
                request.category(),
                request.accommodationType(),
                request.priceTier(),
                request.nightlyRateUsd(),
                request.summary(),
                request.description(),
                request.imageUrl()
        );
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Accommodation created", AdminAccommodationResponse.fromDomain(created)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update accommodation", description = "Updates an existing accommodation by ID. Requires ADMIN role.")
    public ResponseEntity<ApiResponse<AdminAccommodationResponse>> update(
            @PathVariable UUID id,
            @Valid @RequestBody AdminAccommodationRequest request
    ) {
        var updated = adminAccommodationService.update(
                id,
                request.slug(),
                request.name(),
                request.region(),
                request.category(),
                request.accommodationType(),
                request.priceTier(),
                request.nightlyRateUsd(),
                request.summary(),
                request.description(),
                request.imageUrl()
        );
        return ResponseEntity.ok(ApiResponse.ok("Accommodation updated", AdminAccommodationResponse.fromDomain(updated)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete accommodation", description = "Deletes an accommodation by ID. Requires ADMIN role.")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        adminAccommodationService.delete(id);
        return ResponseEntity.ok(ApiResponse.ok("Accommodation deleted", null));
    }
}
