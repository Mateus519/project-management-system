package com.matuinidev.pm.domain.task;

import com.matuinidev.pm.domain.ConflictException;

import java.util.UUID;

public class Task {
    private final UUID id;
    private final UUID projectId;
    private String title;
    private boolean completed;
    private boolean deleted;

    public Task(UUID id, UUID projectId, String title, boolean completed, boolean deleted) {
        this.id = id;
        this.projectId = projectId;
        this.title = title;
        this.completed = completed;
        this.deleted = deleted;
    }

    public static Task newTask(UUID projectId, String title) {
        return new Task(UUID.randomUUID(), projectId, title, false, false);
    }

    public void complete() {
        if (deleted) throw new ConflictException("Task is deleted");
        if (completed) throw new ConflictException("Task is already completed");
        this.completed = true;
    }

    public UUID getId() { return id; }
    public UUID getProjectId() { return projectId; }
    public String getTitle() { return title; }
    public boolean isCompleted() { return completed; }
    public boolean isDeleted() { return deleted; }

    public void softDelete() { this.deleted = true; }
}
