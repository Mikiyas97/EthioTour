package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.model.ItineraryDay;
import com.ethiotour.backend.dto.request.CreateItineraryDayRequest;
import com.ethiotour.backend.dto.request.UpdateItineraryDayRequest;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.ItineraryDayResponse;
import com.ethiotour.backend.security.AuthenticatedUser;
import com.ethiotour.backend.service.ItineraryDayService;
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
 * Authenticated endpoints for managing scheduled days within a visitor's itinerary.
 */
@RestController
@RequestMapping("/api/v1/itineraries/{itineraryId}/days")
@Tag(name = "Itinerary Days", description = "Authenticated itinerary day scheduling endpoints")
@SecurityRequirement(name = "bearerAuth")
public class ItineraryDayController {

    private final ItineraryDayService itineraryDayService;

    public ItineraryDayController(ItineraryDayService itineraryDayService) {
        this.itineraryDayService = itineraryDayService;
    }

    @PostMapping
    @Operation(summary = "Add itinerary day", description = "Adds a validated day within the owned itinerary's date range.")
    public ResponseEntity<ApiResponse<ItineraryDayResponse>> addDay(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @PathVariable UUID itineraryId,
            @Valid @RequestBody CreateItineraryDayRequest request
    ) {
        ItineraryDay created = itineraryDayService.addDay(
                principal.getId(),
                itineraryId,
                request.dayNumber(),
                request.dayDate(),
                request.title(),
                request.location(),
                request.notes(),
                request.destinationId()
        );
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Itinerary day added", ItineraryDayResponse.fromDomain(created)));
    }

    @GetMapping
    @Operation(summary = "List itinerary days", description = "Returns all days of an owned itinerary ordered by day number.")
    public ResponseEntity<ApiResponse<List<ItineraryDayResponse>>> listDays(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @PathVariable UUID itineraryId
    ) {
        List<ItineraryDayResponse> days = itineraryDayService.listDays(principal.getId(), itineraryId).stream()
                .map(ItineraryDayResponse::fromDomain)
                .toList();
        return ResponseEntity.ok(ApiResponse.ok(days));
    }

    @GetMapping("/{dayId}")
    @Operation(summary = "Get itinerary day", description = "Returns a single day belonging to an owned itinerary.")
    public ResponseEntity<ApiResponse<ItineraryDayResponse>> getDay(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @PathVariable UUID itineraryId,
            @PathVariable UUID dayId
    ) {
        ItineraryDay day = itineraryDayService.getDay(principal.getId(), itineraryId, dayId);
        return ResponseEntity.ok(ApiResponse.ok(ItineraryDayResponse.fromDomain(day)));
    }

    @PutMapping("/{dayId}")
    @Operation(summary = "Update itinerary day", description = "Updates a scheduled day belonging to an owned itinerary.")
    public ResponseEntity<ApiResponse<ItineraryDayResponse>> updateDay(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @PathVariable UUID itineraryId,
            @PathVariable UUID dayId,
            @Valid @RequestBody UpdateItineraryDayRequest request
    ) {
        ItineraryDay updated = itineraryDayService.updateDay(
                principal.getId(),
                itineraryId,
                dayId,
                request.dayNumber(),
                request.dayDate(),
                request.title(),
                request.location(),
                request.notes(),
                request.destinationId()
        );
        return ResponseEntity.ok(ApiResponse.ok("Itinerary day updated", ItineraryDayResponse.fromDomain(updated)));
    }

    @DeleteMapping("/{dayId}")
    @Operation(summary = "Delete itinerary day", description = "Removes a scheduled day from an owned itinerary.")
    public ResponseEntity<ApiResponse<Void>> deleteDay(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @PathVariable UUID itineraryId,
            @PathVariable UUID dayId
    ) {
        itineraryDayService.deleteDay(principal.getId(), itineraryId, dayId);
        return ResponseEntity.ok(ApiResponse.ok("Itinerary day deleted", null));
    }
}
