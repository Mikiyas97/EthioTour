package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.model.Experience;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.ExperienceResponse;
import com.ethiotour.backend.dto.response.PagedResponse;
import com.ethiotour.backend.service.ExperienceService;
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

import java.util.UUID;

/**
 * Public endpoints for browsing and retrieving tourism experiences.
 */
@RestController
@RequestMapping("/api/v1/experiences")
@Tag(name = "Experiences", description = "Public tourism experience discovery and detail endpoints")
public class ExperienceController {

    private final ExperienceService experienceService;

    public ExperienceController(ExperienceService experienceService) {
        this.experienceService = experienceService;
    }

    @GetMapping
    @Operation(
            summary = "List tourism experiences",
            description = "Returns a paginated, allowlist-sorted list of experiences filterable by query text, category, region, and destinationId."
    )
    public ResponseEntity<ApiResponse<PagedResponse<ExperienceResponse>>> listExperiences(
            @Parameter(description = "Keyword search across name, summary, description, region, and category")
            @RequestParam(required = false) String q,
            @Parameter(description = "Case-insensitive category filter")
            @RequestParam(required = false) String category,
            @Parameter(description = "Case-insensitive region filter")
            @RequestParam(required = false) String region,
            @Parameter(description = "Filter by destination UUID")
            @RequestParam(required = false) UUID destinationId,
            @Parameter(description = "Zero-based page index")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size (1-100)")
            @RequestParam(defaultValue = "20") int size,
            @Parameter(description = "Sort expression 'field' or 'field,asc|desc' (allowed: name, region, category, durationHours, priceUsd, createdAt, updatedAt)")
            @RequestParam(required = false) String sort
    ) {
        Page<Experience> experiences = experienceService.listExperiences(q, category, region, destinationId, page, size, sort);
        return ResponseEntity.ok(ApiResponse.ok(PagedResponse.from(experiences, ExperienceResponse::fromDomain)));
    }

    @GetMapping("/{idOrSlug}")
    @Operation(
            summary = "Get experience details",
            description = "Retrieves a single tourism experience by its UUID or slug."
    )
    public ResponseEntity<ApiResponse<ExperienceResponse>> getExperience(@PathVariable String idOrSlug) {
        Experience experience = experienceService.getExperience(idOrSlug);
        return ResponseEntity.ok(ApiResponse.ok(ExperienceResponse.fromDomain(experience)));
    }
}
