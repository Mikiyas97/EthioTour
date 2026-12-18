package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.model.Destination;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.DestinationDetailDto;
import com.ethiotour.backend.dto.response.DestinationSummaryDto;
import com.ethiotour.backend.dto.response.PagedResponse;
import com.ethiotour.backend.service.DestinationService;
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
 * Public read endpoints for discovering Ethiopian tourism destinations.
 */
@RestController
@RequestMapping("/api/v1/destinations")
@Tag(name = "Destinations", description = "Public Ethiopian destination catalog discovery endpoints")
public class DestinationController {

    private final DestinationService destinationService;

    public DestinationController(DestinationService destinationService) {
        this.destinationService = destinationService;
    }

    @GetMapping
    @Operation(
            summary = "List destinations",
            description = "Returns paginated destinations with optional case-insensitive search, region/category filtering, and allowlisted sorting."
    )
    public ResponseEntity<ApiResponse<PagedResponse<DestinationSummaryDto>>> listDestinations(
            @Parameter(description = "Case-insensitive search across destination name, summary, and region")
            @RequestParam(required = false) String q,
            @Parameter(description = "Filter by exact region name (case-insensitive)")
            @RequestParam(required = false) String region,
            @Parameter(description = "Filter by exact category name (case-insensitive)")
            @RequestParam(required = false) String category,
            @Parameter(description = "Zero-based page index")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size (1-50)")
            @RequestParam(defaultValue = "20") int size,
            @Parameter(description = "Sort expression 'field,asc|desc'. Allowed fields: name, region, category, code, featured, createdAt")
            @RequestParam(defaultValue = "name,asc") String sort
    ) {
        Page<Destination> results = destinationService.listDestinations(q, region, category, page, size, sort);
        return ResponseEntity.ok(ApiResponse.ok(PagedResponse.from(results, DestinationSummaryDto::fromDomain)));
    }

    @GetMapping("/{idOrSlug}")
    @Operation(
            summary = "Get destination details",
            description = "Resolves a single destination by UUID identifier or URL slug and returns its full detail payload."
    )
    public ResponseEntity<ApiResponse<DestinationDetailDto>> getDestination(
            @Parameter(description = "Destination UUID id or slug")
            @PathVariable String idOrSlug
    ) {
        Destination destination = destinationService.getByIdOrSlug(idOrSlug);
        return ResponseEntity.ok(ApiResponse.ok(DestinationDetailDto.fromDomain(destination)));
    }
}
