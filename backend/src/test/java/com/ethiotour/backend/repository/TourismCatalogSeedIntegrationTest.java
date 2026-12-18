package com.ethiotour.backend.repository;

import com.ethiotour.backend.repository.jpa.DestinationJpaRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
class TourismCatalogSeedIntegrationTest {

    @Autowired
    private DestinationJpaRepository destinationJpaRepository;

    @Test
    void flywaySeedsFiftyThreeDestinationsAcrossFourteenRegions() {
        assertThat(destinationJpaRepository.count()).isEqualTo(53L);
        assertThat(destinationJpaRepository.countDistinctRegions()).isEqualTo(14L);
        assertThat(destinationJpaRepository.findBySlug("lalibela-rock-hewn-churches")).isPresent();
    }
}
