package com.matuinidev.pm.infrastructure.persistence.repo;

import com.matuinidev.pm.infrastructure.persistence.jpa.TaskJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TaskJpaRepository extends JpaRepository<TaskJpaEntity, UUID> {
    Optional<TaskJpaEntity> findByIdAndDeletedFalse(UUID id);
    List<TaskJpaEntity> findAllByProjectIdAndDeletedFalse(UUID projectId);

    @Query("select count(t) from TaskJpaEntity t where t.projectId = :projectId and t.deleted = false")
    long countActiveByProjectId(UUID projectId);
}
