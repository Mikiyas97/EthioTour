package com.ethiotour.backend.controller;

import com.ethiotour.backend.dto.request.AdminDestinationRequest;
import com.ethiotour.backend.dto.response.AdminDestinationResponse;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.service.AdminDestinationService;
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
 * Administrator endpoints for creating, updating, and deleting tourism destinations.
 */
@RestController
@RequestMapping("/api/v1/admin/destinations")
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin Destinations", description = "Administrator CRUD endpoints for destinations")
@SecurityRequirement(name = "bearerAuth")
public class AdminDestinationController {

    private final AdminDestinationService adminDestinationService;

    public AdminDestinationController(AdminDestinationService adminDestinationService) {
        this.adminDestinationService = adminDestinationService;
    }

    @PostMapping
    @Operation(summary = "Create destination", description = "Creates a new destination catalog item. Requires ADMIN role.")
    public ResponseEntity<ApiResponse<AdminDestinationResponse>> create(
            @Valid @RequestBody AdminDestinationRequest request
    ) {
        var created = adminDestinationService.create(
                request.code(),
                request.slug(),
                request.name(),
                request.region(),
                request.category(),
                request.summary(),
                request.description(),
                request.highlights(),
                request.bestTimeToVisit(),
                request.imageUrl(),
                Boolean.TRUE.equals(request.featured())
        );
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Destination created", AdminDestinationResponse.fromDomain(created)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update destination", description = "Updates an existing destination by ID. Requires ADMIN role.")
    public ResponseEntity<ApiResponse<AdminDestinationResponse>> update(
            @PathVariable UUID id,
            @Valid @RequestBody AdminDestinationRequest request
    ) {
        var updated = adminDestinationService.update(
                id,
                request.code(),
                request.slug(),
                request.name(),
                request.region(),
                request.category(),
                request.summary(),
                request.description(),
                request.highlights(),
                request.bestTimeToVisit(),
                request.imageUrl(),
                Boolean.TRUE.equals(request.featured())
        );
        return ResponseEntity.ok(ApiResponse.ok("Destination updated", AdminDestinationResponse.fromDomain(updated)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete destination", description = "Deletes a destination by ID. Requires ADMIN role.")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        adminDestinationService.delete(id);
        return ResponseEntity.ok(ApiResponse.ok("Destination deleted", null));
    }
}
