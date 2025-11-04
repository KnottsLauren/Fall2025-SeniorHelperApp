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

    // Login (with logging)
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

    // Logout (with logging)
    @PostMapping("/logout")
    public ResponseEntity<Map<String, String>> logout(
            @RequestHeader(name = AUTH_HEADER, required = false) String token) {
        Profiler profiler = new Profiler("logout");
        profiler.start("authService.logout");
        try {
            if (token == null || token.isBlank()) {
                logger.warn("Logout attempt with missing/blank token");
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Missing or blank X-AUTH-TOKEN header");
            }
            return authService.findUserByToken(token)
                    .map(user -> {
                        authService.logout(token);
                        logger.info("Logout successful for user: {}", user.getUsername());
                        return ResponseEntity.ok(
                                Map.of("message", user.getUsername() + " logged out successfully"));
                    })
                    .orElseThrow(() -> {
                        logger.warn("Logout failed — invalid or expired token");
                        return new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid or expired token");
                    });
        } catch (Exception e) {
            logger.error("Error during logout", e);
            throw e;
        } finally {
            TimeInstrument ti = profiler.stop();
            ti.print();
        }
    }
}