package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.enums.BudgetCategory;
import com.ethiotour.backend.domain.enums.PreferredCurrency;
import com.ethiotour.backend.domain.model.TripBudgetItem;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

/**
 * REST response projection for a single trip budget item.
 */
public record TripBudgetItemResponse(
        UUID id,
        UUID budgetId,
        BudgetCategory category,
        String description,
        BigDecimal amount,
        PreferredCurrency currency,
        LocalDate incurredDate,
        Instant createdAt,
        Instant updatedAt
) {

    public static TripBudgetItemResponse fromDomain(TripBudgetItem item) {
        return new TripBudgetItemResponse(
                item.getId(),
                item.getBudgetId(),
                item.getCategory(),
                item.getDescription(),
                item.getAmount(),
                item.getCurrency(),
                item.getIncurredDate(),
                item.getCreatedAt(),
                item.getUpdatedAt()
        );
    }
}
