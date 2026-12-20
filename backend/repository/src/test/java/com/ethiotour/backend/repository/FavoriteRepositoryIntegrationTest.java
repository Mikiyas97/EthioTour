package com.ethiotour.backend.repository;

import com.ethiotour.backend.service.repository.FavoriteRepository;
import com.ethiotour.backend.service.repository.UserRepository;
import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.Favorite;
import com.ethiotour.backend.domain.model.User;
import com.ethiotour.backend.repository.entity.FavoriteEntity;
import com.ethiotour.backend.repository.jpa.FavoriteJpaRepository;
import com.ethiotour.backend.repository.jpa.UserJpaRepository;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@ActiveProfiles("test")
class FavoriteRepositoryIntegrationTest {

    private static final UUID LALIBELA_DESTINATION_ID = UUID.fromString("00000000-0000-0000-0001-000000000010");
    private static final UUID COFFEE_EXPERIENCE_ID = UUID.fromString("00000000-0000-0000-0002-000000000001");

    @Autowired
    private FavoriteRepository favoriteRepository;

    @Autowired
    private FavoriteJpaRepository favoriteJpaRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserJpaRepository userJpaRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EntityManager entityManager;

    @Test
    void domainModelAllowsAllCatalogTypesAndRejectsUnsupportedOrNullTypes() {
        UUID visitorId = UUID.randomUUID();

        assertThat(Favorite.create(visitorId, ContentType.TOUR_PACKAGE, COFFEE_EXPERIENCE_ID, null, null).getContentType())
                .isEqualTo(ContentType.TOUR_PACKAGE);
        assertThat(Favorite.create(visitorId, ContentType.ACCOMMODATION, COFFEE_EXPERIENCE_ID, null, null).getContentType())
                .isEqualTo(ContentType.ACCOMMODATION);

        assertThatThrownBy(() -> Favorite.create(visitorId, ContentType.EVENT_FESTIVAL, COFFEE_EXPERIENCE_ID, null, null))
                .isInstanceOf(DomainException.class)
                .extracting(ex -> ((DomainException) ex).getErrorCode())
                .isEqualTo(DomainErrorCode.VALIDATION_ERROR);

        assertThatThrownBy(() -> Favorite.create(visitorId, null, COFFEE_EXPERIENCE_ID, null, null))
                .isInstanceOf(DomainException.class)
                .extracting(ex -> ((DomainException) ex).getErrorCode())
                .isEqualTo(DomainErrorCode.VALIDATION_ERROR);
    }

    @Test
    void databaseEnforcesUniqueVisitorContentConstraint() {
        User visitor = userRepository.save(User.registerVisitor(
                "fav.unique@example.com",
                passwordEncoder.encode("Password123"),
                "Unique Favorite Visitor"
        ));

        Favorite saved = favoriteRepository.save(Favorite.create(
                visitor.getId(),
                ContentType.DESTINATION,
                LALIBELA_DESTINATION_ID,
                "{\"name\":\"Lalibela Rock-Hewn Churches\"}",
                "Bucket list"
        ));
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getNotes()).isEqualTo("Bucket list");

        FavoriteEntity duplicate = FavoriteEntity.fromDomain(Favorite.create(
                visitor.getId(),
                ContentType.DESTINATION,
                LALIBELA_DESTINATION_ID,
                null,
                "Duplicate attempt"
        ));

        assertThatThrownBy(() -> favoriteJpaRepository.saveAndFlush(duplicate))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    @Transactional
    void deletingVisitorCascadesDeleteToFavorites() {
        User visitor = userRepository.save(User.registerVisitor(
                "fav.cascade@example.com",
                passwordEncoder.encode("Password123"),
                "Cascade Visitor"
        ));

        Favorite saved = favoriteRepository.save(Favorite.create(
                visitor.getId(),
                ContentType.EXPERIENCE,
                COFFEE_EXPERIENCE_ID,
                "{\"name\":\"Traditional Ethiopian Coffee Ceremony\"}",
                null
        ));
        entityManager.flush();
        assertThat(favoriteJpaRepository.findById(saved.getId())).isPresent();

        userJpaRepository.deleteById(visitor.getId());
        entityManager.flush();
        entityManager.clear();

        assertThat(favoriteJpaRepository.findById(saved.getId())).isEmpty();
    }
}
