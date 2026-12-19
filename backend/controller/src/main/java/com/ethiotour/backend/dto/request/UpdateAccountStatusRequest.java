package com.ethiotour.backend.dto.request;

import com.ethiotour.backend.domain.enums.AccountStatus;
import jakarta.validation.constraints.NotNull;

/**
 * Request payload for visitor self-service account status change.
 */
public record UpdateAccountStatusRequest(
        @NotNull(message = "Account status is required")
        AccountStatus status
) {
}
