package com.matuinidev.pm.infrastructure.security;

import java.util.UUID;

public record JwtPrincipal(UUID userId, String email) {}
