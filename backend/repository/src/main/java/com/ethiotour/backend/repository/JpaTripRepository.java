package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.model.Trip;
import com.ethiotour.backend.repository.entity.TripEntity;
import com.ethiotour.backend.repository.jpa.TripJpaRepository;
import com.ethiotour.backend.service.repository.TripRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class JpaTripRepository implements TripRepository {

    private final TripJpaRepository tripJpaRepository;

    public JpaTripRepository(TripJpaRepository tripJpaRepository) {
        this.tripJpaRepository = tripJpaRepository;
    }

    @Override
    public Trip save(Trip trip) {
        return tripJpaRepository.save(TripEntity.fromDomain(trip)).toDomain();
    }

    @Override
    public Optional<Trip> findById(UUID id) {
        return tripJpaRepository.findById(id).map(TripEntity::toDomain);
    }

    @Override
    public List<Trip> findByUserId(UUID userId) {
        return tripJpaRepository.findByUserIdOrderByCreatedAtDesc(userId).stream()
                .map(TripEntity::toDomain)
                .toList();
    }

    @Override
    public void deleteById(UUID id) {
        tripJpaRepository.deleteById(id);
    }
}
