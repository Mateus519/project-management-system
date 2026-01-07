package com.matuinidev.pm.application.service;

import com.matuinidev.pm.application.port.in.CompleteTaskUseCase;
import com.matuinidev.pm.application.port.out.AuditLogPort;
import com.matuinidev.pm.application.port.out.CurrentUserPort;
import com.matuinidev.pm.application.port.out.NotificationPort;
import com.matuinidev.pm.application.port.out.ProjectRepositoryPort;
import com.matuinidev.pm.application.port.out.TaskRepositoryPort;
import com.matuinidev.pm.domain.ForbiddenException;
import com.matuinidev.pm.domain.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class CompleteTaskService implements CompleteTaskUseCase {

    private final TaskRepositoryPort taskRepository;
    private final ProjectRepositoryPort projectRepository;
    private final CurrentUserPort currentUser;
    private final AuditLogPort auditLog;
    private final NotificationPort notification;

    public CompleteTaskService(TaskRepositoryPort taskRepository,
                               ProjectRepositoryPort projectRepository,
                               CurrentUserPort currentUser,
                               AuditLogPort auditLog,
                               NotificationPort notification) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.currentUser = currentUser;
        this.auditLog = auditLog;
        this.notification = notification;
    }

    @Override
    @Transactional
    public void complete(UUID taskId) {
        var task = taskRepository.findById(taskId)
                .orElseThrow(() -> new NotFoundException("Task not found"));

        var project = projectRepository.findById(task.getProjectId())
                .orElseThrow(() -> new NotFoundException("Project not found for task"));

        var uid = currentUser.getCurrentUserId();
        if (!project.getOwnerId().equals(uid)) {
            throw new ForbiddenException("You are not the owner of this project");
        }

        task.complete();
        taskRepository.save(task);

        auditLog.register("TASK_COMPLETED", taskId);
        notification.notify("Task completed: " + task.getTitle());
    }
}
