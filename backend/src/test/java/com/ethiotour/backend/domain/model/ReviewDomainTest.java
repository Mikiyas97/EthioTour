package com.ethiotour.backend.domain.model;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.enums.ModerationStatus;
import com.ethiotour.backend.domain.exception.DomainException;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ReviewDomainTest {

    @Test
    void validatesRatingBoundsAndNormalizesOptionalText() {
        UUID visitorId = UUID.randomUUID();
        UUID contentId = UUID.randomUUID();

        Review review = Review.createPending(
                visitorId,
                ContentType.DESTINATION,
                contentId,
                5,
                "  Unforgettable trip  ",
                "  Incredible rock-hewn churches.  "
        );

        assertThat(review.getRating()).isEqualTo(5);
        assertThat(review.getTitle()).isEqualTo("Unforgettable trip");
        assertThat(review.getComment()).isEqualTo("Incredible rock-hewn churches.");
        assertThat(review.getModerationStatus()).isEqualTo(ModerationStatus.PENDING);
        assertThat(review.getModeratedBy()).isNull();
        assertThat(review.getModeratedAt()).isNull();

        assertThatThrownBy(() -> Review.createPending(visitorId, ContentType.DESTINATION, contentId, 0, null, null))
                .isInstanceOf(DomainException.class)
                .extracting(e -> ((DomainException) e).getErrorCode())
                .isEqualTo(DomainErrorCode.VALIDATION_ERROR);

        assertThatThrownBy(() -> Review.createPending(visitorId, ContentType.DESTINATION, contentId, 6, null, null))
                .isInstanceOf(DomainException.class)
                .extracting(e -> ((DomainException) e).getErrorCode())
                .isEqualTo(DomainErrorCode.VALIDATION_ERROR);
    }

    @Test
    void moderatesOnlyToApprovedOrRejectedAndTracksModerator() {
        Review review = Review.createPending(
                UUID.randomUUID(),
                ContentType.EXPERIENCE,
                UUID.randomUUID(),
                4,
                "Great guide",
                "Loved the hike"
        );
        UUID moderatorId = UUID.randomUUID();

        assertThatThrownBy(() -> review.moderate(moderatorId, ModerationStatus.PENDING))
                .isInstanceOf(DomainException.class)
                .extracting(e -> ((DomainException) e).getErrorCode())
                .isEqualTo(DomainErrorCode.VALIDATION_ERROR);

        assertThatThrownBy(() -> review.moderate(null, ModerationStatus.APPROVED))
                .isInstanceOf(DomainException.class)
                .extracting(e -> ((DomainException) e).getErrorCode())
                .isEqualTo(DomainErrorCode.VALIDATION_ERROR);

        review.moderate(moderatorId, ModerationStatus.APPROVED);
        assertThat(review.getModerationStatus()).isEqualTo(ModerationStatus.APPROVED);
        assertThat(review.getModeratedBy()).isEqualTo(moderatorId);
        assertThat(review.getModeratedAt()).isNotNull();
    }
}
