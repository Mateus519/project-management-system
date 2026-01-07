package com.matuinidev.pm.application.dto;

import com.matuinidev.pm.domain.project.ProjectStatus;

import java.util.UUID;

public record ProjectView(UUID id, String name, ProjectStatus status) {}
