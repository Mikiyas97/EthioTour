package com.ethiotour.backend.domain.model;

import com.ethiotour.backend.domain.enums.BudgetCategory;
import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.enums.PreferredCurrency;
import com.ethiotour.backend.domain.exception.DomainException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Framework-agnostic expense or planned cost line item within a {@link TripBudget}.
 */
public class TripBudgetItem {

    public static final int MAX_DESCRIPTION_LENGTH = 250;

    private final UUID id;
    private final UUID budgetId;
    private BudgetCategory category;
    private String description;
    private BigDecimal amount;
    private PreferredCurrency currency;
    private LocalDate incurredDate;
    private final Instant createdAt;
    private Instant updatedAt;

    public TripBudgetItem(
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
        this.id = id != null ? id : UUID.randomUUID();
        if (budgetId == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Budget ID must not be null");
        }
        if (category == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Budget category is required");
        }
        this.budgetId = budgetId;
        this.category = category;
        this.description = normalizeRequired(description, "Description", MAX_DESCRIPTION_LENGTH);
        this.amount = normalizeAmount(amount, "Amount");
        if (currency == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Currency is required");
        }
        this.currency = currency;
        this.incurredDate = incurredDate;
        Instant now = Instant.now();
        this.createdAt = createdAt != null ? createdAt : now;
        this.updatedAt = updatedAt != null ? updatedAt : this.createdAt;
    }

    public static TripBudgetItem create(
            TripBudget budget,
            BudgetCategory category,
            String description,
            BigDecimal amount,
            PreferredCurrency requestedCurrency,
            LocalDate incurredDate
    ) {
        if (budget == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Trip budget must not be null");
        }
        PreferredCurrency effectiveCurrency = requestedCurrency != null ? requestedCurrency : budget.getCurrency();
        if (effectiveCurrency != budget.getCurrency()) {
            throw new DomainException(
                    DomainErrorCode.BUSINESS_RULE_VIOLATION,
                    "Budget item currency (" + effectiveCurrency + ") must match trip budget currency ("
                            + budget.getCurrency() + ")"
            );
        }
        Instant now = Instant.now();
        return new TripBudgetItem(
                UUID.randomUUID(),
                budget.getId(),
                category,
                description,
                amount,
                effectiveCurrency,
                incurredDate,
                now,
                now
        );
    }

    public void update(
            TripBudget budget,
            BudgetCategory category,
            String description,
            BigDecimal amount,
            PreferredCurrency requestedCurrency,
            LocalDate incurredDate
    ) {
        if (budget == null || !budgetId.equals(budget.getId())) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Item does not belong to this trip budget");
        }
        if (category == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Budget category is required");
        }
        PreferredCurrency effectiveCurrency = requestedCurrency != null ? requestedCurrency : budget.getCurrency();
        if (effectiveCurrency != budget.getCurrency()) {
            throw new DomainException(
                    DomainErrorCode.BUSINESS_RULE_VIOLATION,
                    "Budget item currency (" + effectiveCurrency + ") must match trip budget currency ("
                            + budget.getCurrency() + ")"
            );
        }
        this.category = category;
        this.description = normalizeRequired(description, "Description", MAX_DESCRIPTION_LENGTH);
        this.amount = normalizeAmount(amount, "Amount");
        this.currency = effectiveCurrency;
        this.incurredDate = incurredDate;
        this.updatedAt = Instant.now();
    }

    private static BigDecimal normalizeAmount(BigDecimal value, String fieldName) {
        if (value == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, fieldName + " is required");
        }
        if (value.compareTo(BigDecimal.ZERO) < 0) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, fieldName + " must be 0 or greater");
        }
        return value.setScale(2, RoundingMode.HALF_UP);
    }

    private static String normalizeRequired(String value, String fieldName, int maxLength) {
        if (value == null || value.isBlank()) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, fieldName + " must not be blank");
        }
        String trimmed = value.trim();
        if (trimmed.length() > maxLength) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    fieldName + " must not exceed " + maxLength + " characters"
            );
        }
        return trimmed;
    }

    public UUID getId() {
        return id;
    }

    public UUID getBudgetId() {
        return budgetId;
    }

    public BudgetCategory getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public PreferredCurrency getCurrency() {
        return currency;
    }

    public LocalDate getIncurredDate() {
        return incurredDate;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
