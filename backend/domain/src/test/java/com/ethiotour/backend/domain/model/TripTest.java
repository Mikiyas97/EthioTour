package com.ethiotour.backend.domain.model;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TripTest {

    @Test
    void addAndRemoveItemsPreventsDuplicatesAndValidatesDates() {
        UUID userId = UUID.randomUUID();
        UUID destId = UUID.randomUUID();
        Trip trip = Trip.create(userId, "Northern Loop", LocalDate.of(2027, 1, 14), LocalDate.of(2027, 1, 22), "Notes");

        trip.addItem(ContentType.DESTINATION, destId, 1);
        assertThat(trip.getItems()).hasSize(1);

        assertThatThrownBy(() -> trip.addItem(ContentType.DESTINATION, destId, 2))
                .isInstanceOf(DomainException.class)
                .extracting("errorCode")
                .isEqualTo(DomainErrorCode.CONFLICT);

        UUID itemId = trip.getItems().getFirst().getId();
        trip.removeItem(itemId);
        assertThat(trip.getItems()).isEmpty();

        assertThatThrownBy(() -> Trip.create(userId, "Invalid", LocalDate.of(2027, 2, 10), LocalDate.of(2027, 2, 1), null))
                .isInstanceOf(DomainException.class)
                .extracting("errorCode")
                .isEqualTo(DomainErrorCode.VALIDATION_ERROR);
    }
}
