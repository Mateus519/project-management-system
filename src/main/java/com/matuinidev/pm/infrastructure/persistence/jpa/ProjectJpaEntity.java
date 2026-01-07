package com.matuinidev.pm.infrastructure.persistence.jpa;

import com.matuinidev.pm.domain.project.ProjectStatus;
import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "projects")
public class ProjectJpaEntity {

    @Id
    @Column(columnDefinition = "BINARY(16)")
    private UUID id;

    @Column(name = "owner_id", nullable = false, columnDefinition = "BINARY(16)")
    private UUID ownerId;

    @Column(nullable = false, length = 180)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 16)
    private ProjectStatus status;

    @Column(nullable = false)
    private boolean deleted;

    protected ProjectJpaEntity() {}

    public ProjectJpaEntity(UUID id, UUID ownerId, String name, ProjectStatus status, boolean deleted) {
        this.id = id;
        this.ownerId = ownerId;
        this.name = name;
        this.status = status;
        this.deleted = deleted;
    }

    public UUID getId() { return id; }
    public UUID getOwnerId() { return ownerId; }
    public String getName() { return name; }
    public ProjectStatus getStatus() { return status; }
    public boolean isDeleted() { return deleted; }

    public void setName(String name) { this.name = name; }
    public void setStatus(ProjectStatus status) { this.status = status; }
    public void setDeleted(boolean deleted) { this.deleted = deleted; }
}
