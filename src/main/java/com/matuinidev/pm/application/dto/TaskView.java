package com.matuinidev.pm.application.dto;

import java.util.UUID;

public record TaskView(UUID id, UUID projectId, String title, boolean completed) {}
