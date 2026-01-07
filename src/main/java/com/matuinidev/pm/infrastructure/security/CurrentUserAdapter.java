package com.matuinidev.pm.infrastructure.security;

import com.matuinidev.pm.application.port.out.CurrentUserPort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class CurrentUserAdapter implements CurrentUserPort {

    @Override
    public UUID getCurrentUserId() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || auth.getPrincipal() == null) throw new IllegalStateException("No authenticated user");
        if (auth.getPrincipal() instanceof JwtPrincipal p) return p.userId();
        // Fallback: if principal is String, not expected
        throw new IllegalStateException("Invalid principal type: " + auth.getPrincipal().getClass());
    }
}
