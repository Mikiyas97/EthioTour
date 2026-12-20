package com.ethiotour.backend.controller;

import com.ethiotour.backend.dto.request.TripBudgetItemRequest;
import com.ethiotour.backend.dto.request.UpsertTripBudgetRequest;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.TripBudgetResponse;
import com.ethiotour.backend.security.AuthenticatedUser;
import com.ethiotour.backend.service.TripBudgetService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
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
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

/**
 * Authenticated endpoints for managing trip budgets and cost line items for owned itineraries.
 */
@RestController
@RequestMapping("/api/v1/itineraries/{itineraryId}/budget")
@Tag(name = "Trip Budgets", description = "Authenticated itinerary budget and expense item endpoints")
@SecurityRequirement(name = "bearerAuth")
public class TripBudgetController {

    private final TripBudgetService tripBudgetService;

    public TripBudgetController(TripBudgetService tripBudgetService) {
        this.tripBudgetService = tripBudgetService;
    }

    @PutMapping
    @Operation(summary = "Create or update trip budget", description = "Creates or updates the trip budget for an owned itinerary and returns its computed summary.")
    public ResponseEntity<ApiResponse<TripBudgetResponse>> upsertBudget(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @PathVariable UUID itineraryId,
            @Valid @RequestBody UpsertTripBudgetRequest request
    ) {
        var view = tripBudgetService.upsertBudget(
                principal.getId(),
                itineraryId,
                request.currency(),
                request.totalBudget(),
                request.notes()
        );
        return ResponseEntity.ok(ApiResponse.ok("Trip budget saved", TripBudgetResponse.fromView(view)));
    }

    @GetMapping
    @Operation(summary = "Get trip budget summary", description = "Returns the trip budget, line items, allocated/remaining totals, and per-category breakdown.")
    public ResponseEntity<ApiResponse<TripBudgetResponse>> getBudget(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @PathVariable UUID itineraryId
    ) {
        var view = tripBudgetService.getBudget(principal.getId(), itineraryId);
        return ResponseEntity.ok(ApiResponse.ok(TripBudgetResponse.fromView(view)));
    }

    @DeleteMapping
    @Operation(summary = "Delete trip budget", description = "Deletes the trip budget and all associated line items for an owned itinerary.")
    public ResponseEntity<ApiResponse<Void>> deleteBudget(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @PathVariable UUID itineraryId
    ) {
        tripBudgetService.deleteBudget(principal.getId(), itineraryId);
        return ResponseEntity.ok(ApiResponse.ok("Trip budget deleted", null));
    }

    @PostMapping("/items")
    @Operation(summary = "Add budget item", description = "Adds a planned or incurred expense item to the owned itinerary's trip budget.")
    public ResponseEntity<ApiResponse<TripBudgetResponse>> addItem(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @PathVariable UUID itineraryId,
            @Valid @RequestBody TripBudgetItemRequest request
    ) {
        var view = tripBudgetService.addItem(
                principal.getId(),
                itineraryId,
                request.category(),
                request.description(),
                request.amount(),
                request.currency(),
                request.incurredDate()
        );
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Budget item added", TripBudgetResponse.fromView(view)));
    }

    @PutMapping("/items/{itemId}")
    @Operation(summary = "Update budget item", description = "Updates an existing expense item within the owned itinerary's trip budget.")
    public ResponseEntity<ApiResponse<TripBudgetResponse>> updateItem(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @PathVariable UUID itineraryId,
            @PathVariable UUID itemId,
            @Valid @RequestBody TripBudgetItemRequest request
    ) {
        var view = tripBudgetService.updateItem(
                principal.getId(),
                itineraryId,
                itemId,
                request.category(),
                request.description(),
                request.amount(),
                request.currency(),
                request.incurredDate()
        );
        return ResponseEntity.ok(ApiResponse.ok("Budget item updated", TripBudgetResponse.fromView(view)));
    }

    @DeleteMapping("/items/{itemId}")
    @Operation(summary = "Delete budget item", description = "Removes an expense item from the owned itinerary's trip budget.")
    public ResponseEntity<ApiResponse<TripBudgetResponse>> deleteItem(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @PathVariable UUID itineraryId,
            @PathVariable UUID itemId
    ) {
        var view = tripBudgetService.deleteItem(principal.getId(), itineraryId, itemId);
        return ResponseEntity.ok(ApiResponse.ok("Budget item deleted", TripBudgetResponse.fromView(view)));
    }
}
