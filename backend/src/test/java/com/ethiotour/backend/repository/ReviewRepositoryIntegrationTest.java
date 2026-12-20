package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.enums.ModerationStatus;
import com.ethiotour.backend.domain.model.Review;
import com.ethiotour.backend.domain.model.User;
import com.ethiotour.backend.repository.jpa.ReviewJpaRepository;
import com.ethiotour.backend.repository.jpa.UserJpaRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@ActiveProfiles("test")
class ReviewRepositoryIntegrationTest {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private ReviewJpaRepository reviewJpaRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserJpaRepository userJpaRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void enforcesUniqueVisitorContentConstraintAndSupportsPersistence() {
        String suffix = UUID.randomUUID().toString().substring(0, 8);
        User visitor = userRepository.save(User.registerVisitor(
                "review.unique." + suffix + "@example.com",
                passwordEncoder.encode("Password123"),
                "Review Visitor"
        ));
        UUID contentId = UUID.randomUUID();
        try {
            Review saved = reviewRepository.save(Review.createPending(
                    visitor.getId(),
                    ContentType.DESTINATION,
                    contentId,
                    5,
                    "Breathtaking",
                    "Must visit in Ethiopia."
            ));
            assertThat(reviewRepository.findById(saved.getId())).isPresent();
            assertThat(reviewRepository.existsByVisitorIdAndContentTypeAndContentId(
                    visitor.getId(), ContentType.DESTINATION, contentId)).isTrue();

            Review duplicate = Review.createPending(
                    visitor.getId(),
                    ContentType.DESTINATION,
                    contentId,
                    3,
                    "Duplicate",
                    "Should fail unique constraint."
            );
            assertThatThrownBy(() -> {
                reviewRepository.save(duplicate);
                reviewJpaRepository.flush();
            }).isInstanceOf(DataIntegrityViolationException.class);
        } finally {
            userJpaRepository.deleteById(visitor.getId());
        }
    }

    @Test
    void enforcesRatingAndModerationStatusCheckConstraintsAndCascadeDelete() {
        String suffix = UUID.randomUUID().toString().substring(0, 8);
        User visitor = userRepository.save(User.registerVisitor(
                "review.check." + suffix + "@example.com",
                passwordEncoder.encode("Password123"),
                "Constraint Visitor"
        ));
        UUID contentId = UUID.randomUUID();
        Timestamp now = Timestamp.from(Instant.now());

        // Invalid rating 0 -> DB CHECK constraint failure
        assertThatThrownBy(() -> jdbcTemplate.update(
                "INSERT INTO reviews (id, visitor_id, content_type, content_id, rating, moderation_status, created_at, updated_at) "
                        + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)",
                UUID.randomUUID(), visitor.getId(), ContentType.TOUR_PACKAGE.name(), contentId, 0,
                ModerationStatus.PENDING.name(), now, now
        )).isInstanceOf(DataIntegrityViolationException.class);

        // Invalid rating 6 -> DB CHECK constraint failure
        assertThatThrownBy(() -> jdbcTemplate.update(
                "INSERT INTO reviews (id, visitor_id, content_type, content_id, rating, moderation_status, created_at, updated_at) "
                        + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)",
                UUID.randomUUID(), visitor.getId(), ContentType.TOUR_PACKAGE.name(), contentId, 6,
                ModerationStatus.PENDING.name(), now, now
        )).isInstanceOf(DataIntegrityViolationException.class);

        // Invalid moderation status -> DB CHECK constraint failure
        assertThatThrownBy(() -> jdbcTemplate.update(
                "INSERT INTO reviews (id, visitor_id, content_type, content_id, rating, moderation_status, created_at, updated_at) "
                        + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)",
                UUID.randomUUID(), visitor.getId(), ContentType.TOUR_PACKAGE.name(), contentId, 4,
                "UNKNOWN", now, now
        )).isInstanceOf(DataIntegrityViolationException.class);

        // Valid review is cascade-deleted when visitor user is deleted
        Review saved = reviewRepository.save(Review.createPending(
                visitor.getId(),
                ContentType.EVENT_FESTIVAL,
                contentId,
                4,
                "Timkat celebration",
                "Vibrant festival."
        ));
        assertThat(reviewRepository.findById(saved.getId())).isPresent();

        userJpaRepository.deleteById(visitor.getId());
        assertThat(reviewRepository.findById(saved.getId())).isEmpty();
    }
}
