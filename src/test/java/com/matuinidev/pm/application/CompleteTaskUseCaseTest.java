package com.matuinidev.pm.application;

import com.matuinidev.pm.application.port.out.AuditLogPort;
import com.matuinidev.pm.application.port.out.CurrentUserPort;
import com.matuinidev.pm.application.port.out.NotificationPort;
import com.matuinidev.pm.application.port.out.ProjectRepositoryPort;
import com.matuinidev.pm.application.port.out.TaskRepositoryPort;
import com.matuinidev.pm.application.service.CompleteTaskService;
import com.matuinidev.pm.domain.ConflictException;
import com.matuinidev.pm.domain.project.Project;
import com.matuinidev.pm.domain.project.ProjectStatus;
import com.matuinidev.pm.domain.task.Task;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CompleteTaskUseCaseTest {

    private TaskRepositoryPort taskRepository;
    private ProjectRepositoryPort projectRepository;
    private CurrentUserPort currentUser;
    private AuditLogPort auditLog;
    private NotificationPort notification;

    private CompleteTaskService service;

    @BeforeEach
    void setup() {
        taskRepository = mock(TaskRepositoryPort.class);
        projectRepository = mock(ProjectRepositoryPort.class);
        currentUser = mock(CurrentUserPort.class);
        auditLog = mock(AuditLogPort.class);
        notification = mock(NotificationPort.class);

        service = new CompleteTaskService(taskRepository, projectRepository, currentUser, auditLog, notification);
    }

    @Test
    void CompleteTask_AlreadyCompleted_ShouldFail() {
        UUID uid = UUID.randomUUID();
        UUID pid = UUID.randomUUID();
        UUID tid = UUID.randomUUID();

        var project = new Project(pid, uid, "P1", ProjectStatus.ACTIVE, false);
        var task = new Task(tid, pid, "T1", true, false);

        when(taskRepository.findById(tid)).thenReturn(Optional.of(task));
        when(projectRepository.findById(pid)).thenReturn(Optional.of(project));
        when(currentUser.getCurrentUserId()).thenReturn(uid);

        assertThrows(ConflictException.class, () -> service.complete(tid));
        verify(taskRepository, never()).save(any());
        verify(auditLog, never()).register(any(), any());
        verify(notification, never()).notify(any());
    }

    @Test
    void CompleteTask_ShouldGenerateAuditAndNotification() {
        UUID uid = UUID.randomUUID();
        UUID pid = UUID.randomUUID();
        UUID tid = UUID.randomUUID();

        var project = new Project(pid, uid, "P1", ProjectStatus.ACTIVE, false);
        var task = new Task(tid, pid, "T1", false, false);

        when(taskRepository.findById(tid)).thenReturn(Optional.of(task));
        when(projectRepository.findById(pid)).thenReturn(Optional.of(project));
        when(currentUser.getCurrentUserId()).thenReturn(uid);

        service.complete(tid);

        verify(taskRepository).save(task);
        verify(auditLog).register(eq("TASK_COMPLETED"), eq(tid));
        verify(notification).notify(contains("Task completed"));
        assertTrue(task.isCompleted());
    }
}
