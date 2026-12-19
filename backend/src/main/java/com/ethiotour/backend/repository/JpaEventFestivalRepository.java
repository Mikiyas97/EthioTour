package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.model.EventFestival;
import com.ethiotour.backend.repository.entity.EventFestivalEntity;
import com.ethiotour.backend.repository.jpa.EventFestivalJpaRepository;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.UUID;

/**
 * JPA-backed implementation of {@link EventFestivalRepository} encapsulating dynamic Specification queries.
 */
@Repository
public class JpaEventFestivalRepository implements EventFestivalRepository {

    private final EventFestivalJpaRepository eventFestivalJpaRepository;

    public JpaEventFestivalRepository(EventFestivalJpaRepository eventFestivalJpaRepository) {
        this.eventFestivalJpaRepository = eventFestivalJpaRepository;
    }

    @Override
    public Page<EventFestival> search(String query, String region, String eventMonth, Pageable pageable) {
        Specification<EventFestivalEntity> spec = (root, criteriaQuery, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (query != null && !query.isBlank()) {
                String pattern = "%" + escapeLike(query.trim().toLowerCase(Locale.ROOT)) + "%";
                Predicate matchesName = cb.like(cb.lower(root.get("name")), pattern, '\\');
                Predicate matchesSummary = cb.like(cb.lower(root.get("summary")), pattern, '\\');
                Predicate matchesRegion = cb.like(cb.lower(root.get("region")), pattern, '\\');
                Predicate matchesLocation = cb.like(cb.lower(root.get("location")), pattern, '\\');
                predicates.add(cb.or(matchesName, matchesSummary, matchesRegion, matchesLocation));
            }

            if (region != null && !region.isBlank()) {
                predicates.add(cb.equal(cb.lower(root.get("region")), region.trim().toLowerCase(Locale.ROOT)));
            }

            if (eventMonth != null && !eventMonth.isBlank()) {
                predicates.add(cb.equal(cb.lower(root.get("eventMonth")), eventMonth.trim().toLowerCase(Locale.ROOT)));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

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

    private static String escapeLike(String value) {
        return value
                .replace("\\", "\\\\")
                .replace("%", "\\%")
                .replace("_", "\\_");
    }
}
