package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.model.LoginRequest;
import edu.fscj.cop3024c.seniorhelper.model.LoginResponse;
import edu.fscj.cop3024c.seniorhelper.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.Map;
import java.util.Optional;
import edu.fscj.cop3024c.seniorhelper.entities.User;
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

    // old login
//    @PostMapping("/login")
//    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest req) {
//        return ResponseEntity.ok(authService.login(req));
//    }

    // new login with Logging added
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

    // old logout
//    @PostMapping("/logout")
//    public ResponseEntity<Map<String, String>> logout(
//            @RequestHeader(name = AUTH_HEADER, required = true) String token) {
//        if (token == null || token.isBlank()) {
//            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Missing X-AUTH-TOKEN header");
//        }
//        Optional<User> maybeUser = authService.findUserByToken(token);
//        if (maybeUser.isEmpty()) {
//            // Token not found or expired → not a successful logout
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
//                    .body(Map.of("message", "Invalid or expired token"));
//        }
//        String username = maybeUser.get().getUsername();
//        authService.logout(token); // invalidate
//        return ResponseEntity.ok(Map.of("message", username + " logged out successfully"));
//    }

    //new logout with logging added
    @PostMapping("/logout")
    public ResponseEntity<Map<String, String>> logout(
            @RequestHeader(name = AUTH_HEADER, required = true) String token) {
        Profiler profiler = new Profiler("logout");
        profiler.start("authService.logout");
        try {
            if (token == null || token.isBlank()) {
                logger.warn("Logout attempt with missing or blank token");
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Missing X-AUTH-TOKEN header");
            }
            Optional<User> maybeUser = authService.findUserByToken(token);
            if (maybeUser.isEmpty()) {
                logger.warn("Logout failed — invalid or expired token");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(Map.of("message", "Invalid or expired token"));
            }
            String username = maybeUser.get().getUsername();
            authService.logout(token);
            logger.info("User logged out successfully: {}", username);
            return ResponseEntity.ok(Map.of("message", username + " logged out successfully"));
        } catch (Exception e) {
            logger.error("Error during logout: {}", e.getMessage());
            throw e;
        } finally {
            TimeInstrument ti = profiler.stop();
            ti.print();
        }
    }
}