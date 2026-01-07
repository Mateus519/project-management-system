package com.matuinidev.pm.presentation.task;

import com.matuinidev.pm.application.dto.TaskView;
import com.matuinidev.pm.application.port.in.CompleteTaskUseCase;
import com.matuinidev.pm.application.port.in.CreateTaskUseCase;
import com.matuinidev.pm.application.port.in.ListTasksUseCase;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
public class TaskController {

    private final CreateTaskUseCase createTask;
    private final CompleteTaskUseCase completeTask;
    private final ListTasksUseCase listTasks;

    public TaskController(CreateTaskUseCase createTask,
                          CompleteTaskUseCase completeTask,
                          ListTasksUseCase listTasks) {
        this.createTask = createTask;
        this.completeTask = completeTask;
        this.listTasks = listTasks;
    }

    @PostMapping("/api/projects/{projectId}/tasks")
    public ResponseEntity<?> create(@PathVariable UUID projectId, @Valid @RequestBody CreateTaskRequest request) {
        UUID id = createTask.create(projectId, new CreateTaskUseCase.CreateTaskCommand(request.title()));
        return ResponseEntity.ok(new IdResponse(id));
    }

    @GetMapping("/api/projects/{projectId}/tasks")
    public List<TaskView> listByProject(@PathVariable UUID projectId) {
        return listTasks.listByProject(projectId);
    }

    @PatchMapping("/api/tasks/{id}/complete")
    public ResponseEntity<?> complete(@PathVariable UUID id) {
        completeTask.complete(id);
        return ResponseEntity.ok().build();
    }

    public record CreateTaskRequest(
            @NotBlank @Size(min = 1, max = 220) String title
    ) {}

    public record IdResponse(UUID id) {}
}
