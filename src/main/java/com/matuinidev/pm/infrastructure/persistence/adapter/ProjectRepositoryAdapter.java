package com.matuinidev.pm.infrastructure.persistence.adapter;

import com.matuinidev.pm.application.port.out.ProjectRepositoryPort;
import com.matuinidev.pm.domain.project.Project;
import com.matuinidev.pm.infrastructure.persistence.jpa.ProjectJpaEntity;
import com.matuinidev.pm.infrastructure.persistence.repo.ProjectJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class ProjectRepositoryAdapter implements ProjectRepositoryPort {

    private final ProjectJpaRepository repo;

    public ProjectRepositoryAdapter(ProjectJpaRepository repo) {
        this.repo = repo;
    }

    @Override
    public Project save(Project project) {
        repo.save(toJpa(project));
        return project;
    }

    @Override
    public Optional<Project> findById(UUID id) {
        return repo.findByIdAndDeletedFalse(id).map(this::toDomain);
    }

    @Override
    public List<Project> findAllByOwnerId(UUID ownerId) {
        return repo.findAllByOwnerIdAndDeletedFalse(ownerId).stream().map(this::toDomain).toList();
    }

    private ProjectJpaEntity toJpa(Project p) {
        return new ProjectJpaEntity(p.getId(), p.getOwnerId(), p.getName(), p.getStatus(), p.isDeleted());
    }

    private Project toDomain(ProjectJpaEntity e) {
        return new Project(e.getId(), e.getOwnerId(), e.getName(), e.getStatus(), e.isDeleted());
    }
}
