package com.matuinidev.pm.application.port.in;

import java.util.UUID;

public interface CompleteTaskUseCase {
    void complete(UUID taskId);
}
