package com.ethiotour.backend.domain.model;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.enums.ItineraryStatus;
import com.ethiotour.backend.domain.enums.PreferredCurrency;
import com.ethiotour.backend.domain.exception.DomainException;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ItineraryDomainTest {

    @Test
    void createsValidItineraryWithNormalizedFieldsAndDefaultStatus() {
        UUID userId = UUID.randomUUID();
        Itinerary itinerary = Itinerary.create(
                userId,
                "  Northern Historic Circuit  ",
                "  Lalibela, Gondar, and Simien Mountains  ",
                LocalDate.of(2027, 1, 10),
                LocalDate.of(2027, 1, 15),
                null
        );

        assertThat(itinerary.getTitle()).isEqualTo("Northern Historic Circuit");
        assertThat(itinerary.getDescription()).isEqualTo("Lalibela, Gondar, and Simien Mountains");
        assertThat(itinerary.getPreferredCurrency()).isEqualTo(PreferredCurrency.USD);
        assertThat(itinerary.getStatus()).isEqualTo(ItineraryStatus.DRAFT);
        assertThat(itinerary.totalDays()).isEqualTo(6);
        assertThat(itinerary.isOwnedBy(userId)).isTrue();
        assertThat(itinerary.isOwnedBy(UUID.randomUUID())).isFalse();
        assertThat(itinerary.containsDate(LocalDate.of(2027, 1, 12))).isTrue();
        assertThat(itinerary.containsDate(LocalDate.of(2027, 1, 16))).isFalse();
    }

    @Test
    void rejectsBlankTitleOrInvalidDateRange() {
        UUID userId = UUID.randomUUID();

        assertThatThrownBy(() -> Itinerary.create(
                userId, "   ", null, LocalDate.of(2027, 1, 10), LocalDate.of(2027, 1, 12), PreferredCurrency.USD))
                .isInstanceOf(DomainException.class)
                .extracting(e -> ((DomainException) e).getErrorCode())
                .isEqualTo(DomainErrorCode.VALIDATION_ERROR);

        assertThatThrownBy(() -> Itinerary.create(
                userId, "Invalid Dates", null, LocalDate.of(2027, 1, 15), LocalDate.of(2027, 1, 10), PreferredCurrency.USD))
                .isInstanceOf(DomainException.class)
                .extracting(e -> ((DomainException) e).getErrorCode())
                .isEqualTo(DomainErrorCode.VALIDATION_ERROR);

        assertThatThrownBy(() -> Itinerary.create(
                userId, "Too Long", null, LocalDate.of(2027, 1, 1), LocalDate.of(2028, 1, 5), PreferredCurrency.ETB))
                .isInstanceOf(DomainException.class)
                .extracting(e -> ((DomainException) e).getErrorCode())
                .isEqualTo(DomainErrorCode.VALIDATION_ERROR);
    }

    @Test
    void validatesItineraryDayAgainstParentRangeAndDayNumber() {
        Itinerary itinerary = Itinerary.create(
                UUID.randomUUID(),
                "Short Trip",
                null,
                LocalDate.of(2027, 2, 1),
                LocalDate.of(2027, 2, 3),
                PreferredCurrency.ETB
        );

        ItineraryDay valid = ItineraryDay.create(
                itinerary, 2, LocalDate.of(2027, 2, 2), "Lalibela Churches", "Lalibela", "Morning walk", null);
        assertThat(valid.getDayNumber()).isEqualTo(2);

        assertThatThrownBy(() -> ItineraryDay.create(
                itinerary, 0, LocalDate.of(2027, 2, 1), "Bad Day", null, null, null))
                .isInstanceOf(DomainException.class)
                .extracting(e -> ((DomainException) e).getErrorCode())
                .isEqualTo(DomainErrorCode.VALIDATION_ERROR);

        assertThatThrownBy(() -> ItineraryDay.create(
                itinerary, 1, LocalDate.of(2027, 2, 10), "Out of range date", null, null, null))
                .isInstanceOf(DomainException.class)
                .extracting(e -> ((DomainException) e).getErrorCode())
                .isEqualTo(DomainErrorCode.VALIDATION_ERROR);

        assertThatThrownBy(() -> ItineraryDay.create(
                itinerary, 4, LocalDate.of(2027, 2, 3), "Exceeds duration", null, null, null))
                .isInstanceOf(DomainException.class)
                .extracting(e -> ((DomainException) e).getErrorCode())
                .isEqualTo(DomainErrorCode.VALIDATION_ERROR);
    }
}
