package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.Destination;
import com.ethiotour.backend.domain.model.Region;
import com.ethiotour.backend.domain.model.TourPackage;
import com.ethiotour.backend.domain.model.TravelGuideSection;
import com.ethiotour.backend.service.TravelGuideAiClient.AiGuideReply;
import com.ethiotour.backend.service.TravelGuideAiClient.ChatTurn;
import com.ethiotour.backend.service.repository.DestinationRepository;
import com.ethiotour.backend.service.repository.RegionRepository;
import com.ethiotour.backend.service.repository.TourPackageRepository;
import com.ethiotour.backend.service.repository.TravelGuideRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Coordinates Ethiopia travel guide sections and Gemini AI assistant responses grounded in live catalog data.
 */
@Service
public class TravelGuideService {

    private final TravelGuideRepository travelGuideRepository;
    private final DestinationRepository destinationRepository;
    private final RegionRepository regionRepository;
    private final TourPackageRepository tourPackageRepository;
    private final TravelGuideAiClient travelGuideAiClient;

    public TravelGuideService(
            TravelGuideRepository travelGuideRepository,
            DestinationRepository destinationRepository,
            RegionRepository regionRepository,
            TourPackageRepository tourPackageRepository,
            TravelGuideAiClient travelGuideAiClient
    ) {
        this.travelGuideRepository = travelGuideRepository;
        this.destinationRepository = destinationRepository;
        this.regionRepository = regionRepository;
        this.tourPackageRepository = tourPackageRepository;
        this.travelGuideAiClient = travelGuideAiClient;
    }

    @Transactional(readOnly = true)
    public List<TravelGuideSection> listSections() {
        return travelGuideRepository.findAllOrdered();
    }

    @Transactional(readOnly = true)
    public AiGuideReply askGuide(String question, List<ChatTurn> history) {
        if (question == null || question.isBlank()) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Question must not be blank");
        }
        List<ChatTurn> cleanHistory = history == null ? List.of() : history.stream()
                .filter(turn -> turn != null && turn.text() != null && !turn.text().isBlank())
                .toList();
        String context = buildGroundingContext();
        return travelGuideAiClient.askGuide(question.trim(), cleanHistory, context);
    }

    private String buildGroundingContext() {
        List<TravelGuideSection> sections = travelGuideRepository.findAllOrdered();
        List<Region> regions = regionRepository.findAll();
        List<Destination> destinations = destinationRepository.search(null, null, null, true, PageRequest.of(0, 30)).getContent();
        List<TourPackage> tours = tourPackageRepository.findAll(null, null, null, null, true, PageRequest.of(0, 15)).getContent();

        String guideText = sections.stream()
                .map(sec -> "- " + sec.title() + ": " + sec.summary() + " " + String.join("; ", sec.points()))
                .collect(Collectors.joining("\n"));
        String regionsText = regions.stream()
                .map(r -> r.name() + " (" + r.description() + ")")
                .collect(Collectors.joining("; "));
        String destText = destinations.stream()
                .map(d -> d.getName() + " [" + d.getRegion() + ", " + d.getCategory() + ", best: " + d.getBestTimeToVisit() + "]")
                .collect(Collectors.joining("; "));
        String tourText = tours.stream()
                .map(t -> t.name() + " (" + t.durationDays() + " days, " + t.effectivePricePerPersonEtb() + " ETB)")
                .collect(Collectors.joining("; "));

        return "TRAVEL GUIDE NOTES:\n" + guideText
                + "\n\nREGIONS:\n" + regionsText
                + "\n\nFEATURED & CATALOG DESTINATIONS:\n" + destText
                + "\n\nTOUR PACKAGES:\n" + tourText;
    }
}
