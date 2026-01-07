package com.matuinidev.pm.application.port.in;

import com.matuinidev.pm.application.dto.TaskView;

import java.util.List;
import java.util.UUID;

public interface ListTasksUseCase {
    List<TaskView> listByProject(UUID projectId);
}
