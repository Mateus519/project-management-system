package com.matuinidev.pm.infrastructure.persistence.repo;

import com.matuinidev.pm.infrastructure.persistence.jpa.AuditLogJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditLogJpaRepository extends JpaRepository<AuditLogJpaEntity, Long> {
}
