package com.ethiotour.backend.domain.model;

import com.ethiotour.backend.domain.enums.BudgetCategory;
import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.enums.PreferredCurrency;
import com.ethiotour.backend.domain.exception.DomainException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TripBudgetDomainTest {

    @Test
    void normalizesAmountsAndRejectsNegativeValues() {
        UUID itineraryId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();

        TripBudget budget = TripBudget.create(
                itineraryId,
                userId,
                PreferredCurrency.USD,
                new BigDecimal("1500.5"),
                "  Includes domestic flights  "
        );

        assertThat(budget.getTotalBudget()).isEqualByComparingTo("1500.50");
        assertThat(budget.getNotes()).isEqualTo("Includes domestic flights");
        assertThat(budget.isOwnedBy(userId)).isTrue();
        assertThat(budget.isOwnedBy(UUID.randomUUID())).isFalse();

        assertThatThrownBy(() -> TripBudget.create(
                itineraryId, userId, PreferredCurrency.USD, new BigDecimal("-10.00"), null))
                .isInstanceOf(DomainException.class)
                .extracting(e -> ((DomainException) e).getErrorCode())
                .isEqualTo(DomainErrorCode.VALIDATION_ERROR);
    }

    @Test
    void enforcesCurrencyMatchOnBudgetItems() {
        TripBudget budget = TripBudget.create(
                UUID.randomUUID(),
                UUID.randomUUID(),
                PreferredCurrency.USD,
                new BigDecimal("1000.00"),
                null
        );

        TripBudgetItem defaulted = TripBudgetItem.create(
                budget,
                BudgetCategory.ACCOMMODATION,
                "Eco-lodge stay",
                new BigDecimal("240.0"),
                null,
                LocalDate.of(2027, 1, 19)
        );
        assertThat(defaulted.getCurrency()).isEqualTo(PreferredCurrency.USD);
        assertThat(defaulted.getAmount()).isEqualByComparingTo("240.00");

        assertThatThrownBy(() -> TripBudgetItem.create(
                budget,
                BudgetCategory.FOOD,
                "Dinner in Gondar",
                new BigDecimal("800.00"),
                PreferredCurrency.ETB,
                null
        ))
                .isInstanceOf(DomainException.class)
                .extracting(e -> ((DomainException) e).getErrorCode())
                .isEqualTo(DomainErrorCode.BUSINESS_RULE_VIOLATION);
    }
}
