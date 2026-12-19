package com.ethiotour.backend.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class AccommodationControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void listAccommodationsIsPubliclyAccessiblePaginatedAndFilterable() throws Exception {
        mockMvc.perform(get("/api/v1/accommodations")
                        .param("sort", "nightlyRateUsd,asc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.totalElements").value(4))
                .andExpect(jsonPath("$.data.content[0].slug").value("harar-heritage-guesthouse"))
                .andExpect(jsonPath("$.data.content[0].availableRooms").doesNotExist());

        mockMvc.perform(get("/api/v1/accommodations")
                        .param("type", "eco_lodge")
                        .param("priceTier", "midrange")
                        .param("region", "amhara"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(1))
                .andExpect(jsonPath("$.data.content[0].slug").value("lalibela-cliff-eco-lodge"));

        mockMvc.perform(get("/api/v1/accommodations")
                        .param("q", "airport"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(1))
                .andExpect(jsonPath("$.data.content[0].slug").value("skylight-hub-addis"));
    }

    @Test
    void getAccommodationByIdOrSlugReturnsInformationalDetailsAnd404WhenMissing() throws Exception {
        mockMvc.perform(get("/api/v1/accommodations/bale-harenna-forest-lodge"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value("00000000-0000-0000-0006-000000000003"))
                .andExpect(jsonPath("$.data.accommodationType").value("LODGE"))
                .andExpect(jsonPath("$.data.priceTier").value("LUXURY"))
                .andExpect(jsonPath("$.data.nightlyRateUsd").value(210.00));

        mockMvc.perform(get("/api/v1/accommodations/00000000-0000-0000-0006-000000000001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.slug").value("skylight-hub-addis"));

        mockMvc.perform(get("/api/v1/accommodations/unknown-lodge"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));
    }
}
