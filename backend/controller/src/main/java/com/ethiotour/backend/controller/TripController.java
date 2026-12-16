package com.ethiotour.backend.controller;

import com.ethiotour.backend.dto.request.AddTripItemRequest;
import com.ethiotour.backend.dto.request.CreateTripRequest;
import com.ethiotour.backend.dto.request.UpdateTripRequest;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.TripResponse;
import com.ethiotour.backend.security.AuthenticatedUser;
import com.ethiotour.backend.service.TripService;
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

import java.util.List;
import java.util.UUID;

/**
 * Authenticated visitor endpoints for managing trip itineraries and itinerary stops.
 */
@RestController
@RequestMapping("/api/v1/trips")
@Tag(name = "Trips", description = "Visitor trip itinerary builder endpoints")
@SecurityRequirement(name = "bearerAuth")
public class TripController {

    private final TripService tripService;

    public TripController(TripService tripService) {
        this.tripService = tripService;
    }

    @GetMapping
    @Operation(summary = "List visitor trips")
    public ResponseEntity<ApiResponse<List<TripResponse>>> listTrips(
            @AuthenticationPrincipal AuthenticatedUser principal
    ) {
        List<TripResponse> trips = tripService.listUserTrips(principal.getId()).stream()
                .map(TripResponse::fromView)
                .toList();
        return ResponseEntity.ok(ApiResponse.ok(trips));
    }

    @PostMapping
    @Operation(summary = "Create a trip")
    public ResponseEntity<ApiResponse<TripResponse>> createTrip(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @Valid @RequestBody CreateTripRequest req
    ) {
        var view = tripService.createTrip(principal.getId(), req.title(), req.startDate(), req.endDate(), req.notes());
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Trip created", TripResponse.fromView(view)));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get trip details")
    public ResponseEntity<ApiResponse<TripResponse>> getTrip(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @PathVariable UUID id
    ) {
        return ResponseEntity.ok(ApiResponse.ok(TripResponse.fromView(tripService.getUserTrip(principal.getId(), id))));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update trip details")
    public ResponseEntity<ApiResponse<TripResponse>> updateTrip(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @PathVariable UUID id,
            @Valid @RequestBody UpdateTripRequest req
    ) {
        var view = tripService.updateTrip(principal.getId(), id, req.title(), req.startDate(), req.endDate(), req.notes());
        return ResponseEntity.ok(ApiResponse.ok("Trip updated", TripResponse.fromView(view)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a trip")
    public ResponseEntity<ApiResponse<Void>> deleteTrip(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @PathVariable UUID id
    ) {
        tripService.deleteTrip(principal.getId(), id);
        return ResponseEntity.ok(ApiResponse.ok("Trip deleted", null));
    }

    @PostMapping("/{id}/items")
    @Operation(summary = "Add stop to trip")
    public ResponseEntity<ApiResponse<TripResponse>> addItem(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @PathVariable UUID id,
            @Valid @RequestBody AddTripItemRequest req
    ) {
        int day = req.dayNumber() != null ? req.dayNumber() : 1;
        var view = tripService.addItem(principal.getId(), id, req.contentType(), req.itemId(), day);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Stop added to trip", TripResponse.fromView(view)));
    }

    @DeleteMapping("/{id}/items/{itemId}")
    @Operation(summary = "Remove stop from trip")
    public ResponseEntity<ApiResponse<TripResponse>> removeItem(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @PathVariable UUID id,
            @PathVariable UUID itemId
    ) {
        var view = tripService.removeItem(principal.getId(), id, itemId);
        return ResponseEntity.ok(ApiResponse.ok("Stop removed from trip", TripResponse.fromView(view)));
    }
}
