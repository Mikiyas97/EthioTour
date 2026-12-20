package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.enums.AccountStatus;
import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.enums.ModerationStatus;
import com.ethiotour.backend.domain.enums.Role;
import com.ethiotour.backend.domain.model.Review;
import com.ethiotour.backend.domain.model.User;
import com.ethiotour.backend.repository.ReviewRepository;
import com.ethiotour.backend.repository.UserRepository;
import com.ethiotour.backend.repository.jpa.UserJpaRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class PublicReviewControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserJpaRepository userJpaRepository;

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    void returnsOnlyApprovedReviewsSupportsFiltersPaginationAndStats() throws Exception {
        String suffix = UUID.randomUUID().toString().substring(0, 8);
        Instant now = Instant.now();
        User admin = userRepository.save(new User(
                UUID.randomUUID(),
                "pub.rev.admin." + suffix + "@example.com",
                passwordEncoder.encode("Password123"),
                "Mod Admin",
                Role.ADMIN,
                AccountStatus.ACTIVE,
                now,
                now
        ));
        User visitor1 = userRepository.save(User.registerVisitor(
                "pub.rev.v1." + suffix + "@example.com",
                passwordEncoder.encode("Password123"),
                "Visitor One"
        ));
        User visitor2 = userRepository.save(User.registerVisitor(
                "pub.rev.v2." + suffix + "@example.com",
                passwordEncoder.encode("Password123"),
                "Visitor Two"
        ));
        User visitor3 = userRepository.save(User.registerVisitor(
                "pub.rev.v3." + suffix + "@example.com",
                passwordEncoder.encode("Password123"),
                "Visitor Three"
        ));

        UUID destId = UUID.randomUUID();
        UUID expId = UUID.randomUUID();
        try {
            // Approved destination reviews (ratings 5 and 3 -> avg 4.0)
            Review approvedDest1 = Review.createPending(
                    visitor1.getId(), ContentType.DESTINATION, destId, 5, "Amazing", "Loved Lalibela");
            approvedDest1.moderate(admin.getId(), ModerationStatus.APPROVED);
            reviewRepository.save(approvedDest1);

            Review approvedDest2 = Review.createPending(
                    visitor2.getId(), ContentType.DESTINATION, destId, 3, "Good", "Crowded but historic");
            approvedDest2.moderate(admin.getId(), ModerationStatus.APPROVED);
            reviewRepository.save(approvedDest2);

            // Pending and Rejected on same destination -> must NEVER appear or affect stats
            Review pendingDest = Review.createPending(
                    visitor3.getId(), ContentType.DESTINATION, destId, 1, "Pending Secret", "Not approved");
            reviewRepository.save(pendingDest);

            Review rejectedExp = Review.createPending(
                    visitor1.getId(), ContentType.EXPERIENCE, expId, 2, "Rejected Secret", "Spam");
            rejectedExp.moderate(admin.getId(), ModerationStatus.REJECTED);
            reviewRepository.save(rejectedExp);

            Review approvedExp = Review.createPending(
                    visitor2.getId(), ContentType.EXPERIENCE, expId, 4, "Fun trek", "Great guide");
            approvedExp.moderate(admin.getId(), ModerationStatus.APPROVED);
            reviewRepository.save(approvedExp);

            // Anonymous GET filtered by destination -> 2 approved only, no internal fields leaked
            mockMvc.perform(get("/api/v1/reviews")
                            .param("contentType", "DESTINATION")
                            .param("contentId", destId.toString())
                            .param("page", "0")
                            .param("size", "1"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.data.totalElements").value(2))
                    .andExpect(jsonPath("$.data.totalPages").value(2))
                    .andExpect(jsonPath("$.data.content.length()").value(1))
                    .andExpect(jsonPath("$.data.content[0].moderationStatus").doesNotExist())
                    .andExpect(jsonPath("$.data.content[0].moderatedBy").doesNotExist())
                    .andExpect(jsonPath("$.data.content[0].visitorId").doesNotExist());

            // Unfiltered stats include only the 3 approved reviews (5, 3, 4 -> avg 4.0)
            mockMvc.perform(get("/api/v1/reviews/stats"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.data.totalReviews").value(3))
                    .andExpect(jsonPath("$.data.averageRating").value(4.0))
                    .andExpect(jsonPath("$.data.ratingCounts['1']").value(0))
                    .andExpect(jsonPath("$.data.ratingCounts['2']").value(0))
                    .andExpect(jsonPath("$.data.ratingCounts['3']").value(1))
                    .andExpect(jsonPath("$.data.ratingCounts['4']").value(1))
                    .andExpect(jsonPath("$.data.ratingCounts['5']").value(1));

            // Filtered stats for destination -> 2 approved (5 and 3 -> avg 4.0)
            mockMvc.perform(get("/api/v1/reviews/stats")
                            .param("contentType", "DESTINATION")
                            .param("contentId", destId.toString()))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.data.totalReviews").value(2))
                    .andExpect(jsonPath("$.data.averageRating").value(4.0))
                    .andExpect(jsonPath("$.data.ratingCounts['1']").value(0))
                    .andExpect(jsonPath("$.data.ratingCounts['3']").value(1))
                    .andExpect(jsonPath("$.data.ratingCounts['5']").value(1));

            // Empty stats for content item with no approved reviews
            mockMvc.perform(get("/api/v1/reviews/stats")
                            .param("contentType", "TOUR_PACKAGE")
                            .param("contentId", UUID.randomUUID().toString()))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.data.totalReviews").value(0))
                    .andExpect(jsonPath("$.data.averageRating").value(0.0))
                    .andExpect(jsonPath("$.data.ratingCounts['1']").value(0))
                    .andExpect(jsonPath("$.data.ratingCounts['5']").value(0));

            // /api/v1/reviews/me MUST stay protected
            mockMvc.perform(get("/api/v1/reviews/me"))
                    .andExpect(status().isUnauthorized());

            // OpenAPI includes public review endpoints
            mockMvc.perform(get("/v3/api-docs"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.paths['/api/v1/reviews'].get").exists())
                    .andExpect(jsonPath("$.paths['/api/v1/reviews/stats'].get").exists());
        } finally {
            userJpaRepository.deleteById(visitor1.getId());
            userJpaRepository.deleteById(visitor2.getId());
            userJpaRepository.deleteById(visitor3.getId());
            userJpaRepository.deleteById(admin.getId());
        }
    }
}
