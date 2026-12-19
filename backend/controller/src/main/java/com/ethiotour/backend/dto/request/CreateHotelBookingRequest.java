package com.ethiotour.backend.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.UUID;

public record CreateHotelBookingRequest(
        @NotNull(message = "Accommodation ID is required")
        UUID accommodationId,

        UUID roomId,

        @NotNull(message = "Check-in date is required")
        LocalDate checkIn,

        @NotNull(message = "Check-out date is required")
        LocalDate checkOut,

        @Min(value = 1, message = "Guests must be at least 1")
        @Max(value = 20, message = "Guests must not exceed 20")
        int guests,

        String contactName,
        String contactEmail,
        String contactPhone
) {
}
