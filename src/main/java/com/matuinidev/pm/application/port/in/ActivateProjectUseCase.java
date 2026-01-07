package com.matuinidev.pm.application.port.in;

import java.util.UUID;

public interface ActivateProjectUseCase {
    void activate(UUID projectId);
}
