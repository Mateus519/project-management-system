package com.matuinidev.pm.infrastructure.audit;

import com.matuinidev.pm.application.port.out.AuditLogPort;
import com.matuinidev.pm.infrastructure.persistence.jpa.AuditLogJpaEntity;
import com.matuinidev.pm.infrastructure.persistence.repo.AuditLogJpaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class AuditLogAdapter implements AuditLogPort {

    private static final Logger log = LoggerFactory.getLogger(AuditLogAdapter.class);

    private final AuditLogJpaRepository repo;

    public AuditLogAdapter(AuditLogJpaRepository repo) {
        this.repo = repo;
    }

    @Override
    public void register(String action, UUID entityId) {
        repo.save(new AuditLogJpaEntity(action, entityId));
        log.info("[AUDIT] action={} entityId={}", action, entityId);
    }
}
