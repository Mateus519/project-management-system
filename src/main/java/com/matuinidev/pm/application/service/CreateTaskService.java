package com.matuinidev.pm.application.service;

import com.matuinidev.pm.application.port.in.CreateTaskUseCase;
import com.matuinidev.pm.application.port.out.CurrentUserPort;
import com.matuinidev.pm.application.port.out.ProjectRepositoryPort;
import com.matuinidev.pm.application.port.out.TaskRepositoryPort;
import com.matuinidev.pm.domain.ForbiddenException;
import com.matuinidev.pm.domain.NotFoundException;
import com.matuinidev.pm.domain.task.Task;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class CreateTaskService implements CreateTaskUseCase {

    private final ProjectRepositoryPort projectRepository;
    private final TaskRepositoryPort taskRepository;
    private final CurrentUserPort currentUser;

    public CreateTaskService(ProjectRepositoryPort projectRepository, TaskRepositoryPort taskRepository, CurrentUserPort currentUser) {
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
        this.currentUser = currentUser;
    }

    @Override
    @Transactional
    public UUID create(UUID projectId, CreateTaskCommand command) {
        var project = projectRepository.findById(projectId)
                .orElseThrow(() -> new NotFoundException("Project not found"));

        var uid = currentUser.getCurrentUserId();
        if (!project.getOwnerId().equals(uid)) {
            throw new ForbiddenException("You are not the owner of this project");
        }

        var task = Task.newTask(projectId, command.title());
        taskRepository.save(task);
        return task.getId();
    }
}
