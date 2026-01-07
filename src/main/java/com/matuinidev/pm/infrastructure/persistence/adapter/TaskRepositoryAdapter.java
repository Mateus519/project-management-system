package com.matuinidev.pm.infrastructure.persistence.adapter;

import com.matuinidev.pm.application.port.out.TaskRepositoryPort;
import com.matuinidev.pm.domain.task.Task;
import com.matuinidev.pm.infrastructure.persistence.jpa.TaskJpaEntity;
import com.matuinidev.pm.infrastructure.persistence.repo.TaskJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class TaskRepositoryAdapter implements TaskRepositoryPort {

    private final TaskJpaRepository repo;

    public TaskRepositoryAdapter(TaskJpaRepository repo) {
        this.repo = repo;
    }

    @Override
    public Task save(Task task) {
        repo.save(toJpa(task));
        return task;
    }

    @Override
    public Optional<Task> findById(UUID id) {
        return repo.findByIdAndDeletedFalse(id).map(this::toDomain);
    }

    @Override
    public List<Task> findAllByProjectId(UUID projectId) {
        return repo.findAllByProjectIdAndDeletedFalse(projectId).stream().map(this::toDomain).toList();
    }

    @Override
    public long countActiveTasksByProjectId(UUID projectId) {
        return repo.countActiveByProjectId(projectId);
    }

    private TaskJpaEntity toJpa(Task t) {
        return new TaskJpaEntity(t.getId(), t.getProjectId(), t.getTitle(), t.isCompleted(), t.isDeleted());
    }

    private Task toDomain(TaskJpaEntity e) {
        return new Task(e.getId(), e.getProjectId(), e.getTitle(), e.isCompleted(), e.isDeleted());
    }
}
