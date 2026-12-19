package com.ethiotour.backend.dto.request;

import com.ethiotour.backend.domain.enums.ItineraryStatus;
import com.ethiotour.backend.domain.enums.PreferredCurrency;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * Request payload for updating a visitor-owned travel itinerary.
 */
public record UpdateItineraryRequest(
        @NotBlank(message = "Title is required")
        @Size(max = 180, message = "Title must not exceed 180 characters")
        String title,

        @Size(max = 1000, message = "Description must not exceed 1000 characters")
        String description,

        @NotNull(message = "Start date is required")
        LocalDate startDate,

        @NotNull(message = "End date is required")
        LocalDate endDate,

        PreferredCurrency preferredCurrency,

        ItineraryStatus status
) {
}
