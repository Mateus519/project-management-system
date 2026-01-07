package com.matuinidev.pm.application.service;

import com.matuinidev.pm.application.port.in.CreateProjectUseCase;
import com.matuinidev.pm.application.port.out.CurrentUserPort;
import com.matuinidev.pm.application.port.out.ProjectRepositoryPort;
import com.matuinidev.pm.domain.project.Project;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class CreateProjectService implements CreateProjectUseCase {

    private final ProjectRepositoryPort projectRepository;
    private final CurrentUserPort currentUser;

    public CreateProjectService(ProjectRepositoryPort projectRepository, CurrentUserPort currentUser) {
        this.projectRepository = projectRepository;
        this.currentUser = currentUser;
    }

    @Override
    @Transactional
    public UUID create(CreateProjectCommand command) {
        var ownerId = currentUser.getCurrentUserId();
        var project = Project.newDraft(ownerId, command.name());
        projectRepository.save(project);
        return project.getId();
    }
}
