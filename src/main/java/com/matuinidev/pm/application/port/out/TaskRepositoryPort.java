package com.matuinidev.pm.application.port.out;

import com.matuinidev.pm.domain.task.Task;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TaskRepositoryPort {
    Task save(Task task);
    Optional<Task> findById(UUID id);
    List<Task> findAllByProjectId(UUID projectId);
    long countActiveTasksByProjectId(UUID projectId);
}
