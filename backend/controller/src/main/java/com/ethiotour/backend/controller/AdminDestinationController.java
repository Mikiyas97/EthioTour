package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.model.Destination;
import com.ethiotour.backend.dto.request.CreateDestinationRequest;
import com.ethiotour.backend.dto.request.PublishStatusRequest;
import com.ethiotour.backend.dto.request.UpdateDestinationRequest;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.DestinationDetailDto;
import com.ethiotour.backend.dto.response.DestinationSummaryDto;
import com.ethiotour.backend.dto.response.PagedResponse;
import com.ethiotour.backend.service.AdminDestinationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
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
 * Administrator CRUD endpoints for managing Ethiopian tourism destinations.
 */
@RestController
@RequestMapping("/api/v1/admin/destinations")
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin Destinations", description = "Administrator CRUD endpoints for tourism destinations")
@SecurityRequirement(name = "bearerAuth")
public class AdminDestinationController {

    private final AdminDestinationService adminDestinationService;

    public AdminDestinationController(AdminDestinationService adminDestinationService) {
        this.adminDestinationService = adminDestinationService;
    }

    @PostMapping
    @Operation(summary = "Create destination", description = "Creates a new destination record. Requires ROLE_ADMIN.")
    public ResponseEntity<ApiResponse<DestinationDetailDto>> createDestination(
            @Valid @RequestBody CreateDestinationRequest request
    ) {
        Destination created = adminDestinationService.createDestination(
                request.code(),
                request.slug(),
                request.name(),
                request.region(),
                request.category(),
                request.categories(),
                request.summary(),
                request.description(),
                request.culturalNote(),
                request.safetyGuideline(),
                request.ticketPriceRaw(),
                request.entryFeeEtb(),
                request.openingHoursRaw(),
                request.openingHoursDisplay(),
                request.highlights(),
                request.bestTimeToVisit(),
                request.imageUrl(),
                request.gallery(),
                Boolean.TRUE.equals(request.unesco()),
                Boolean.TRUE.equals(request.featured()),
                request.published() == null || request.published()
        );
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Destination created", DestinationDetailDto.fromDomain(created)));
    }

    @GetMapping
    @Operation(summary = "List all destinations (admin)", description = "Returns paginated destinations with optional filtering and allowlisted sorting. Requires ROLE_ADMIN.")
    public ResponseEntity<ApiResponse<PagedResponse<DestinationSummaryDto>>> listDestinations(
            @Parameter(description = "Case-insensitive search across name, summary, and region")
            @RequestParam(required = false) String q,
            @Parameter(description = "Filter by exact region name (case-insensitive)")
            @RequestParam(required = false) String region,
            @Parameter(description = "Filter by exact category name (case-insensitive)")
            @RequestParam(required = false) String category,
            @Parameter(description = "Zero-based page index")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size (1-100)")
            @RequestParam(defaultValue = "20") int size,
            @Parameter(description = "Sort expression 'field' or 'field,asc|desc' (allowed: name, region, category, code, featured, createdAt, updatedAt)")
            @RequestParam(required = false) String sort
    ) {
        Page<Destination> results = adminDestinationService.listDestinations(q, region, category, page, size, sort);
        return ResponseEntity.ok(ApiResponse.ok(PagedResponse.from(results, DestinationSummaryDto::fromDomain)));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get destination by ID (admin)", description = "Returns full destination details by UUID. Requires ROLE_ADMIN.")
    public ResponseEntity<ApiResponse<DestinationDetailDto>> getDestination(
            @Parameter(description = "Destination UUID")
            @PathVariable UUID id
    ) {
        Destination destination = adminDestinationService.getDestinationById(id);
        return ResponseEntity.ok(ApiResponse.ok(DestinationDetailDto.fromDomain(destination)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update destination", description = "Updates an existing destination record by UUID. Requires ROLE_ADMIN.")
    public ResponseEntity<ApiResponse<DestinationDetailDto>> updateDestination(
            @Parameter(description = "Destination UUID")
            @PathVariable UUID id,
            @Valid @RequestBody UpdateDestinationRequest request
    ) {
        Destination updated = adminDestinationService.updateDestination(
                id,
                request.code(),
                request.slug(),
                request.name(),
                request.region(),
                request.category(),
                request.categories(),
                request.summary(),
                request.description(),
                request.culturalNote(),
                request.safetyGuideline(),
                request.ticketPriceRaw(),
                request.entryFeeEtb(),
                request.openingHoursRaw(),
                request.openingHoursDisplay(),
                request.highlights(),
                request.bestTimeToVisit(),
                request.imageUrl(),
                request.gallery(),
                Boolean.TRUE.equals(request.unesco()),
                Boolean.TRUE.equals(request.featured()),
                request.published() == null || request.published()
        );
        return ResponseEntity.ok(ApiResponse.ok("Destination updated", DestinationDetailDto.fromDomain(updated)));
    }

    @PatchMapping("/{id}/publish")
    @Operation(summary = "Toggle destination publish status", description = "Publishes or hides a destination from public endpoints. Requires ROLE_ADMIN.")
    public ResponseEntity<ApiResponse<DestinationDetailDto>> updatePublishStatus(
            @PathVariable UUID id,
            @RequestBody PublishStatusRequest request
    ) {
        Destination updated = adminDestinationService.updatePublishStatus(id, request.published());
        return ResponseEntity.ok(ApiResponse.ok("Destination visibility updated", DestinationDetailDto.fromDomain(updated)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete destination", description = "Deletes a destination record by UUID. Requires ROLE_ADMIN.")
    public ResponseEntity<ApiResponse<Void>> deleteDestination(
            @Parameter(description = "Destination UUID")
            @PathVariable UUID id
    ) {
        adminDestinationService.deleteDestination(id);
        return ResponseEntity.ok(ApiResponse.ok("Destination deleted", null));
    }
}
