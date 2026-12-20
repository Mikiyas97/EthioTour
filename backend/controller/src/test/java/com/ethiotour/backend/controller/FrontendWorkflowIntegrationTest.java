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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class FrontendWorkflowIntegrationTest {

    private static final String LALIBELA_ID = "00000000-0000-0000-0001-000000000010";
    private static final String NORTHERN_TOUR_ID = "00000000-0000-0000-0003-000000000001";
    private static final String SKYLIGHT_HOTEL_ID = "00000000-0000-0000-0006-000000000001";
    private static final String DEMO_TRAVELER_ID = "00000000-0000-0000-0099-000000000001";

    @Autowired
    private MockMvc mockMvc;

    @Test
    void publicRegionsSiteContentAndGeminiTravelGuideWork() throws Exception {
        mockMvc.perform(get("/api/v1/regions"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.length()").value(11));

        mockMvc.perform(get("/api/v1/site-content"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.heroTitle").isNotEmpty())
                .andExpect(jsonPath("$.data.featuredDestinationIds.length()").value(6));

        mockMvc.perform(get("/api/v1/travel-guide"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.length()").value(4));

        mockMvc.perform(post("/api/v1/travel-guide/ask")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"question\":\"When is the best season to visit Lalibela?\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.answer").isNotEmpty())
                .andExpect(jsonPath("$.data.model").value("gemini-flash-latest"))
                .andExpect(jsonPath("$.data.fallbackUsed").value(true));

        mockMvc.perform(post("/api/v1/travel-guide/ask")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "question": "How many days should I stay there?",
                                  "history": [
                                    {"role": "user", "text": "Tell me about Lalibela."},
                                    {"role": "assistant", "text": "Lalibela is famous for its rock-hewn churches."}
                                  ]
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.answer").isNotEmpty());
    }

    @Test
    void registerLoginFavoritesTripsAndBookingsWorkEndToEnd() throws Exception {
        // 1. Register new account with phone & country
        MvcResult reg = mockMvc.perform(post("/api/v1/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "fullName": "Dawit Bekele",
                                  "email": "dawit.flow@example.com",
                                  "password": "Password123",
                                  "phone": "+251 911 223 344",
                                  "country": "Ethiopia"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.email").value("dawit.flow@example.com"))
                .andReturn();
        String newUserId = JsonPath.read(reg.getResponse().getContentAsString(), "$.data.id");

        // 2. Login as new account and inspect initialized profile
        MvcResult login = mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"dawit.flow@example.com\",\"password\":\"Password123\"}"))
                .andExpect(status().isOk())
                .andReturn();
        String userToken = JsonPath.read(login.getResponse().getContentAsString(), "$.data.accessToken");

        mockMvc.perform(get("/api/v1/profile").header(HttpHeaders.AUTHORIZATION, "Bearer " + userToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.phone").value("+251 911 223 344"))
                .andExpect(jsonPath("$.data.country").value("Ethiopia"));

        // 3. Toggle favorite for TOUR_PACKAGE and ACCOMMODATION
        mockMvc.perform(post("/api/v1/favorites/toggle")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + userToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"contentType\":\"TOUR_PACKAGE\",\"contentId\":\"" + NORTHERN_TOUR_ID + "\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.favorited").value(true));

        mockMvc.perform(post("/api/v1/favorites/toggle")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + userToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"contentType\":\"ACCOMMODATION\",\"contentId\":\"" + SKYLIGHT_HOTEL_ID + "\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.favorited").value(true));

        // 4. Create trip, add item, remove item, delete trip
        MvcResult tripRes = mockMvc.perform(post("/api/v1/trips")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + userToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"My Simien & Lalibela Trip\",\"startDate\":\"2027-03-01\",\"endDate\":\"2027-03-07\"}"))
                .andExpect(status().isCreated())
                .andReturn();
        String tripId = JsonPath.read(tripRes.getResponse().getContentAsString(), "$.data.id");

        MvcResult itemRes = mockMvc.perform(post("/api/v1/trips/" + tripId + "/items")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + userToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"contentType\":\"DESTINATION\",\"itemId\":\"" + LALIBELA_ID + "\",\"dayNumber\":2}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.items.length()").value(1))
                .andReturn();
        String tripItemId = JsonPath.read(itemRes.getResponse().getContentAsString(), "$.data.items[0].id");

        mockMvc.perform(delete("/api/v1/trips/" + tripId + "/items/" + tripItemId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + userToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.items.length()").value(0));

        mockMvc.perform(delete("/api/v1/trips/" + tripId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + userToken))
                .andExpect(status().isOk());

        // 5. Create tour and hotel bookings, list, and cancel one
        MvcResult tourBookingRes = mockMvc.perform(post("/api/v1/bookings/tours")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + userToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"tourPackageId\":\"" + NORTHERN_TOUR_ID + "\",\"travelDate\":\"2027-03-10\",\"travelers\":2}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.status").value("PENDING"))
                .andExpect(jsonPath("$.data.totalPriceEtb").value(97000.00))
                .andReturn();
        String tourBookingId = JsonPath.read(tourBookingRes.getResponse().getContentAsString(), "$.data.id");

        mockMvc.perform(post("/api/v1/bookings/hotels")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + userToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"accommodationId\":\"" + SKYLIGHT_HOTEL_ID + "\",\"checkIn\":\"2027-03-15\",\"checkOut\":\"2027-03-18\",\"guests\":2}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.hotelDetails.nights").value(3))
                .andExpect(jsonPath("$.data.totalPriceEtb").value(42000.00));

        mockMvc.perform(patch("/api/v1/bookings/" + tourBookingId + "/cancel")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + userToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.status").value("CANCELLED"));

        // 6. Demo admin login + admin overview, users, bookings, site content, and catalog CRUD
        MvcResult adminLogin = mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"admin@ethiotour.demo\",\"password\":\"admin123\"}"))
                .andExpect(status().isOk())
                .andReturn();
        String adminToken = JsonPath.read(adminLogin.getResponse().getContentAsString(), "$.data.accessToken");

        mockMvc.perform(get("/api/v1/admin/overview").header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalDestinations").value(53))
                .andExpect(jsonPath("$.data.recentBookings").isArray());

        mockMvc.perform(get("/api/v1/admin/users").header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.content").isArray());

        mockMvc.perform(get("/api/v1/admin/users/" + DEMO_TRAVELER_ID + "/bookings")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.length()").value(2));

        mockMvc.perform(patch("/api/v1/admin/users/" + newUserId + "/status")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"status\":\"DEACTIVATED\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.status").value("DEACTIVATED"));

        // Admin creates an experience, toggles publish, and deletes it
        MvcResult expCreate = mockMvc.perform(post("/api/v1/admin/experiences")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "slug": "test-dorze-weaving",
                                  "name": "Dorze Weaving Workshop",
                                  "region": "South Ethiopia",
                                  "category": "Culture",
                                  "durationHours": 3,
                                  "priceUsd": 35.00,
                                  "summary": "Traditional bamboo weaving demo.",
                                  "description": "Hands-on bamboo hut and cotton weaving visit."
                                }
                                """))
                .andExpect(status().isCreated())
                .andReturn();
        String expId = JsonPath.read(expCreate.getResponse().getContentAsString(), "$.data.id");

        mockMvc.perform(patch("/api/v1/admin/experiences/" + expId + "/publish")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"published\":false}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.published").value(false));

        mockMvc.perform(delete("/api/v1/admin/experiences/" + expId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isOk());

        // Admin updates homepage site content
        mockMvc.perform(put("/api/v1/admin/site-content")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "heroTitle": "Discover Ethiopia",
                                  "heroSubtitle": "Curated heritage and highlands.",
                                  "featuredDestinationIds": ["00000000-0000-0000-0001-000000000010"],
                                  "promoBanner": {"enabled": true, "title": "Dry Season", "subtitle": "Oct-May", "targetUrl": "/tours"}
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.heroTitle").value("Discover Ethiopia"));
    }
}
