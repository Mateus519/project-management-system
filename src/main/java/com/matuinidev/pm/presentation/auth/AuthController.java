package com.matuinidev.pm.presentation.auth;

import com.matuinidev.pm.domain.ConflictException;
import com.matuinidev.pm.infrastructure.persistence.jpa.UserJpaEntity;
import com.matuinidev.pm.infrastructure.persistence.repo.UserJpaRepository;
import com.matuinidev.pm.infrastructure.security.JwtService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserJpaRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthController(UserJpaRepository userRepo, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
        if (userRepo.existsByEmail(request.email())) throw new ConflictException("Email already registered");
        if (userRepo.existsByUsername(request.username())) throw new ConflictException("Username already registered");

        var userId = UUID.randomUUID();
        var hash = passwordEncoder.encode(request.password());
        userRepo.save(new UserJpaEntity(userId, request.username(), request.email(), hash));

        return ResponseEntity.ok(new RegisterResponse(userId));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        var user = userRepo.findByEmail(request.email())
                .orElseThrow(() -> new com.matuinidev.pm.domain.NotFoundException("User not found"));

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            return ResponseEntity.status(401).body(new ErrorResponse("Invalid credentials"));
        }

        String token = jwtService.generateToken(user.getId(), user.getEmail());
        return ResponseEntity.ok(new TokenResponse(token));
    }

    public record RegisterRequest(
            @NotBlank @Size(min = 3, max = 80) String username,
            @NotBlank @Email String email,
            @NotBlank @Size(min = 6, max = 120) String password
    ) {}

    public record LoginRequest(
            @NotBlank @Email String email,
            @NotBlank String password
    ) {}

    public record TokenResponse(String accessToken) {}
    public record RegisterResponse(UUID id) {}
    public record ErrorResponse(String message) {}
}
