package com.ethiotour.backend.dto.request;

import com.ethiotour.backend.domain.valueobject.CatalogSlug;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * Validated request payload for creating or updating an event or festival as an administrator.
 */
public record AdminEventFestivalRequest(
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

        @NotBlank(message = "Event month is required")
        @Size(max = 40, message = "Event month must not exceed 40 characters")
        String eventMonth,

        LocalDate eventDate,

        @NotBlank(message = "Location is required")
        @Size(max = 180, message = "Location must not exceed 180 characters")
        String location,

        @NotBlank(message = "Summary is required")
        @Size(max = 500, message = "Summary must not exceed 500 characters")
        String summary,

        @NotBlank(message = "Description is required")
        String description,

        @Size(max = 500, message = "Image URL must not exceed 500 characters")
        String imageUrl
) {
}
