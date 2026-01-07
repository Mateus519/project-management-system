package com.matuinidev.pm.application.service;

import com.matuinidev.pm.application.dto.TaskView;
import com.matuinidev.pm.application.port.in.ListTasksUseCase;
import com.matuinidev.pm.application.port.out.CurrentUserPort;
import com.matuinidev.pm.application.port.out.ProjectRepositoryPort;
import com.matuinidev.pm.application.port.out.TaskRepositoryPort;
import com.matuinidev.pm.domain.ForbiddenException;
import com.matuinidev.pm.domain.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class ListTasksService implements ListTasksUseCase {

    private final TaskRepositoryPort taskRepository;
    private final ProjectRepositoryPort projectRepository;
    private final CurrentUserPort currentUser;

    public ListTasksService(TaskRepositoryPort taskRepository,
                            ProjectRepositoryPort projectRepository,
                            CurrentUserPort currentUser) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.currentUser = currentUser;
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskView> listByProject(UUID projectId) {
        var project = projectRepository.findById(projectId)
                .orElseThrow(() -> new NotFoundException("Project not found"));

        var uid = currentUser.getCurrentUserId();
        if (!project.getOwnerId().equals(uid)) {
            throw new ForbiddenException("You are not the owner of this project");
        }

        return taskRepository.findAllByProjectId(projectId).stream()
                .map(t -> new TaskView(t.getId(), t.getProjectId(), t.getTitle(), t.isCompleted()))
                .toList();
    }
}
