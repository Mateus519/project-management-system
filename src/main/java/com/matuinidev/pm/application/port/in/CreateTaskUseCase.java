package com.matuinidev.pm.application.port.in;

import java.util.UUID;

public interface CreateTaskUseCase {
    UUID create(UUID projectId, CreateTaskCommand command);

    record CreateTaskCommand(String title) {}
}
