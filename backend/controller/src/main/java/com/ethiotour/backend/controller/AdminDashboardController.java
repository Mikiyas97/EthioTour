package com.ethiotour.backend.controller;

import com.ethiotour.backend.dto.response.AdminDashboardOverviewResponse;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.service.AdminDashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Administrator overview KPI endpoint.
 */
@RestController
@RequestMapping("/api/v1/admin")
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin Dashboard", description = "Administrator KPI overview metrics")
@SecurityRequirement(name = "bearerAuth")
public class AdminDashboardController {

    private final AdminDashboardService adminDashboardService;

    public AdminDashboardController(AdminDashboardService adminDashboardService) {
        this.adminDashboardService = adminDashboardService;
    }

    @GetMapping("/overview")
    @Operation(summary = "Get admin dashboard KPIs and recent bookings")
    public ResponseEntity<ApiResponse<AdminDashboardOverviewResponse>> getOverview() {
        var overview = adminDashboardService.getOverview();
        return ResponseEntity.ok(ApiResponse.ok(AdminDashboardOverviewResponse.fromOverview(overview)));
    }
}
