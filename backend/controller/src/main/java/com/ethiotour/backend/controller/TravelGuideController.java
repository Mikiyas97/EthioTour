package com.ethiotour.backend.controller;

import com.ethiotour.backend.dto.request.TravelGuideAskRequest;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.TravelGuideAskResponse;
import com.ethiotour.backend.dto.response.TravelGuideSectionResponse;
import com.ethiotour.backend.service.TravelGuideAiClient.ChatTurn;
import com.ethiotour.backend.service.TravelGuideService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Public endpoints for Ethiopia travel guide reference sections and Gemini-powered Selam AI assistant.
 */
@RestController
@RequestMapping("/api/v1/travel-guide")
@Tag(name = "Travel Guide", description = "Reference travel guide sections and Gemini-powered travel companion")
public class TravelGuideController {

    private final TravelGuideService travelGuideService;

    public TravelGuideController(TravelGuideService travelGuideService) {
        this.travelGuideService = travelGuideService;
    }

    @GetMapping
    @Operation(summary = "List reference travel guide sections")
    public ResponseEntity<ApiResponse<List<TravelGuideSectionResponse>>> listSections() {
        List<TravelGuideSectionResponse> sections = travelGuideService.listSections().stream()
                .map(TravelGuideSectionResponse::fromDomain)
                .toList();
        return ResponseEntity.ok(ApiResponse.ok(sections));
    }

    @PostMapping("/ask")
    @Operation(summary = "Ask the Gemini-powered Selam travel guide assistant")
    public ResponseEntity<ApiResponse<TravelGuideAskResponse>> askGuide(@Valid @RequestBody TravelGuideAskRequest req) {
        List<ChatTurn> history = req.history() == null ? List.of() : req.history().stream()
                .map(turn -> new ChatTurn(turn.role(), turn.text()))
                .toList();
        var reply = travelGuideService.askGuide(req.question(), history);
        return ResponseEntity.ok(ApiResponse.ok(TravelGuideAskResponse.fromReply(reply)));
    }
}
