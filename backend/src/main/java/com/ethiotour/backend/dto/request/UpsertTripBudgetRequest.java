package com.ethiotour.backend.dto.request;

import com.ethiotour.backend.domain.enums.PreferredCurrency;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

/**
 * Request payload for creating or updating a trip budget for an owned itinerary.
 */
public record UpsertTripBudgetRequest(
        PreferredCurrency currency,

        @NotNull(message = "Total budget is required")
        @DecimalMin(value = "0.00", message = "Total budget must be 0 or greater")
        @Digits(integer = 10, fraction = 2, message = "Total budget must have at most 2 decimal places")
        BigDecimal totalBudget,

        @Size(max = 1000, message = "Notes must not exceed 1000 characters")
        String notes
) {
}
