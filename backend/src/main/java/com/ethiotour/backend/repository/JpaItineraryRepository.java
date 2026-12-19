package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.model.Itinerary;
import com.ethiotour.backend.repository.entity.ItineraryEntity;
import com.ethiotour.backend.repository.jpa.ItineraryJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * JPA-backed implementation of {@link ItineraryRepository}.
 */
@Repository
public class JpaItineraryRepository implements ItineraryRepository {

    private final ItineraryJpaRepository itineraryJpaRepository;

    public JpaItineraryRepository(ItineraryJpaRepository itineraryJpaRepository) {
        this.itineraryJpaRepository = itineraryJpaRepository;
    }

    @Override
    public Itinerary save(Itinerary itinerary) {
        return itineraryJpaRepository.save(ItineraryEntity.fromDomain(itinerary)).toDomain();
    }

    @Override
    public Optional<Itinerary> findById(UUID id) {
        return itineraryJpaRepository.findById(id).map(ItineraryEntity::toDomain);
    }

    @Override
    public Optional<Itinerary> findByIdAndUserId(UUID id, UUID userId) {
        return itineraryJpaRepository.findByIdAndUserId(id, userId).map(ItineraryEntity::toDomain);
    }

    @Override
    public List<Itinerary> findAllByUserId(UUID userId) {
        return itineraryJpaRepository.findByUserIdOrderByCreatedAtDesc(userId).stream()
                .map(ItineraryEntity::toDomain)
                .toList();
    }

    @Override
    public Page<Itinerary> findByUserId(UUID userId, Pageable pageable) {
        return itineraryJpaRepository.findByUserId(userId, pageable).map(ItineraryEntity::toDomain);
    }

    @Override
    public boolean existsByIdAndUserId(UUID id, UUID userId) {
        return itineraryJpaRepository.existsByIdAndUserId(id, userId);
    }

    @Override
    public void deleteById(UUID id) {
        itineraryJpaRepository.deleteById(id);
    }
}
