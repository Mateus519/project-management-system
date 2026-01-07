package com.matuinidev.pm.presentation.project;

import com.matuinidev.pm.application.dto.ProjectView;
import com.matuinidev.pm.application.port.in.ActivateProjectUseCase;
import com.matuinidev.pm.application.port.in.CreateProjectUseCase;
import com.matuinidev.pm.application.port.in.ListProjectsUseCase;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final CreateProjectUseCase createProject;
    private final ListProjectsUseCase listProjects;
    private final ActivateProjectUseCase activateProject;

    public ProjectController(CreateProjectUseCase createProject,
                             ListProjectsUseCase listProjects,
                             ActivateProjectUseCase activateProject) {
        this.createProject = createProject;
        this.listProjects = listProjects;
        this.activateProject = activateProject;
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody CreateProjectRequest request) {
        UUID id = createProject.create(new CreateProjectUseCase.CreateProjectCommand(request.name()));
        return ResponseEntity.ok(new IdResponse(id));
    }

    @GetMapping
    public List<ProjectView> listMine() {
        return listProjects.listMine();
    }

    @PatchMapping("/{id}/activate")
    public ResponseEntity<?> activate(@PathVariable UUID id) {
        activateProject.activate(id);
        return ResponseEntity.ok().build();
    }

    public record CreateProjectRequest(
            @NotBlank @Size(min = 3, max = 180) String name
    ) {}

    public record IdResponse(UUID id) {}
}
