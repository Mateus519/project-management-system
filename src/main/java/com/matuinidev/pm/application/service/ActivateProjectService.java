package com.matuinidev.pm.application.service;

import com.matuinidev.pm.application.port.in.ActivateProjectUseCase;
import com.matuinidev.pm.application.port.out.AuditLogPort;
import com.matuinidev.pm.application.port.out.CurrentUserPort;
import com.matuinidev.pm.application.port.out.ProjectRepositoryPort;
import com.matuinidev.pm.application.port.out.TaskRepositoryPort;
import com.matuinidev.pm.application.port.out.NotificationPort;
import com.matuinidev.pm.domain.ForbiddenException;
import com.matuinidev.pm.domain.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class ActivateProjectService implements ActivateProjectUseCase {

    private final ProjectRepositoryPort projectRepository;
    private final TaskRepositoryPort taskRepository;
    private final CurrentUserPort currentUser;
    private final AuditLogPort auditLog;
    private final NotificationPort notification;

    public ActivateProjectService(ProjectRepositoryPort projectRepository,
                                  TaskRepositoryPort taskRepository,
                                  CurrentUserPort currentUser,
                                  AuditLogPort auditLog,
                                  NotificationPort notification) {
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
        this.currentUser = currentUser;
        this.auditLog = auditLog;
        this.notification = notification;
    }

    @Override
    @Transactional
    public void activate(UUID projectId) {
        var project = projectRepository.findById(projectId)
                .orElseThrow(() -> new NotFoundException("Project not found"));

        var uid = currentUser.getCurrentUserId();
        if (!project.getOwnerId().equals(uid)) {
            throw new ForbiddenException("You are not the owner of this project");
        }

        var hasTasks = taskRepository.countActiveTasksByProjectId(projectId) > 0;
        project.activate(hasTasks);

        projectRepository.save(project);

        auditLog.register("PROJECT_ACTIVATED", projectId);
        notification.notify("Project activated: " + project.getName());
    }
}
