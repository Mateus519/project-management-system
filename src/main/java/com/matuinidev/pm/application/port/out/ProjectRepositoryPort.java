package com.matuinidev.pm.application.port.out;

import com.matuinidev.pm.domain.project.Project;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProjectRepositoryPort {
    Project save(Project project);
    Optional<Project> findById(UUID id);
    List<Project> findAllByOwnerId(UUID ownerId);
}
