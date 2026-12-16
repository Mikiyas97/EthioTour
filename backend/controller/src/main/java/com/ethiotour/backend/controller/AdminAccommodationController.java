package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.model.Accommodation;
import com.ethiotour.backend.dto.request.PublishStatusRequest;
import com.ethiotour.backend.dto.request.SaveAccommodationRequest;
import com.ethiotour.backend.dto.response.AccommodationResponse;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.PagedResponse;
import com.ethiotour.backend.service.AdminAccommodationService;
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
 * Administrator CRUD endpoints for accommodations and room options.
 */
@RestController
@RequestMapping({"/api/v1/admin/accommodations", "/api/v1/admin/hotels"})
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin Accommodations", description = "Administrator CRUD endpoints for hotels and lodges")
@SecurityRequirement(name = "bearerAuth")
public class AdminAccommodationController {

    private final AdminAccommodationService adminAccommodationService;

    public AdminAccommodationController(AdminAccommodationService adminAccommodationService) {
        this.adminAccommodationService = adminAccommodationService;
    }

    @PostMapping
    @Operation(summary = "Create accommodation")
    public ResponseEntity<ApiResponse<AccommodationResponse>> create(@Valid @RequestBody SaveAccommodationRequest req) {
        Accommodation created = adminAccommodationService.create(
                req.slug(), req.name(), req.region(), req.category(), req.accommodationType(), req.priceTier(),
                req.nightlyRateUsd(), req.summary(), req.description(), req.imageUrl(), req.destinationIds(),
                req.priceRangeDisplay(), req.minPriceEtb(), req.maxPriceEtb(), req.rating(),
                req.amenities(), req.gallery(), req.rooms(),
                Boolean.TRUE.equals(req.featured()), req.published() == null || req.published()
        );
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Accommodation created", AccommodationResponse.fromDomain(created)));
    }

    @GetMapping
    @Operation(summary = "List all accommodations (admin)")
    public ResponseEntity<ApiResponse<PagedResponse<AccommodationResponse>>> list(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String region,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String priceTier,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) String sort
    ) {
        Page<Accommodation> results = adminAccommodationService.listAccommodations(q, region, type, priceTier, page, size, sort);
        return ResponseEntity.ok(ApiResponse.ok(PagedResponse.from(results, AccommodationResponse::fromDomain)));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get accommodation by ID (admin)")
    public ResponseEntity<ApiResponse<AccommodationResponse>> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(ApiResponse.ok(AccommodationResponse.fromDomain(adminAccommodationService.getById(id))));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update accommodation")
    public ResponseEntity<ApiResponse<AccommodationResponse>> update(
            @PathVariable UUID id,
            @Valid @RequestBody SaveAccommodationRequest req
    ) {
        Accommodation updated = adminAccommodationService.update(
                id, req.slug(), req.name(), req.region(), req.category(), req.accommodationType(), req.priceTier(),
                req.nightlyRateUsd(), req.summary(), req.description(), req.imageUrl(), req.destinationIds(),
                req.priceRangeDisplay(), req.minPriceEtb(), req.maxPriceEtb(), req.rating(),
                req.amenities(), req.gallery(), req.rooms(),
                Boolean.TRUE.equals(req.featured()), req.published() == null || req.published()
        );
        return ResponseEntity.ok(ApiResponse.ok("Accommodation updated", AccommodationResponse.fromDomain(updated)));
    }

    @PatchMapping("/{id}/publish")
    @Operation(summary = "Toggle accommodation visibility")
    public ResponseEntity<ApiResponse<AccommodationResponse>> publish(
            @PathVariable UUID id,
            @RequestBody PublishStatusRequest req
    ) {
        Accommodation updated = adminAccommodationService.updatePublishStatus(id, req.published());
        return ResponseEntity.ok(ApiResponse.ok("Accommodation visibility updated", AccommodationResponse.fromDomain(updated)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete accommodation")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        adminAccommodationService.delete(id);
        return ResponseEntity.ok(ApiResponse.ok("Accommodation deleted", null));
    }
}
