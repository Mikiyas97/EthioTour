package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.model.EventFestival;
import com.ethiotour.backend.dto.request.CreateEventRequest;
import com.ethiotour.backend.dto.request.UpdateEventRequest;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.EventFestivalDetailDto;
import com.ethiotour.backend.dto.response.EventFestivalSummaryDto;
import com.ethiotour.backend.dto.response.PagedResponse;
import com.ethiotour.backend.service.AdminEventService;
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
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

/**
 * Administrator CRUD endpoints for managing Ethiopian events and cultural festivals.
 */
@RestController
@RequestMapping("/api/v1/admin/events")
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin Events", description = "Administrator CRUD endpoints for events and festivals")
@SecurityRequirement(name = "bearerAuth")
public class AdminEventController {

    private final AdminEventService adminEventService;

    public AdminEventController(AdminEventService adminEventService) {
        this.adminEventService = adminEventService;
    }

    @PostMapping
    @Operation(summary = "Create event", description = "Creates a new event or festival record. Requires ROLE_ADMIN.")
    public ResponseEntity<ApiResponse<EventFestivalDetailDto>> createEvent(
            @Valid @RequestBody CreateEventRequest request
    ) {
        EventFestival created = adminEventService.createEvent(
                request.slug(),
                request.name(),
                request.region(),
                request.category(),
                request.eventMonth(),
                request.eventDate(),
                request.location(),
                request.summary(),
                request.description(),
                request.imageUrl()
        );
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Event created", EventFestivalDetailDto.fromDomain(created)));
    }

    @GetMapping
    @Operation(summary = "List all events (admin)", description = "Returns paginated events and festivals with optional filtering and allowlisted sorting. Requires ROLE_ADMIN.")
    public ResponseEntity<ApiResponse<PagedResponse<EventFestivalSummaryDto>>> listEvents(
            @Parameter(description = "Case-insensitive search across name, summary, region, and location")
            @RequestParam(required = false) String q,
            @Parameter(description = "Filter by exact region name (case-insensitive)")
            @RequestParam(required = false) String region,
            @Parameter(description = "Filter by exact event month name (case-insensitive)")
            @RequestParam(required = false) String eventMonth,
            @Parameter(description = "Zero-based page index")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size (1-100)")
            @RequestParam(defaultValue = "20") int size,
            @Parameter(description = "Sort expression 'field' or 'field,asc|desc' (allowed: name, region, category, eventMonth, eventDate, location, createdAt, updatedAt)")
            @RequestParam(required = false) String sort
    ) {
        Page<EventFestival> results = adminEventService.listEvents(q, region, eventMonth, page, size, sort);
        return ResponseEntity.ok(ApiResponse.ok(PagedResponse.from(results, EventFestivalSummaryDto::fromDomain)));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get event by ID (admin)", description = "Returns full event or festival details by UUID. Requires ROLE_ADMIN.")
    public ResponseEntity<ApiResponse<EventFestivalDetailDto>> getEvent(
            @Parameter(description = "Event UUID")
            @PathVariable UUID id
    ) {
        EventFestival event = adminEventService.getEventById(id);
        return ResponseEntity.ok(ApiResponse.ok(EventFestivalDetailDto.fromDomain(event)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update event", description = "Updates an existing event or festival record by UUID. Requires ROLE_ADMIN.")
    public ResponseEntity<ApiResponse<EventFestivalDetailDto>> updateEvent(
            @Parameter(description = "Event UUID")
            @PathVariable UUID id,
            @Valid @RequestBody UpdateEventRequest request
    ) {
        EventFestival updated = adminEventService.updateEvent(
                id,
                request.slug(),
                request.name(),
                request.region(),
                request.category(),
                request.eventMonth(),
                request.eventDate(),
                request.location(),
                request.summary(),
                request.description(),
                request.imageUrl()
        );
        return ResponseEntity.ok(ApiResponse.ok("Event updated", EventFestivalDetailDto.fromDomain(updated)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete event", description = "Deletes an event or festival record by UUID. Requires ROLE_ADMIN.")
    public ResponseEntity<ApiResponse<Void>> deleteEvent(
            @Parameter(description = "Event UUID")
            @PathVariable UUID id
    ) {
        adminEventService.deleteEvent(id);
        return ResponseEntity.ok(ApiResponse.ok("Event deleted", null));
    }
}
