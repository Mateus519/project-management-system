package com.matuinidev.pm.application.port.in;

import com.matuinidev.pm.application.dto.ProjectView;

import java.util.List;

public interface ListProjectsUseCase {
    List<ProjectView> listMine();
}
