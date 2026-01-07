package com.matuinidev.pm.domain.project;

import com.matuinidev.pm.domain.ConflictException;

import java.util.UUID;

public class Project {
    private final UUID id;
    private final UUID ownerId;
    private String name;
    private ProjectStatus status;
    private boolean deleted;

    public Project(UUID id, UUID ownerId, String name, ProjectStatus status, boolean deleted) {
        this.id = id;
        this.ownerId = ownerId;
        this.name = name;
        this.status = status;
        this.deleted = deleted;
    }

    public static Project newDraft(UUID ownerId, String name) {
        return new Project(UUID.randomUUID(), ownerId, name, ProjectStatus.DRAFT, false);
    }

    public void activate(boolean hasAtLeastOneActiveTask) {
        if (deleted) throw new ConflictException("Project is deleted");
        if (status == ProjectStatus.ACTIVE) return;
        if (!hasAtLeastOneActiveTask) throw new ConflictException("Project cannot be activated without at least one active task");
        this.status = ProjectStatus.ACTIVE;
    }

    public UUID getId() { return id; }
    public UUID getOwnerId() { return ownerId; }
    public String getName() { return name; }
    public ProjectStatus getStatus() { return status; }
    public boolean isDeleted() { return deleted; }

    public void softDelete() { this.deleted = true; }
}
