package com.ethiotour.backend.repository.jpa;

import com.ethiotour.backend.repository.entity.EventFestivalEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;
import java.util.UUID;

public interface EventFestivalJpaRepository extends JpaRepository<EventFestivalEntity, UUID>, JpaSpecificationExecutor<EventFestivalEntity> {

    Optional<EventFestivalEntity> findBySlug(String slug);

    boolean existsBySlug(String slug);

    boolean existsBySlugAndIdNot(String slug, UUID id);
}
