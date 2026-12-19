package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.model.Itinerary;
import com.ethiotour.backend.dto.request.CreateItineraryRequest;
import com.ethiotour.backend.dto.request.UpdateItineraryRequest;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.ItineraryResponse;
import com.ethiotour.backend.dto.response.PagedResponse;
import com.ethiotour.backend.security.AuthenticatedUser;
import com.ethiotour.backend.service.ItineraryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

/**
 * Authenticated endpoints for managing the caller's personal travel itineraries.
 */
@RestController
@RequestMapping("/api/v1/itineraries")
@Tag(name = "Itineraries", description = "Authenticated visitor travel itinerary CRUD endpoints")
@SecurityRequirement(name = "bearerAuth")
public class ItineraryController {

    private final ItineraryService itineraryService;

    public ItineraryController(ItineraryService itineraryService) {
        this.itineraryService = itineraryService;
    }

    @PostMapping
    @Operation(summary = "Create itinerary", description = "Creates a new travel itinerary owned by the authenticated user.")
    public ResponseEntity<ApiResponse<ItineraryResponse>> createItinerary(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @Valid @RequestBody CreateItineraryRequest request
    ) {
        Itinerary created = itineraryService.createItinerary(
                principal.getId(),
                request.title(),
                request.description(),
                request.startDate(),
                request.endDate(),
                request.preferredCurrency()
        );
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Itinerary created", ItineraryResponse.fromDomain(created)));
    }

    @GetMapping
    @Operation(summary = "List own itineraries", description = "Returns paginated itineraries belonging strictly to the authenticated user.")
    public ResponseEntity<ApiResponse<PagedResponse<ItineraryResponse>>> listItineraries(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @Parameter(description = "Zero-based page index")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size (1-50)")
            @RequestParam(defaultValue = "20") int size
    ) {
        Page<Itinerary> results = itineraryService.listItineraries(principal.getId(), page, size);
        return ResponseEntity.ok(ApiResponse.ok(PagedResponse.from(results, ItineraryResponse::fromDomain)));
    }

    @GetMapping("/{itineraryId}")
    @Operation(summary = "Get itinerary by ID", description = "Returns an itinerary owned by the authenticated user.")
    public ResponseEntity<ApiResponse<ItineraryResponse>> getItinerary(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @PathVariable UUID itineraryId
    ) {
        Itinerary itinerary = itineraryService.getOwnedItinerary(principal.getId(), itineraryId);
        return ResponseEntity.ok(ApiResponse.ok(ItineraryResponse.fromDomain(itinerary)));
    }

    @PutMapping("/{itineraryId}")
    @Operation(summary = "Update itinerary", description = "Updates an itinerary owned by the authenticated user.")
    public ResponseEntity<ApiResponse<ItineraryResponse>> updateItinerary(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @PathVariable UUID itineraryId,
            @Valid @RequestBody UpdateItineraryRequest request
    ) {
        Itinerary updated = itineraryService.updateItinerary(
                principal.getId(),
                itineraryId,
                request.title(),
                request.description(),
                request.startDate(),
                request.endDate(),
                request.preferredCurrency(),
                request.status()
        );
        return ResponseEntity.ok(ApiResponse.ok("Itinerary updated", ItineraryResponse.fromDomain(updated)));
    }

    @DeleteMapping("/{itineraryId}")
    @Operation(summary = "Delete itinerary", description = "Deletes an itinerary owned by the authenticated user along with its days and budget.")
    public ResponseEntity<ApiResponse<Void>> deleteItinerary(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @PathVariable UUID itineraryId
    ) {
        itineraryService.deleteItinerary(principal.getId(), itineraryId);
        return ResponseEntity.ok(ApiResponse.ok("Itinerary deleted", null));
    }
}
