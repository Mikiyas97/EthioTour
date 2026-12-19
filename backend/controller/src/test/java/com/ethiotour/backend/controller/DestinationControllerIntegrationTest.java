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
class DestinationControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void listsAllFiftyThreeSeededDestinationsAcrossPagesWithoutAuth() throws Exception {
        MvcResult firstPage = mockMvc.perform(get("/api/v1/destinations")
                        .param("page", "0")
                        .param("size", "50"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.page").value(0))
                .andExpect(jsonPath("$.data.size").value(50))
                .andExpect(jsonPath("$.data.totalElements").value(53))
                .andExpect(jsonPath("$.data.totalPages").value(2))
                .andExpect(jsonPath("$.data.last").value(false))
                .andExpect(jsonPath("$.data.content.length()").value(50))
                .andReturn();

        MvcResult secondPage = mockMvc.perform(get("/api/v1/destinations")
                        .param("page", "1")
                        .param("size", "50"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.page").value(1))
                .andExpect(jsonPath("$.data.totalElements").value(53))
                .andExpect(jsonPath("$.data.last").value(true))
                .andExpect(jsonPath("$.data.content.length()").value(3))
                .andReturn();

        List<String> firstPageCodes = JsonPath.read(firstPage.getResponse().getContentAsString(), "$.data.content[*].code");
        List<String> secondPageCodes = JsonPath.read(secondPage.getResponse().getContentAsString(), "$.data.content[*].code");
        assertThat(firstPageCodes).doesNotContainAnyElementsOf(secondPageCodes);
        assertThat(firstPageCodes.size() + secondPageCodes.size()).isEqualTo(53);
    }

    @Test
    void filtersByRegionAndCategoryCaseInsensitively() throws Exception {
        MvcResult regionResult = mockMvc.perform(get("/api/v1/destinations")
                        .param("region", "amhara")
                        .param("size", "50"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(6))
                .andReturn();

        List<String> regions = JsonPath.read(regionResult.getResponse().getContentAsString(), "$.data.content[*].region");
        assertThat(regions).allMatch(r -> r.equals("Amhara"));

        MvcResult combinedResult = mockMvc.perform(get("/api/v1/destinations")
                        .param("region", "Amhara")
                        .param("category", "heritage"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(4))
                .andReturn();

        List<String> categories = JsonPath.read(combinedResult.getResponse().getContentAsString(), "$.data.content[*].category");
        assertThat(categories).allMatch(c -> c.equals("Heritage"));
    }

    @Test
    void searchesCaseInsensitivelyAcrossNameSummaryAndRegion() throws Exception {
        // Matches name
        mockMvc.perform(get("/api/v1/destinations").param("q", "LALIBELA"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(1))
                .andExpect(jsonPath("$.data.content[0].slug").value("lalibela-rock-hewn-churches"));

        // Matches summary
        mockMvc.perform(get("/api/v1/destinations").param("q", "lucy"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(1))
                .andExpect(jsonPath("$.data.content[0].slug").value("national-museum-ethiopia"));

        // Matches region
        mockMvc.perform(get("/api/v1/destinations").param("q", "tigray"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(4));
    }

    @Test
    void sortsByAllowlistedFieldsAndRejectsInvalidSort() throws Exception {
        mockMvc.perform(get("/api/v1/destinations")
                        .param("sort", "code,asc")
                        .param("size", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.content[0].code").value("ETD-01"));

        mockMvc.perform(get("/api/v1/destinations")
                        .param("sort", "code,desc")
                        .param("size", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.content[0].code").value("ETD-53"));

        mockMvc.perform(get("/api/v1/destinations")
                        .param("sort", "description,asc"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));

        mockMvc.perform(get("/api/v1/destinations")
                        .param("sort", "name,sideways"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));
    }

    @Test
    void rejectsInvalidPaginationParameters() throws Exception {
        mockMvc.perform(get("/api/v1/destinations").param("page", "-1"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));

        mockMvc.perform(get("/api/v1/destinations").param("size", "0"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));

        mockMvc.perform(get("/api/v1/destinations").param("size", "51"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));

        mockMvc.perform(get("/api/v1/destinations").param("size", "abc"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));
    }

    @Test
    void exposesOpenApiSpecAndProtectsNonGetRequests() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paths['/api/v1/destinations'].get").exists())
                .andExpect(jsonPath("$.paths['/api/v1/destinations/{idOrSlug}'].get").exists());

        mockMvc.perform(post("/api/v1/destinations"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void fetchesDestinationDetailsByUuidAndSlug() throws Exception {
        String lalibelaId = "00000000-0000-0000-0001-000000000010";
        String lalibelaSlug = "lalibela-rock-hewn-churches";

        mockMvc.perform(get("/api/v1/destinations/{idOrSlug}", lalibelaId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.id").value(lalibelaId))
                .andExpect(jsonPath("$.data.code").value("ETD-10"))
                .andExpect(jsonPath("$.data.slug").value(lalibelaSlug))
                .andExpect(jsonPath("$.data.name").value("Lalibela Rock-Hewn Churches"))
                .andExpect(jsonPath("$.data.description").isNotEmpty())
                .andExpect(jsonPath("$.data.highlights.length()").value(3))
                .andExpect(jsonPath("$.data.bestTimeToVisit").value("October to March"))
                .andExpect(jsonPath("$.data.featured").value(true));

        mockMvc.perform(get("/api/v1/destinations/{idOrSlug}", lalibelaSlug))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(lalibelaId))
                .andExpect(jsonPath("$.data.slug").value(lalibelaSlug));

        mockMvc.perform(get("/api/v1/destinations/{idOrSlug}", "LALIBELA-ROCK-HEWN-CHURCHES"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(lalibelaId));
    }

    @Test
    void returnsNotFoundForUnknownDestinationUuidOrSlug() throws Exception {
        mockMvc.perform(get("/api/v1/destinations/{idOrSlug}", "00000000-0000-0000-0099-000000000999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));

        mockMvc.perform(get("/api/v1/destinations/{idOrSlug}", "non-existent-destination-slug"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));
    }
}
