package com.ethiotour.backend.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class ExperienceControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void listExperiencesIsPubliclyAccessiblePaginatedAndSortable() throws Exception {
        mockMvc.perform(get("/api/v1/experiences")
                        .param("page", "0")
                        .param("size", "2")
                        .param("sort", "priceUsd,desc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.content.length()").value(2))
                .andExpect(jsonPath("$.data.page").value(0))
                .andExpect(jsonPath("$.data.size").value(2))
                .andExpect(jsonPath("$.data.totalElements").value(6))
                .andExpect(jsonPath("$.data.totalPages").value(3))
                .andExpect(jsonPath("$.data.last").value(false))
                .andExpect(jsonPath("$.data.content[0].slug").value("bale-sanetti-wolf-tracking"))
                .andExpect(jsonPath("$.data.content[1].slug").value("simien-gelada-ridge-trek"));
    }

    @Test
    void listExperiencesFiltersByQueryCategoryRegionAndDestinationId() throws Exception {
        mockMvc.perform(get("/api/v1/experiences")
                        .param("region", "amhara")
                        .param("category", "heritage"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(1))
                .andExpect(jsonPath("$.data.content[0].slug").value("lalibela-sunrise-chanting-walk"));

        mockMvc.perform(get("/api/v1/experiences")
                        .param("q", "coffee"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(1))
                .andExpect(jsonPath("$.data.content[0].slug").value("addis-coffee-ceremony-tour"));

        mockMvc.perform(get("/api/v1/experiences")
                        .param("destinationId", "00000000-0000-0000-0001-000000000043"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(1))
                .andExpect(jsonPath("$.data.content[0].slug").value("lake-chamo-boat-safari"));
    }

    @Test
    void listExperiencesRejectsInvalidSortOrPaginationParameters() throws Exception {
        mockMvc.perform(get("/api/v1/experiences")
                        .param("sort", "passwordHash,asc"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));

        mockMvc.perform(get("/api/v1/experiences")
                        .param("size", "0"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));

        mockMvc.perform(get("/api/v1/experiences")
                        .param("destinationId", "not-a-uuid"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));
    }

    @Test
    void getExperienceByIdAndSlugReturnsDetailsAnd404WhenMissing() throws Exception {
        mockMvc.perform(get("/api/v1/experiences/addis-coffee-ceremony-tour"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.id").value("00000000-0000-0000-0002-000000000001"))
                .andExpect(jsonPath("$.data.slug").value("addis-coffee-ceremony-tour"))
                .andExpect(jsonPath("$.data.durationHours").value(3))
                .andExpect(jsonPath("$.data.priceUsd").value(45.00));

        mockMvc.perform(get("/api/v1/experiences/00000000-0000-0000-0002-000000000002"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.slug").value("lalibela-sunrise-chanting-walk"));

        mockMvc.perform(get("/api/v1/experiences/unknown-experience-slug"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));
    }

    @Test
    void nonGetRequestsOnCatalogRoutesRemainProtected() throws Exception {
        mockMvc.perform(post("/api/v1/experiences")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.errorCode").value("UNAUTHORIZED"));
    }
}
