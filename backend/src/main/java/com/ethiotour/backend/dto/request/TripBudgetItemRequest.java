package com.ethiotour.backend.dto.request;

import com.ethiotour.backend.domain.enums.BudgetCategory;
import com.ethiotour.backend.domain.enums.PreferredCurrency;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Request payload for adding or updating an expense/cost line item inside a trip budget.
 */
public record TripBudgetItemRequest(
        @NotNull(message = "Category is required")
        BudgetCategory category,

        @NotBlank(message = "Description is required")
        @Size(max = 250, message = "Description must not exceed 250 characters")
        String description,

        @NotNull(message = "Amount is required")
        @DecimalMin(value = "0.00", message = "Amount must be 0 or greater")
        @Digits(integer = 10, fraction = 2, message = "Amount must have at most 2 decimal places")
        BigDecimal amount,

        PreferredCurrency currency,

        LocalDate incurredDate
) {
}
