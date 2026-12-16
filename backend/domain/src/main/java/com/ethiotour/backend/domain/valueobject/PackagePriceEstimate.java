package com.ethiotour.backend.domain.valueobject;

import com.ethiotour.backend.domain.enums.PreferredCurrency;

import java.math.BigDecimal;

/**
 * Immutable value object holding a deterministic package price breakdown.
 */
public record PackagePriceEstimate(
        PreferredCurrency currency,
        int travelers,
        BigDecimal exchangeRate,
        BigDecimal basePriceUsd,
        BigDecimal basePrice,
        BigDecimal perTravelerSubtotal,
        BigDecimal estimatedTotal
) {
}
