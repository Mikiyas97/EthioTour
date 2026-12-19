package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.model.Experience;
import com.ethiotour.backend.dto.request.PublishStatusRequest;
import com.ethiotour.backend.dto.request.SaveExperienceRequest;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.ExperienceResponse;
import com.ethiotour.backend.dto.response.PagedResponse;
import com.ethiotour.backend.service.AdminExperienceService;
import io.swagger.v3.oas.annotations.Operation;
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
 * Administrator CRUD endpoints for cultural and adventure experiences.
 */
@RestController
@RequestMapping("/api/v1/admin/experiences")
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin Experiences", description = "Administrator CRUD endpoints for experiences")
@SecurityRequirement(name = "bearerAuth")
public class AdminExperienceController {

    private final AdminExperienceService adminExperienceService;

    public AdminExperienceController(AdminExperienceService adminExperienceService) {
        this.adminExperienceService = adminExperienceService;
    }

    @PostMapping
    @Operation(summary = "Create experience")
    public ResponseEntity<ApiResponse<ExperienceResponse>> create(@Valid @RequestBody SaveExperienceRequest req) {
        Experience created = adminExperienceService.create(
                req.slug(), req.name(), req.region(), req.category(), req.destinationId(),
                req.durationHours(), req.priceUsd(), req.summary(), req.description(),
                req.imageUrl(), req.locationLabel(), req.durationLabel(), req.bestTime(), req.practicalInfo(),
                Boolean.TRUE.equals(req.featured()), req.published() == null || req.published()
        );
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Experience created", ExperienceResponse.fromDomain(created)));
    }

    @GetMapping
    @Operation(summary = "List all experiences (admin)")
    public ResponseEntity<ApiResponse<PagedResponse<ExperienceResponse>>> list(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String region,
            @RequestParam(required = false) UUID destinationId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) String sort
    ) {
        Page<Experience> results = adminExperienceService.listExperiences(q, category, region, destinationId, page, size, sort);
        return ResponseEntity.ok(ApiResponse.ok(PagedResponse.from(results, ExperienceResponse::fromDomain)));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get experience by ID (admin)")
    public ResponseEntity<ApiResponse<ExperienceResponse>> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(ApiResponse.ok(ExperienceResponse.fromDomain(adminExperienceService.getById(id))));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update experience")
    public ResponseEntity<ApiResponse<ExperienceResponse>> update(
            @PathVariable UUID id,
            @Valid @RequestBody SaveExperienceRequest req
    ) {
        Experience updated = adminExperienceService.update(
                id, req.slug(), req.name(), req.region(), req.category(), req.destinationId(),
                req.durationHours(), req.priceUsd(), req.summary(), req.description(),
                req.imageUrl(), req.locationLabel(), req.durationLabel(), req.bestTime(), req.practicalInfo(),
                Boolean.TRUE.equals(req.featured()), req.published() == null || req.published()
        );
        return ResponseEntity.ok(ApiResponse.ok("Experience updated", ExperienceResponse.fromDomain(updated)));
    }

    @PatchMapping("/{id}/publish")
    @Operation(summary = "Toggle experience visibility")
    public ResponseEntity<ApiResponse<ExperienceResponse>> publish(
            @PathVariable UUID id,
            @RequestBody PublishStatusRequest req
    ) {
        Experience updated = adminExperienceService.updatePublishStatus(id, req.published());
        return ResponseEntity.ok(ApiResponse.ok("Experience visibility updated", ExperienceResponse.fromDomain(updated)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete experience")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        adminExperienceService.delete(id);
        return ResponseEntity.ok(ApiResponse.ok("Experience deleted", null));
    }
}
