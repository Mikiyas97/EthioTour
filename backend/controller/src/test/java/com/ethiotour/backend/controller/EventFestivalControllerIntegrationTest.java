package com.ethiotour.backend.controller;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class EventFestivalControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void listsSeededEventsPaginatedWithoutAuth() throws Exception {
        MvcResult result = mockMvc.perform(get("/api/v1/events"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.page").value(0))
                .andExpect(jsonPath("$.data.size").value(20))
                .andExpect(jsonPath("$.data.totalElements").value(4))
                .andExpect(jsonPath("$.data.totalPages").value(1))
                .andExpect(jsonPath("$.data.last").value(true))
                .andExpect(jsonPath("$.data.content.length()").value(4))
                .andReturn();

        List<String> slugs = JsonPath.read(result.getResponse().getContentAsString(), "$.data.content[*].slug");
        assertThat(slugs).containsExactly(
                "timkat-epiphany-gondar",
                "fichee-chambalaalla-hawassa",
                "meskel-true-cross-addis",
                "irreecha-thanksgiving-bishoftu"
        );
    }

    @Test
    void filtersByQueryRegionMonthAndEventMonth() throws Exception {
        // q matches name
        mockMvc.perform(get("/api/v1/events").param("q", "timkat"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(1))
                .andExpect(jsonPath("$.data.content[0].slug").value("timkat-epiphany-gondar"));

        // q matches summary
        mockMvc.perform(get("/api/v1/events").param("q", "demera"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(1))
                .andExpect(jsonPath("$.data.content[0].slug").value("meskel-true-cross-addis"));

        // q matches location
        mockMvc.perform(get("/api/v1/events").param("q", "bishoftu"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(1))
                .andExpect(jsonPath("$.data.content[0].slug").value("irreecha-thanksgiving-bishoftu"));

        // region filter
        mockMvc.perform(get("/api/v1/events").param("region", "sidama"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(1))
                .andExpect(jsonPath("$.data.content[0].slug").value("fichee-chambalaalla-hawassa"));

        // month alias filter
        mockMvc.perform(get("/api/v1/events").param("month", "january"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(1))
                .andExpect(jsonPath("$.data.content[0].eventMonth").value("January"));

        // eventMonth filter
        mockMvc.perform(get("/api/v1/events").param("eventMonth", "September"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(1))
                .andExpect(jsonPath("$.data.content[0].slug").value("meskel-true-cross-addis"));

        // matching month and eventMonth allowed
        mockMvc.perform(get("/api/v1/events")
                        .param("month", "October")
                        .param("eventMonth", "october"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(1));

        // conflicting month and eventMonth rejected
        mockMvc.perform(get("/api/v1/events")
                        .param("month", "January")
                        .param("eventMonth", "September"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));
    }

    @Test
    void supportsAllowlistedSortingAndRejectsInvalidPaginationOrSort() throws Exception {
        mockMvc.perform(get("/api/v1/events")
                        .param("sort", "name,desc")
                        .param("size", "2")
                        .param("page", "0"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.content.length()").value(2))
                .andExpect(jsonPath("$.data.totalPages").value(2))
                .andExpect(jsonPath("$.data.last").value(false))
                .andExpect(jsonPath("$.data.content[0].slug").value("timkat-epiphany-gondar"));

        mockMvc.perform(get("/api/v1/events").param("sort", "description,asc"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));

        mockMvc.perform(get("/api/v1/events").param("page", "-1"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));

        mockMvc.perform(get("/api/v1/events").param("size", "0"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));

        mockMvc.perform(get("/api/v1/events").param("size", "51"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));
    }

    @Test
    void fetchesEventDetailsByUuidAndSlugAndReturnsNotFoundWhenMissing() throws Exception {
        String timkatId = "00000000-0000-0000-0004-000000000001";
        String timkatSlug = "timkat-epiphany-gondar";

        mockMvc.perform(get("/api/v1/events/{idOrSlug}", timkatId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.id").value(timkatId))
                .andExpect(jsonPath("$.data.slug").value(timkatSlug))
                .andExpect(jsonPath("$.data.eventMonth").value("January"))
                .andExpect(jsonPath("$.data.eventDate").value("2027-01-19"))
                .andExpect(jsonPath("$.data.location").value("Fasilides Bath, Gondar"))
                .andExpect(jsonPath("$.data.description").isNotEmpty());

        mockMvc.perform(get("/api/v1/events/{idOrSlug}", timkatSlug))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(timkatId));

        mockMvc.perform(get("/api/v1/events/{idOrSlug}", "TIMKAT-EPIPHANY-GONDAR"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(timkatId));

        mockMvc.perform(get("/api/v1/events/{idOrSlug}", "00000000-0000-0000-0099-000000000999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));

        mockMvc.perform(get("/api/v1/events/{idOrSlug}", "unknown-festival-slug"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));
    }

    @Test
    void exposesOpenApiSpecAndProtectsNonGetRequests() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paths['/api/v1/events'].get").exists())
                .andExpect(jsonPath("$.paths['/api/v1/events/{idOrSlug}'].get").exists());

        mockMvc.perform(post("/api/v1/events"))
                .andExpect(status().isUnauthorized());
    }
}
