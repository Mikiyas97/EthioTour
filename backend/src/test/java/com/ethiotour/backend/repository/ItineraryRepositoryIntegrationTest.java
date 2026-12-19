package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.enums.PreferredCurrency;
import com.ethiotour.backend.domain.model.Itinerary;
import com.ethiotour.backend.domain.model.ItineraryDay;
import com.ethiotour.backend.domain.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@ActiveProfiles("test")
class ItineraryRepositoryIntegrationTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ItineraryRepository itineraryRepository;

    @Autowired
    private ItineraryDayRepository itineraryDayRepository;

    @Test
    void persistsItineraryAndOrderedDaysAndEnforcesUniqueness() {
        User user = userRepository.save(User.registerVisitor(
                "itinerary.repo." + UUID.randomUUID().toString().substring(0, 8) + "@example.com",
                "hashed-password",
                "Abebe Bikila"
        ));

        Itinerary itinerary = itineraryRepository.save(Itinerary.create(
                user.getId(),
                "Omo Valley Adventure",
                "Cultural circuit across southern Ethiopia",
                LocalDate.of(2027, 3, 1),
                LocalDate.of(2027, 3, 4),
                PreferredCurrency.USD
        ));

        itineraryDayRepository.save(ItineraryDay.create(
                itinerary, 2, LocalDate.of(2027, 3, 2), "Konso Terraces", "Konso", null, null));
        itineraryDayRepository.save(ItineraryDay.create(
                itinerary, 1, LocalDate.of(2027, 3, 1), "Arba Minch Arrival", "Arba Minch", null, null));

        assertThat(itineraryRepository.findByIdAndUserId(itinerary.getId(), user.getId())).isPresent();
        assertThat(itineraryDayRepository.findByItineraryId(itinerary.getId()))
                .extracting(ItineraryDay::getDayNumber)
                .containsExactly(1, 2);

        ItineraryDay duplicateNumber = ItineraryDay.create(
                itinerary, 1, LocalDate.of(2027, 3, 3), "Duplicate Day Number", null, null, null);
        assertThatThrownBy(() -> itineraryDayRepository.save(duplicateNumber))
                .isInstanceOf(DataIntegrityViolationException.class);
    }
}
