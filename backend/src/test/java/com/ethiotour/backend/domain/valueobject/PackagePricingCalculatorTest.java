package com.ethiotour.backend.domain.valueobject;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.enums.PreferredCurrency;
import com.ethiotour.backend.domain.exception.DomainException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PackagePricingCalculatorTest {

    @Test
    void calculateComputesDeterministicUsdBreakdownWithHalfUpScaleTwo() {
        PackagePriceEstimate estimate = PackagePricingCalculator.calculate(
                new BigDecimal("1450.005"),
                3,
                PreferredCurrency.USD
        );

        assertThat(estimate.currency()).isEqualTo(PreferredCurrency.USD);
        assertThat(estimate.travelers()).isEqualTo(3);
        assertThat(estimate.exchangeRate()).isEqualByComparingTo("1.00");
        assertThat(estimate.basePriceUsd()).isEqualByComparingTo("1450.01");
        assertThat(estimate.basePrice()).isEqualByComparingTo("1450.01");
        assertThat(estimate.perTravelerSubtotal()).isEqualByComparingTo("4350.03");
        assertThat(estimate.estimatedTotal()).isEqualByComparingTo("4350.03");
        assertThat(estimate.estimatedTotal().scale()).isEqualTo(2);
    }

    @Test
    void calculateConvertsToEtbDeterministically() {
        PackagePriceEstimate estimate = PackagePricingCalculator.calculate(
                new BigDecimal("890.00"),
                2,
                PreferredCurrency.ETB
        );

        assertThat(estimate.currency()).isEqualTo(PreferredCurrency.ETB);
        assertThat(estimate.exchangeRate()).isEqualByComparingTo("125.00");
        assertThat(estimate.basePriceUsd()).isEqualByComparingTo("890.00");
        assertThat(estimate.basePrice()).isEqualByComparingTo("111250.00");
        assertThat(estimate.perTravelerSubtotal()).isEqualByComparingTo("222500.00");
        assertThat(estimate.estimatedTotal()).isEqualByComparingTo("222500.00");
    }

    @Test
    void calculateRejectsNonPositiveTravelersAndNegativePrice() {
        assertThatThrownBy(() -> PackagePricingCalculator.calculate(new BigDecimal("100.00"), 0, PreferredCurrency.USD))
                .isInstanceOf(DomainException.class)
                .extracting(ex -> ((DomainException) ex).getErrorCode())
                .isEqualTo(DomainErrorCode.VALIDATION_ERROR);

        assertThatThrownBy(() -> PackagePricingCalculator.calculate(new BigDecimal("-1.00"), 1, PreferredCurrency.USD))
                .isInstanceOf(DomainException.class)
                .extracting(ex -> ((DomainException) ex).getErrorCode())
                .isEqualTo(DomainErrorCode.VALIDATION_ERROR);
    }

    @Test
    void parseCurrencyOrDefaultHandlesBlankCaseInsensitiveAndInvalidValues() {
        assertThat(PackagePricingCalculator.parseCurrencyOrDefault(null)).isEqualTo(PreferredCurrency.USD);
        assertThat(PackagePricingCalculator.parseCurrencyOrDefault("  ")).isEqualTo(PreferredCurrency.USD);
        assertThat(PackagePricingCalculator.parseCurrencyOrDefault("etb")).isEqualTo(PreferredCurrency.ETB);

        assertThatThrownBy(() -> PackagePricingCalculator.parseCurrencyOrDefault("EUR"))
                .isInstanceOf(DomainException.class)
                .extracting(ex -> ((DomainException) ex).getErrorCode())
                .isEqualTo(DomainErrorCode.VALIDATION_ERROR);
    }
}
