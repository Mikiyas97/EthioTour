package com.ethiotour.backend.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.UUID;

/**
 * Request payload for creating a scheduled day inside a visitor-owned itinerary.
 */
public record CreateItineraryDayRequest(
        @NotNull(message = "Day number is required")
        @Min(value = 1, message = "Day number must be 1 or greater")
        Integer dayNumber,

        @NotNull(message = "Day date is required")
        LocalDate dayDate,

        @NotBlank(message = "Title is required")
        @Size(max = 180, message = "Title must not exceed 180 characters")
        String title,

        @Size(max = 180, message = "Location must not exceed 180 characters")
        String location,

        @Size(max = 2000, message = "Notes must not exceed 2000 characters")
        String notes,

        UUID destinationId
) {
}
