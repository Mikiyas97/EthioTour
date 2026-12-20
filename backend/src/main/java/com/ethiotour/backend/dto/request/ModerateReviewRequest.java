package com.ethiotour.backend.dto.request;

import com.ethiotour.backend.domain.enums.ModerationStatus;
import jakarta.validation.constraints.NotNull;

/**
 * Request payload for an administrator moderation decision on a review.
 * Moderator identity is always derived from the authenticated principal.
 */
public record ModerateReviewRequest(
        @NotNull(message = "Moderation status is required")
        ModerationStatus moderationStatus
) {
}
