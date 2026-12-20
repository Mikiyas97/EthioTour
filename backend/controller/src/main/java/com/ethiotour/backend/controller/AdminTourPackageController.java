package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.model.TourPackage;
import com.ethiotour.backend.dto.request.PublishStatusRequest;
import com.ethiotour.backend.dto.request.SaveTourPackageRequest;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.PagedResponse;
import com.ethiotour.backend.dto.response.TourPackageResponse;
import com.ethiotour.backend.service.AdminTourPackageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

/**
 * Administrator CRUD endpoints for curated tour packages.
 */
@RestController
@RequestMapping({"/api/v1/admin/packages", "/api/v1/admin/tours"})
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin Tour Packages", description = "Administrator CRUD endpoints for tour packages")
@SecurityRequirement(name = "bearerAuth")
public class AdminTourPackageController {

    private final AdminTourPackageService adminTourPackageService;

    public AdminTourPackageController(AdminTourPackageService adminTourPackageService) {
        this.adminTourPackageService = adminTourPackageService;
    }

    @PostMapping
    @Operation(summary = "Create tour package")
    public ResponseEntity<ApiResponse<TourPackageResponse>> create(@Valid @RequestBody SaveTourPackageRequest req) {
        TourPackage created = adminTourPackageService.create(
                req.slug(), req.name(), req.region(), req.category(), req.durationDays(),
                req.basePriceUsd(), req.pricePerPersonEtb(), req.summary(), req.description(),
                req.highlights(), req.imageUrl(), req.durationLabel(), req.difficulty(),
                req.destinationIds(), req.inclusions(), req.exclusions(), req.itinerary(),
                Boolean.TRUE.equals(req.featured()), req.published() == null || req.published()
        );
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Tour package created", TourPackageResponse.fromDomain(created)));
    }

    @GetMapping
    @Operation(summary = "List all tour packages (admin)")
    public ResponseEntity<ApiResponse<PagedResponse<TourPackageResponse>>> list(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) Integer durationDays,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String region,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) String sort
    ) {
        Page<TourPackage> results = adminTourPackageService.listPackages(q, durationDays, category, region, page, size, sort);
        return ResponseEntity.ok(ApiResponse.ok(PagedResponse.from(results, TourPackageResponse::fromDomain)));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get tour package by ID (admin)")
    public ResponseEntity<ApiResponse<TourPackageResponse>> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(ApiResponse.ok(TourPackageResponse.fromDomain(adminTourPackageService.getById(id))));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update tour package")
    public ResponseEntity<ApiResponse<TourPackageResponse>> update(
            @PathVariable UUID id,
            @Valid @RequestBody SaveTourPackageRequest req
    ) {
        TourPackage updated = adminTourPackageService.update(
                id, req.slug(), req.name(), req.region(), req.category(), req.durationDays(),
                req.basePriceUsd(), req.pricePerPersonEtb(), req.summary(), req.description(),
                req.highlights(), req.imageUrl(), req.durationLabel(), req.difficulty(),
                req.destinationIds(), req.inclusions(), req.exclusions(), req.itinerary(),
                Boolean.TRUE.equals(req.featured()), req.published() == null || req.published()
        );
        return ResponseEntity.ok(ApiResponse.ok("Tour package updated", TourPackageResponse.fromDomain(updated)));
    }

    @PatchMapping("/{id}/publish")
    @Operation(summary = "Toggle tour package visibility")
    public ResponseEntity<ApiResponse<TourPackageResponse>> publish(
            @PathVariable UUID id,
            @RequestBody PublishStatusRequest req
    ) {
        TourPackage updated = adminTourPackageService.updatePublishStatus(id, req.published());
        return ResponseEntity.ok(ApiResponse.ok("Tour package visibility updated", TourPackageResponse.fromDomain(updated)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete tour package")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        adminTourPackageService.delete(id);
        return ResponseEntity.ok(ApiResponse.ok("Tour package deleted", null));
    }
}
