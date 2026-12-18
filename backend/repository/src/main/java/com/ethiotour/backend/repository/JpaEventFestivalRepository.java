package com.ethiotour.backend.repository;

import com.ethiotour.backend.service.repository.EventFestivalRepository;
import com.ethiotour.backend.domain.model.EventFestival;
import com.ethiotour.backend.repository.entity.EventFestivalEntity;
import com.ethiotour.backend.repository.jpa.EventFestivalJpaRepository;
import com.ethiotour.backend.repository.specification.CatalogSpecifications;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/**
 * JPA-backed implementation of {@link EventFestivalRepository} using shared {@link CatalogSpecifications}.
 */
@Repository
public class JpaEventFestivalRepository implements EventFestivalRepository {

    private final EventFestivalJpaRepository eventFestivalJpaRepository;

    public JpaEventFestivalRepository(EventFestivalJpaRepository eventFestivalJpaRepository) {
        this.eventFestivalJpaRepository = eventFestivalJpaRepository;
    }

    @Override
    public Page<EventFestival> search(String query, String region, String eventMonth, Pageable pageable) {
        Specification<EventFestivalEntity> spec = CatalogSpecifications.combineAnd(
                CatalogSpecifications.searchText(query, "name", "summary", "region", "location"),
                CatalogSpecifications.equalIgnoreCase("region", region),
                CatalogSpecifications.equalIgnoreCase("eventMonth", eventMonth)
        );
        return eventFestivalJpaRepository.findAll(spec, pageable).map(EventFestivalEntity::toDomain);
    }

    @Override
    public Optional<EventFestival> findById(UUID id) {
        return eventFestivalJpaRepository.findById(id).map(EventFestivalEntity::toDomain);
    }

    @Override
    public Optional<EventFestival> findBySlug(String slug) {
        return eventFestivalJpaRepository.findBySlug(slug).map(EventFestivalEntity::toDomain);
    }

    @Override
    public boolean existsBySlug(String slug) {
        return eventFestivalJpaRepository.existsBySlug(slug);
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
