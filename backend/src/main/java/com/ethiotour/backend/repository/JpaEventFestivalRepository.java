package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.model.EventFestival;
import com.ethiotour.backend.repository.entity.EventFestivalEntity;
import com.ethiotour.backend.repository.jpa.EventFestivalJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/**
 * JPA-backed implementation of {@link EventFestivalRepository}.
 */
@Repository
public class JpaEventFestivalRepository implements EventFestivalRepository {

    private final EventFestivalJpaRepository eventFestivalJpaRepository;

    public JpaEventFestivalRepository(EventFestivalJpaRepository eventFestivalJpaRepository) {
        this.eventFestivalJpaRepository = eventFestivalJpaRepository;
    }

    @Override
    public Optional<EventFestival> findById(UUID id) {
        return eventFestivalJpaRepository.findById(id).map(EventFestivalEntity::toDomain);
    }

    @Override
    public boolean existsBySlug(String slug) {
        return eventFestivalJpaRepository.existsBySlug(slug);
    }

    @Override
    public boolean existsBySlugAndIdNot(String slug, UUID id) {
        return eventFestivalJpaRepository.existsBySlugAndIdNot(slug, id);
    }

    @Override
    public EventFestival save(EventFestival event) {
        return eventFestivalJpaRepository.save(EventFestivalEntity.fromDomain(event)).toDomain();
    }

    @Override
    public void deleteById(UUID id) {
        eventFestivalJpaRepository.deleteById(id);
    }
}
