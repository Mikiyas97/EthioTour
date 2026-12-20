package com.ethiotour.backend.controller;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class ReviewAndBookingAvailabilityIntegrationTest {

    private static final String LALIBELA_ID = "00000000-0000-0000-0001-000000000010";
    private static final String LALIBELA_HOTEL_ID = "00000000-0000-0000-0006-000000000002";
    private static final String LALIBELA_DELUXE_ROOM_ID = "00000000-0000-0000-0011-000000000004"; // availableCount = 3

    @Autowired
    private MockMvc mockMvc;

    @Test
    void reviewsSubmitListAndAdminModerateWork() throws Exception {
        String userToken = login("traveler@ethiotour.demo", "demo123");
        String adminToken = login("admin@ethiotour.demo", "admin123");

        // Submit review
        MvcResult created = mockMvc.perform(post("/api/v1/reviews")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + userToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "contentType": "DESTINATION",
                                  "contentId": "%s",
                                  "rating": 5,
                                  "comment": "Unforgettable rock-hewn churches at sunrise."
                                }
                                """.formatted(LALIBELA_ID)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.rating").value(5))
                .andReturn();
        String reviewId = JsonPath.read(created.getResponse().getContentAsString(), "$.data.id");

        // Second review by same account for same item -> 409 CONFLICT
        mockMvc.perform(post("/api/v1/reviews")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + userToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "contentType": "DESTINATION",
                                  "contentId": "%s",
                                  "rating": 4,
                                  "comment": "Trying a duplicate review."
                                }
                                """.formatted(LALIBELA_ID)))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.errorCode").value("CONFLICT"));

        // Public list shows averageRating = 5.0 and count = 1
        mockMvc.perform(get("/api/v1/reviews")
                        .param("contentType", "DESTINATION")
                        .param("contentId", LALIBELA_ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.averageRating").value(5.0))
                .andExpect(jsonPath("$.data.reviewCount").value(1));

        // Admin hides review
        mockMvc.perform(patch("/api/v1/admin/reviews/" + reviewId + "/publish")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"published\":false}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.published").value(false));

        mockMvc.perform(get("/api/v1/reviews")
                        .param("contentType", "DESTINATION")
                        .param("contentId", LALIBELA_ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.reviewCount").value(0));

        // Cleanup
        mockMvc.perform(delete("/api/v1/admin/reviews/" + reviewId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isOk());
    }

    @Test
    void roomAvailabilityPreventsOverbookingOnOverlappingDates() throws Exception {
        String userToken = login("elena@ethiotour.demo", "demo123");

        String overlapBody = """
                {
                  "accommodationId": "%s",
                  "roomId": "%s",
                  "checkIn": "2027-06-01",
                  "checkOut": "2027-06-04",
                  "guests": 2
                }
                """.formatted(LALIBELA_HOTEL_ID, LALIBELA_DELUXE_ROOM_ID);

        for (int i = 0; i < 3; i++) {
            mockMvc.perform(post("/api/v1/bookings/hotels")
                            .header(HttpHeaders.AUTHORIZATION, "Bearer " + userToken)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(overlapBody))
                    .andExpect(status().isCreated());
        }

        // 4th overlapping booking fails with 409 CONFLICT
        mockMvc.perform(post("/api/v1/bookings/hotels")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + userToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(overlapBody))
                .andExpect(status().isConflict());

        // Non-overlapping dates still succeed
        mockMvc.perform(post("/api/v1/bookings/hotels")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + userToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "accommodationId": "%s",
                                  "roomId": "%s",
                                  "checkIn": "2027-06-04",
                                  "checkOut": "2027-06-06",
                                  "guests": 2
                                }
                                """.formatted(LALIBELA_HOTEL_ID, LALIBELA_DELUXE_ROOM_ID)))
                .andExpect(status().isCreated());
    }

    @Test
    void userCanChangePasswordAndLoginWithNewPassword() throws Exception {
        mockMvc.perform(post("/api/v1/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "fullName": "Password Changer",
                                  "email": "pw.change@example.com",
                                  "password": "OldPassword1"
                                }
                                """))
                .andExpect(status().isCreated());

        String token = login("pw.change@example.com", "OldPassword1");

        mockMvc.perform(post("/api/v1/auth/change-password")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"currentPassword\":\"OldPassword1\",\"newPassword\":\"NewPassword2\"}"))
                .andExpect(status().isOk());

        // Old password rejected, new password succeeds
        mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"pw.change@example.com\",\"password\":\"OldPassword1\"}"))
                .andExpect(status().isUnauthorized());

        login("pw.change@example.com", "NewPassword2");
    }

    private String login(String email, String password) throws Exception {
        MvcResult res = mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"" + email + "\",\"password\":\"" + password + "\"}"))
                .andExpect(status().isOk())
                .andReturn();
        return JsonPath.read(res.getResponse().getContentAsString(), "$.data.accessToken");
    }
}
