package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.service.AdminDashboardService.DashboardOverview;

import java.math.BigDecimal;
import java.util.List;

public record AdminDashboardOverviewResponse(
        long totalDestinations,
        long activeTours,
        long hotelsListed,
        long registeredUsers,
        long pendingBookings,
        long confirmedBookings,
        BigDecimal confirmedVolumeEtb,
        List<BookingResponse> recentBookings
) {
    public static AdminDashboardOverviewResponse fromOverview(DashboardOverview overview) {
        return new AdminDashboardOverviewResponse(
                overview.totalDestinations(),
                overview.activeTours(),
                overview.hotelsListed(),
                overview.registeredUsers(),
                overview.pendingBookings(),
                overview.confirmedBookings(),
                overview.confirmedVolumeEtb(),
                overview.recentBookings().stream().map(BookingResponse::fromDomain).toList()
        );
    }
}
