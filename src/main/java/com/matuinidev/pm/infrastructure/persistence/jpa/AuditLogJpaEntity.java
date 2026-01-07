package com.matuinidev.pm.infrastructure.persistence.jpa;

import jakarta.persistence.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "audit_logs")
public class AuditLogJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 80)
    private String action;

    @Column(name = "entity_id", nullable = false, columnDefinition = "BINARY(16)")
    private UUID entityId;

    @Column(nullable = false)
    private OffsetDateTime createdAt;

    protected AuditLogJpaEntity() {}

    public AuditLogJpaEntity(String action, UUID entityId) {
        this.action = action;
        this.entityId = entityId;
        this.createdAt = OffsetDateTime.now();
    }

    public Long getId() { return id; }
    public String getAction() { return action; }
    public UUID getEntityId() { return entityId; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
}
