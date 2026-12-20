package com.ethiotour.backend.controller;

import com.ethiotour.backend.dto.request.AdminEventFestivalRequest;
import com.ethiotour.backend.dto.response.AdminEventFestivalResponse;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.service.AdminEventFestivalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

/**
 * Administrator endpoints for creating, updating, and deleting events and festivals.
 */
@RestController
@RequestMapping("/api/v1/admin/events")
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin Events", description = "Administrator CRUD endpoints for events and festivals")
@SecurityRequirement(name = "bearerAuth")
public class AdminEventFestivalController {

    private final AdminEventFestivalService adminEventFestivalService;

    public AdminEventFestivalController(AdminEventFestivalService adminEventFestivalService) {
        this.adminEventFestivalService = adminEventFestivalService;
    }

    @PostMapping
    @Operation(summary = "Create event or festival", description = "Creates a new event or festival catalog item. Requires ADMIN role.")
    public ResponseEntity<ApiResponse<AdminEventFestivalResponse>> create(
            @Valid @RequestBody AdminEventFestivalRequest request
    ) {
        var created = adminEventFestivalService.create(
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
                .body(ApiResponse.ok("Event created", AdminEventFestivalResponse.fromDomain(created)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update event or festival", description = "Updates an existing event or festival by ID. Requires ADMIN role.")
    public ResponseEntity<ApiResponse<AdminEventFestivalResponse>> update(
            @PathVariable UUID id,
            @Valid @RequestBody AdminEventFestivalRequest request
    ) {
        var updated = adminEventFestivalService.update(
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
        return ResponseEntity.ok(ApiResponse.ok("Event updated", AdminEventFestivalResponse.fromDomain(updated)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete event or festival", description = "Deletes an event or festival by ID. Requires ADMIN role.")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        adminEventFestivalService.delete(id);
        return ResponseEntity.ok(ApiResponse.ok("Event deleted", null));
    }
}
