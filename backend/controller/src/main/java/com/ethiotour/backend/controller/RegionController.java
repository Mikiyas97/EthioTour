package com.ethiotour.backend.controller;

import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.RegionResponse;
import com.ethiotour.backend.service.RegionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Public endpoints for listing Ethiopian tourism regions.
 */
@RestController
@RequestMapping("/api/v1/regions")
@Tag(name = "Regions", description = "Public Ethiopian regions directory endpoints")
public class RegionController {

    private final RegionService regionService;

    public RegionController(RegionService regionService) {
        this.regionService = regionService;
    }

    @GetMapping
    @Operation(summary = "List all regions")
    public ResponseEntity<ApiResponse<List<RegionResponse>>> listRegions() {
        List<RegionResponse> regions = regionService.listRegions().stream()
                .map(RegionResponse::fromDomain)
                .toList();
        return ResponseEntity.ok(ApiResponse.ok(regions));
    }

    @GetMapping("/{idOrSlug}")
    @Operation(summary = "Get region by ID or slug")
    public ResponseEntity<ApiResponse<RegionResponse>> getRegion(@PathVariable String idOrSlug) {
        return ResponseEntity.ok(ApiResponse.ok(RegionResponse.fromDomain(regionService.getRegion(idOrSlug))));
    }
}
