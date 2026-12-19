package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.TourPackage;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.PackageEstimateResponse;
import com.ethiotour.backend.dto.response.PagedResponse;
import com.ethiotour.backend.dto.response.TourPackageResponse;
import com.ethiotour.backend.service.TourPackageService;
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
 * Public endpoints for browsing tour packages and calculating deterministic trip estimates.
 */
@RestController
@RequestMapping({"/api/v1/packages", "/api/v1/tours"})
@Tag(name = "Tour Packages", description = "Public tour package discovery, details, and price estimation")
public class TourPackageController {

    private final TourPackageService tourPackageService;

    public TourPackageController(TourPackageService tourPackageService) {
        this.tourPackageService = tourPackageService;
    }

    @GetMapping
    @Operation(
            summary = "List tour packages",
            description = "Returns a paginated, allowlist-sorted list of tour packages filterable by query text, duration/durationDays, category, and region."
    )
    public ResponseEntity<ApiResponse<PagedResponse<TourPackageResponse>>> listPackages(
            @Parameter(description = "Keyword search across name, summary, description, highlights, region, and category")
            @RequestParam(required = false) String q,
            @Parameter(description = "Exact package duration in days (alias for durationDays)")
            @RequestParam(required = false) Integer duration,
            @Parameter(description = "Exact package duration in days")
            @RequestParam(required = false) Integer durationDays,
            @Parameter(description = "Case-insensitive category filter")
            @RequestParam(required = false) String category,
            @Parameter(description = "Case-insensitive region filter")
            @RequestParam(required = false) String region,
            @Parameter(description = "Zero-based page index")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size (1-100)")
            @RequestParam(defaultValue = "20") int size,
            @Parameter(description = "Sort expression 'field' or 'field,asc|desc' (allowed: name, region, category, durationDays, basePriceUsd, createdAt, updatedAt)")
            @RequestParam(required = false) String sort
    ) {
        Integer effectiveDuration = resolveDuration(duration, durationDays);
        Page<TourPackage> packages = tourPackageService.listPackages(q, effectiveDuration, category, region, page, size, sort);
        return ResponseEntity.ok(ApiResponse.ok(PagedResponse.from(packages, TourPackageResponse::fromDomain)));
    }

    @GetMapping("/{idOrSlug}")
    @Operation(
            summary = "Get tour package details",
            description = "Retrieves a single tour package by its UUID or slug."
    )
    public ResponseEntity<ApiResponse<TourPackageResponse>> getPackage(@PathVariable String idOrSlug) {
        TourPackage tourPackage = tourPackageService.getPackage(idOrSlug);
        return ResponseEntity.ok(ApiResponse.ok(TourPackageResponse.fromDomain(tourPackage)));
    }

    @GetMapping("/{idOrSlug}/estimate")
    @Operation(
            summary = "Estimate tour package pricing",
            description = "Calculates deterministic base price, per-traveler subtotal, and estimated total in USD or ETB."
    )
    public ResponseEntity<ApiResponse<PackageEstimateResponse>> estimatePackage(
            @PathVariable String idOrSlug,
            @Parameter(description = "Number of travelers (>= 1)")
            @RequestParam(defaultValue = "1") int travelers,
            @Parameter(description = "Display currency (USD or ETB, defaults to USD)")
            @RequestParam(required = false) String currency
    ) {
        var estimate = tourPackageService.estimatePackage(idOrSlug, travelers, currency);
        return ResponseEntity.ok(ApiResponse.ok(PackageEstimateResponse.fromView(estimate)));
    }

    private Integer resolveDuration(Integer duration, Integer durationDays) {
        if (duration != null && durationDays != null && !duration.equals(durationDays)) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    "Parameters 'duration' and 'durationDays' must match when both are provided"
            );
        }
        return durationDays != null ? durationDays : duration;
    }
}
