package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.enums.BudgetCategory;
import com.ethiotour.backend.domain.enums.PreferredCurrency;
import com.ethiotour.backend.service.TripBudgetService.BudgetSummaryView;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * REST response projection for a trip budget including computed totals and line items.
 */
public record TripBudgetResponse(
        UUID id,
        UUID itineraryId,
        UUID userId,
        PreferredCurrency currency,
        BigDecimal totalBudget,
        BigDecimal allocatedAmount,
        BigDecimal remainingAmount,
        boolean overBudget,
        String notes,
        Map<BudgetCategory, BigDecimal> totalsByCategory,
        List<TripBudgetItemResponse> items,
        Instant createdAt,
        Instant updatedAt
) {

    public static TripBudgetResponse fromView(BudgetSummaryView view) {
        var budget = view.budget();
        return new TripBudgetResponse(
                budget.getId(),
                budget.getItineraryId(),
                budget.getUserId(),
                budget.getCurrency(),
                budget.getTotalBudget(),
                view.allocatedAmount(),
                view.remainingAmount(),
                view.overBudget(),
                budget.getNotes(),
                view.totalsByCategory(),
                view.items().stream().map(TripBudgetItemResponse::fromDomain).toList(),
                budget.getCreatedAt(),
                budget.getUpdatedAt()
        );
    }
}
