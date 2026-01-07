package com.matuinidev.pm.application.service;

import com.matuinidev.pm.application.dto.ProjectView;
import com.matuinidev.pm.application.port.in.ListProjectsUseCase;
import com.matuinidev.pm.application.port.out.CurrentUserPort;
import com.matuinidev.pm.application.port.out.ProjectRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ListProjectsService implements ListProjectsUseCase {

    private final ProjectRepositoryPort projectRepository;
    private final CurrentUserPort currentUser;

    public ListProjectsService(ProjectRepositoryPort projectRepository, CurrentUserPort currentUser) {
        this.projectRepository = projectRepository;
        this.currentUser = currentUser;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProjectView> listMine() {
        var uid = currentUser.getCurrentUserId();
        return projectRepository.findAllByOwnerId(uid).stream()
                .map(p -> new ProjectView(p.getId(), p.getName(), p.getStatus()))
                .toList();
    }
}
