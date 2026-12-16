package com.ethiotour.backend.dto.request;

import com.ethiotour.backend.domain.enums.BookingStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateBookingStatusRequest(
        @NotNull(message = "Status is required")
        BookingStatus status
) {
}
