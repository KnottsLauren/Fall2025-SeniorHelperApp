package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.model.LoginRequest;
import edu.fscj.cop3024c.seniorhelper.model.LoginResponse;
import edu.fscj.cop3024c.seniorhelper.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.Map;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.profiler.Profiler;
import org.slf4j.profiler.TimeInstrument;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private static final String AUTH_HEADER = "X-AUTH-TOKEN";
    private final AuthService authService;
    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // Login
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest req) {
        final String username = req.getUsername(); // dont log passwords
        Profiler profiler = new Profiler("login");
        profiler.start("authService.login");
        try {
            LoginResponse resp = authService.login(req);
            logger.info("Login successful for user: {}", username);
            return ResponseEntity.ok(resp);
        } catch (Exception e) {
            logger.error("Login failed for user: {} - {}", username, e.getMessage());
            throw e;
        } finally {
            TimeInstrument ti = profiler.stop();
            ti.print();
        }
    }

    // Logout
    @PostMapping("/logout")
    public ResponseEntity<Map<String, String>> logout(jakarta.servlet.http.HttpServletRequest req) {
        Profiler profiler = new Profiler("logout");
        profiler.start("authService.logout");
        try {
            var auth = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
            if (auth == null || !auth.isAuthenticated()) {
                throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.UNAUTHORIZED, "Authentication required");
            }

            var principal = auth.getPrincipal();
            if (!(principal instanceof edu.fscj.cop3024c.seniorhelper.entities.User user)) {
                throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.UNAUTHORIZED, "Authentication required");
            }

            String authorization = req.getHeader("Authorization"); // Swagger sends this globally
            if (authorization == null || !authorization.startsWith("Bearer ")) {
                throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.BAD_REQUEST, "Missing or invalid Authorization header");
            }

            String token = authorization.substring(7).trim();
            authService.logout(token); // revoke just this token
            org.springframework.security.core.context.SecurityContextHolder.clearContext();
            return ResponseEntity.ok(java.util.Map.of("message", user.getUsername() + " logged out successfully"));

        } finally {
            org.slf4j.profiler.TimeInstrument ti = new org.slf4j.profiler.Profiler("logout").stop();
            ti.print();
        }
    }
}