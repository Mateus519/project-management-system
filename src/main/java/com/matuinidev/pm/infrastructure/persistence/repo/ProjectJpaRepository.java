package com.matuinidev.pm.infrastructure.persistence.repo;

import com.matuinidev.pm.infrastructure.persistence.jpa.ProjectJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProjectJpaRepository extends JpaRepository<ProjectJpaEntity, UUID> {
    Optional<ProjectJpaEntity> findByIdAndDeletedFalse(UUID id);
    List<ProjectJpaEntity> findAllByOwnerIdAndDeletedFalse(UUID ownerId);
}
