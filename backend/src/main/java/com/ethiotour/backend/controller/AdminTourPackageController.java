package com.ethiotour.backend.controller;

import com.ethiotour.backend.dto.request.AdminTourPackageRequest;
import com.ethiotour.backend.dto.response.AdminTourPackageResponse;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.service.AdminTourPackageService;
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
 * Administrator endpoints for creating, updating, and deleting tour packages.
 */
@RestController
@RequestMapping("/api/v1/admin/packages")
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin Tour Packages", description = "Administrator CRUD endpoints for tour packages")
@SecurityRequirement(name = "bearerAuth")
public class AdminTourPackageController {

    private final AdminTourPackageService adminTourPackageService;

    public AdminTourPackageController(AdminTourPackageService adminTourPackageService) {
        this.adminTourPackageService = adminTourPackageService;
    }

    @PostMapping
    @Operation(summary = "Create tour package", description = "Creates a new tour package catalog item. Requires ADMIN role.")
    public ResponseEntity<ApiResponse<AdminTourPackageResponse>> create(
            @Valid @RequestBody AdminTourPackageRequest request
    ) {
        var created = adminTourPackageService.create(
                request.slug(),
                request.name(),
                request.region(),
                request.category(),
                request.durationDays(),
                request.basePriceUsd(),
                request.summary(),
                request.description(),
                request.highlights(),
                request.imageUrl()
        );
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Tour package created", AdminTourPackageResponse.fromDomain(created)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update tour package", description = "Updates an existing tour package by ID. Requires ADMIN role.")
    public ResponseEntity<ApiResponse<AdminTourPackageResponse>> update(
            @PathVariable UUID id,
            @Valid @RequestBody AdminTourPackageRequest request
    ) {
        var updated = adminTourPackageService.update(
                id,
                request.slug(),
                request.name(),
                request.region(),
                request.category(),
                request.durationDays(),
                request.basePriceUsd(),
                request.summary(),
                request.description(),
                request.highlights(),
                request.imageUrl()
        );
        return ResponseEntity.ok(ApiResponse.ok("Tour package updated", AdminTourPackageResponse.fromDomain(updated)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete tour package", description = "Deletes a tour package by ID. Requires ADMIN role.")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        adminTourPackageService.delete(id);
        return ResponseEntity.ok(ApiResponse.ok("Tour package deleted", null));
    }
}
