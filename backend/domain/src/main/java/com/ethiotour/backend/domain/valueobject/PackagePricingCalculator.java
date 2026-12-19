package com.ethiotour.backend.domain.valueobject;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.enums.PreferredCurrency;
import com.ethiotour.backend.domain.exception.DomainException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;

/**
 * Deterministic {@link BigDecimal} pricing calculator shared across package estimates and demo bookings.
 */
public final class PackagePricingCalculator {

    public static final int PRICE_SCALE = 2;
    public static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP;
    public static final BigDecimal DEFAULT_USD_TO_ETB_RATE = new BigDecimal("125.00");

    private PackagePricingCalculator() {
    }

    public static PreferredCurrency parseCurrencyOrDefault(String rawCurrency) {
        if (rawCurrency == null || rawCurrency.isBlank()) {
            return PreferredCurrency.USD;
        }
        String normalized = rawCurrency.trim().toUpperCase(Locale.ROOT);
        try {
            return PreferredCurrency.valueOf(normalized);
        } catch (IllegalArgumentException ex) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    "Unsupported currency '" + rawCurrency.trim() + "'. Supported currencies: USD, ETB"
            );
        }
    }

    public static PackagePriceEstimate calculate(
            BigDecimal basePriceUsd,
            int travelers,
            PreferredCurrency currency
    ) {
        return calculate(basePriceUsd, travelers, currency, DEFAULT_USD_TO_ETB_RATE);
    }

    public static PackagePriceEstimate calculate(
            BigDecimal basePriceUsd,
            int travelers,
            PreferredCurrency currency,
            BigDecimal usdToEtbRate
    ) {
        if (basePriceUsd == null || basePriceUsd.compareTo(BigDecimal.ZERO) < 0) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Base price must be zero or positive");
        }
        if (travelers < 1) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Travelers must be at least 1");
        }
        if (usdToEtbRate == null || usdToEtbRate.compareTo(BigDecimal.ZERO) <= 0) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "USD to ETB exchange rate must be positive");
        }

        PreferredCurrency effectiveCurrency = currency != null ? currency : PreferredCurrency.USD;
        BigDecimal exchangeRate = effectiveCurrency == PreferredCurrency.ETB
                ? usdToEtbRate.setScale(PRICE_SCALE, ROUNDING_MODE)
                : BigDecimal.ONE.setScale(PRICE_SCALE, ROUNDING_MODE);

        BigDecimal normalizedBaseUsd = basePriceUsd.setScale(PRICE_SCALE, ROUNDING_MODE);
        BigDecimal basePrice = normalizedBaseUsd.multiply(exchangeRate).setScale(PRICE_SCALE, ROUNDING_MODE);
        BigDecimal perTravelerSubtotal = basePrice.multiply(BigDecimal.valueOf(travelers))
                .setScale(PRICE_SCALE, ROUNDING_MODE);
        BigDecimal estimatedTotal = perTravelerSubtotal.setScale(PRICE_SCALE, ROUNDING_MODE);

        return new PackagePriceEstimate(
                effectiveCurrency,
                travelers,
                exchangeRate,
                normalizedBaseUsd,
                basePrice,
                perTravelerSubtotal,
                estimatedTotal
        );
    }
}
