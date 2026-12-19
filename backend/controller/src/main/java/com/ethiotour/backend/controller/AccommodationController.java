package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.Accommodation;
import com.ethiotour.backend.dto.response.AccommodationResponse;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.PagedResponse;
import com.ethiotour.backend.service.AccommodationService;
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
 * Public informational endpoints for browsing accommodations (no live room inventory).
 */
@RestController
@RequestMapping("/api/v1/accommodations")
@Tag(name = "Accommodations", description = "Public informational accommodation directory endpoints")
public class AccommodationController {

    private final AccommodationService accommodationService;

    public AccommodationController(AccommodationService accommodationService) {
        this.accommodationService = accommodationService;
    }

    @GetMapping
    @Operation(
            summary = "List accommodations",
            description = "Returns a paginated, allowlist-sorted list of informational accommodations filterable by query text, region, type, and priceTier."
    )
    public ResponseEntity<ApiResponse<PagedResponse<AccommodationResponse>>> listAccommodations(
            @Parameter(description = "Keyword search across name, summary, description, region, category, type, and priceTier")
            @RequestParam(required = false) String q,
            @Parameter(description = "Case-insensitive region filter")
            @RequestParam(required = false) String region,
            @Parameter(description = "Case-insensitive accommodation type filter (e.g., HOTEL, ECO_LODGE, LODGE, GUESTHOUSE)")
            @RequestParam(required = false) String type,
            @Parameter(description = "Alias for type")
            @RequestParam(required = false) String accommodationType,
            @Parameter(description = "Case-insensitive price tier filter (e.g., BUDGET, MIDRANGE, LUXURY)")
            @RequestParam(required = false) String priceTier,
            @Parameter(description = "Zero-based page index")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size (1-100)")
            @RequestParam(defaultValue = "20") int size,
            @Parameter(description = "Sort expression 'field' or 'field,asc|desc' (allowed: name, region, category, type, accommodationType, priceTier, nightlyRateUsd, createdAt, updatedAt)")
            @RequestParam(required = false) String sort
    ) {
        String effectiveType = resolveType(type, accommodationType);
        Page<Accommodation> accommodations = accommodationService.listAccommodations(
                q,
                region,
                effectiveType,
                priceTier,
                page,
                size,
                sort
        );
        return ResponseEntity.ok(ApiResponse.ok(PagedResponse.from(accommodations, AccommodationResponse::fromDomain)));
    }

    @GetMapping("/{idOrSlug}")
    @Operation(
            summary = "Get accommodation details",
            description = "Retrieves informational accommodation details by UUID or slug (no live room inventory)."
    )
    public ResponseEntity<ApiResponse<AccommodationResponse>> getAccommodation(@PathVariable String idOrSlug) {
        Accommodation accommodation = accommodationService.getAccommodation(idOrSlug);
        return ResponseEntity.ok(ApiResponse.ok(AccommodationResponse.fromDomain(accommodation)));
    }

    private String resolveType(String type, String accommodationType) {
        if (type != null && !type.isBlank()
                && accommodationType != null && !accommodationType.isBlank()
                && !type.trim().equalsIgnoreCase(accommodationType.trim())) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    "Parameters 'type' and 'accommodationType' must match when both are provided"
            );
        }
        return (type != null && !type.isBlank()) ? type : accommodationType;
    }
}
