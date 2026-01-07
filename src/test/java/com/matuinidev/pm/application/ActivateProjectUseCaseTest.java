package com.matuinidev.pm.application;

import com.matuinidev.pm.application.port.out.AuditLogPort;
import com.matuinidev.pm.application.port.out.CurrentUserPort;
import com.matuinidev.pm.application.port.out.NotificationPort;
import com.matuinidev.pm.application.port.out.ProjectRepositoryPort;
import com.matuinidev.pm.application.port.out.TaskRepositoryPort;
import com.matuinidev.pm.application.service.ActivateProjectService;
import com.matuinidev.pm.domain.ConflictException;
import com.matuinidev.pm.domain.ForbiddenException;
import com.matuinidev.pm.domain.project.Project;
import com.matuinidev.pm.domain.project.ProjectStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ActivateProjectUseCaseTest {

    private ProjectRepositoryPort projectRepository;
    private TaskRepositoryPort taskRepository;
    private CurrentUserPort currentUser;
    private AuditLogPort auditLog;
    private NotificationPort notification;

    private ActivateProjectService service;

    @BeforeEach
    void setup() {
        projectRepository = mock(ProjectRepositoryPort.class);
        taskRepository = mock(TaskRepositoryPort.class);
        currentUser = mock(CurrentUserPort.class);
        auditLog = mock(AuditLogPort.class);
        notification = mock(NotificationPort.class);

        service = new ActivateProjectService(projectRepository, taskRepository, currentUser, auditLog, notification);
    }

    @Test
    void ActivateProject_WithTasks_ShouldSucceed() {
        UUID uid = UUID.randomUUID();
        UUID pid = UUID.randomUUID();
        var project = new Project(pid, uid, "P1", ProjectStatus.DRAFT, false);

        when(projectRepository.findById(pid)).thenReturn(Optional.of(project));
        when(currentUser.getCurrentUserId()).thenReturn(uid);
        when(taskRepository.countActiveTasksByProjectId(pid)).thenReturn(1L);

        service.activate(pid);

        verify(projectRepository).save(project);
        verify(auditLog).register(eq("PROJECT_ACTIVATED"), eq(pid));
        verify(notification).notify(contains("Project activated"));
        assertEquals(ProjectStatus.ACTIVE, project.getStatus());
    }

    @Test
    void ActivateProject_WithoutTasks_ShouldFail() {
        UUID uid = UUID.randomUUID();
        UUID pid = UUID.randomUUID();
        var project = new Project(pid, uid, "P1", ProjectStatus.DRAFT, false);

        when(projectRepository.findById(pid)).thenReturn(Optional.of(project));
        when(currentUser.getCurrentUserId()).thenReturn(uid);
        when(taskRepository.countActiveTasksByProjectId(pid)).thenReturn(0L);

        assertThrows(ConflictException.class, () -> service.activate(pid));
        verify(projectRepository, never()).save(any());
        verify(auditLog, never()).register(any(), any());
        verify(notification, never()).notify(any());
    }

    @Test
    void ActivateProject_ByNonOwner_ShouldFail() {
        UUID owner = UUID.randomUUID();
        UUID attacker = UUID.randomUUID();
        UUID pid = UUID.randomUUID();
        var project = new Project(pid, owner, "P1", ProjectStatus.DRAFT, false);

        when(projectRepository.findById(pid)).thenReturn(Optional.of(project));
        when(currentUser.getCurrentUserId()).thenReturn(attacker);

        assertThrows(ForbiddenException.class, () -> service.activate(pid));
        verify(projectRepository, never()).save(any());
        verify(auditLog, never()).register(any(), any());
        verify(notification, never()).notify(any());
    }
}
