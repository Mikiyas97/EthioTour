package com.ethiotour.backend.controller;

import com.ethiotour.backend.dto.request.AdminExperienceRequest;
import com.ethiotour.backend.dto.response.AdminExperienceResponse;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.service.AdminExperienceService;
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
 * Administrator endpoints for creating, updating, and deleting tourism experiences.
 */
@RestController
@RequestMapping("/api/v1/admin/experiences")
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin Experiences", description = "Administrator CRUD endpoints for experiences")
@SecurityRequirement(name = "bearerAuth")
public class AdminExperienceController {

    private final AdminExperienceService adminExperienceService;

    public AdminExperienceController(AdminExperienceService adminExperienceService) {
        this.adminExperienceService = adminExperienceService;
    }

    @PostMapping
    @Operation(summary = "Create experience", description = "Creates a new experience catalog item. Requires ADMIN role.")
    public ResponseEntity<ApiResponse<AdminExperienceResponse>> create(
            @Valid @RequestBody AdminExperienceRequest request
    ) {
        var created = adminExperienceService.create(
                request.slug(),
                request.name(),
                request.region(),
                request.category(),
                request.destinationId(),
                request.durationHours(),
                request.priceUsd(),
                request.summary(),
                request.description(),
                request.imageUrl()
        );
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Experience created", AdminExperienceResponse.fromDomain(created)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update experience", description = "Updates an existing experience by ID. Requires ADMIN role.")
    public ResponseEntity<ApiResponse<AdminExperienceResponse>> update(
            @PathVariable UUID id,
            @Valid @RequestBody AdminExperienceRequest request
    ) {
        var updated = adminExperienceService.update(
                id,
                request.slug(),
                request.name(),
                request.region(),
                request.category(),
                request.destinationId(),
                request.durationHours(),
                request.priceUsd(),
                request.summary(),
                request.description(),
                request.imageUrl()
        );
        return ResponseEntity.ok(ApiResponse.ok("Experience updated", AdminExperienceResponse.fromDomain(updated)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete experience", description = "Deletes an experience by ID. Requires ADMIN role.")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        adminExperienceService.delete(id);
        return ResponseEntity.ok(ApiResponse.ok("Experience deleted", null));
    }
}
