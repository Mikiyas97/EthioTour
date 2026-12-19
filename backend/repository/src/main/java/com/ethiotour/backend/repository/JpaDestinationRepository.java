package com.ethiotour.backend.repository;

import com.ethiotour.backend.service.repository.DestinationRepository;
import com.ethiotour.backend.domain.model.Destination;
import com.ethiotour.backend.repository.entity.DestinationEntity;
import com.ethiotour.backend.repository.jpa.DestinationJpaRepository;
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
 * JPA-backed implementation of {@link DestinationRepository} encapsulating dynamic Specification queries.
 */
@Repository
public class JpaDestinationRepository implements DestinationRepository {

    private final DestinationJpaRepository destinationJpaRepository;

    public JpaDestinationRepository(DestinationJpaRepository destinationJpaRepository) {
        this.destinationJpaRepository = destinationJpaRepository;
    }

    @Override
    public Page<Destination> search(String query, String region, String category, boolean publishedOnly, Pageable pageable) {
        Specification<DestinationEntity> spec = (root, criteriaQuery, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (publishedOnly) {
                predicates.add(cb.isTrue(root.get("published")));
            }

            if (query != null && !query.isBlank()) {
                String pattern = "%" + escapeLike(query.trim().toLowerCase(Locale.ROOT)) + "%";
                Predicate matchesName = cb.like(cb.lower(root.get("name")), pattern, '\\');
                Predicate matchesSummary = cb.like(cb.lower(root.get("summary")), pattern, '\\');
                Predicate matchesRegion = cb.like(cb.lower(root.get("region")), pattern, '\\');
                predicates.add(cb.or(matchesName, matchesSummary, matchesRegion));
            }

            if (region != null && !region.isBlank()) {
                predicates.add(cb.equal(cb.lower(root.get("region")), region.trim().toLowerCase(Locale.ROOT)));
            }

            if (category != null && !category.isBlank()) {
                predicates.add(cb.equal(cb.lower(root.get("category")), category.trim().toLowerCase(Locale.ROOT)));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        return destinationJpaRepository.findAll(spec, pageable).map(DestinationEntity::toDomain);
    }

    @Override
    public Optional<Destination> findById(UUID id) {
        return destinationJpaRepository.findById(id).map(DestinationEntity::toDomain);
    }

    @Override
    public Optional<Destination> findBySlug(String slug) {
        return destinationJpaRepository.findBySlug(slug).map(DestinationEntity::toDomain);
    }

    @Override
    public boolean existsBySlug(String slug) {
        return destinationJpaRepository.existsBySlug(slug);
    }

    @Override
    public boolean existsByCodeIgnoreCase(String code) {
        return destinationJpaRepository.existsByCodeIgnoreCase(code);
    }

    @Override
    public Destination save(Destination destination) {
        return destinationJpaRepository.save(DestinationEntity.fromDomain(destination)).toDomain();
    }

    @Override
    public void deleteById(UUID id) {
        destinationJpaRepository.deleteById(id);
    }

    @Override
    public long countAll() {
        return destinationJpaRepository.count();
    }

    private static String escapeLike(String value) {
        return value
                .replace("\\", "\\\\")
                .replace("%", "\\%")
                .replace("_", "\\_");
    }
}
