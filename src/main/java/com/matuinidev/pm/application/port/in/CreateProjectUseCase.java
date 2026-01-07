package com.matuinidev.pm.application.port.in;

import java.util.UUID;

public interface CreateProjectUseCase {
    UUID create(CreateProjectCommand command);

    record CreateProjectCommand(String name) {}
}
