package com.ethiotour.backend.dto.request;

import com.ethiotour.backend.domain.valueobject.CatalogSlug;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

/**
 * Validated request payload for creating or updating an accommodation as an administrator.
 */
public record AdminAccommodationRequest(
        @NotBlank(message = "Slug is required")
        @Size(max = CatalogSlug.MAX_LENGTH, message = "Slug must not exceed 150 characters")
        @Pattern(regexp = CatalogSlug.SLUG_REGEX, message = "Slug must contain only lowercase letters, numbers, and single hyphens")
        String slug,

        @NotBlank(message = "Name is required")
        @Size(max = 180, message = "Name must not exceed 180 characters")
        String name,

        @NotBlank(message = "Region is required")
        @Size(max = 100, message = "Region must not exceed 100 characters")
        String region,

        @NotBlank(message = "Category is required")
        @Size(max = 80, message = "Category must not exceed 80 characters")
        String category,

        @NotBlank(message = "Accommodation type is required")
        @Size(max = 60, message = "Accommodation type must not exceed 60 characters")
        String accommodationType,

        @NotBlank(message = "Price tier is required")
        @Size(max = 40, message = "Price tier must not exceed 40 characters")
        String priceTier,

        @NotNull(message = "Nightly rate USD is required")
        @DecimalMin(value = "0.00", message = "Nightly rate USD must not be negative")
        @Digits(integer = 10, fraction = 2, message = "Nightly rate USD must have at most 10 integer digits and 2 decimals")
        BigDecimal nightlyRateUsd,

        @NotBlank(message = "Summary is required")
        @Size(max = 500, message = "Summary must not exceed 500 characters")
        String summary,

        @NotBlank(message = "Description is required")
        String description,

        @Size(max = 500, message = "Image URL must not exceed 500 characters")
        String imageUrl
) {
}
