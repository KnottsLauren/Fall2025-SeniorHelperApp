package edu.fscj.cop3024c.seniorhelper.service;

import edu.fscj.cop3024c.seniorhelper.error.NotFoundException;
import edu.fscj.cop3024c.seniorhelper.model.LoginRequest;
import edu.fscj.cop3024c.seniorhelper.model.LoginResponse;
import edu.fscj.cop3024c.seniorhelper.model.UserDto;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.*;

@Service
public class AuthService {

    // In-memory "users". Key=username, value=password
    private final Map<String, String> users = new HashMap<>();

    // In-memory "profiles"
    private final Map<String, UserDto> profiles = new HashMap<>();

    // In-memory "tokens": token -> username
    private final Map<String, String> tokens = new HashMap<>();

    public AuthService() {
        users.put("caregiver1", "password123");
        users.put("senior1", "letmein");
        profiles.put("caregiver1", new UserDto("u-1001", "Care Giver", List.of("CAREGIVER")));
        profiles.put("senior1", new UserDto("u-2001", "Senior One", List.of("SENIOR")));
    }

    public LoginResponse login(LoginRequest req) {
        String expected = users.get(req.getUsername());
        if (expected == null) {
            throw new NotFoundException("User not found");
        }
        if (!Objects.equals(expected, req.getPassword())) {
            throw new SecurityException("Invalid credentials");
        }
        String token = UUID.randomUUID().toString();
        tokens.put(token, req.getUsername());

        Instant exp = Instant.now().plus(60, ChronoUnit.MINUTES);
        return new LoginResponse(token, exp, profiles.get(req.getUsername()));
    }

    public UserDto me(String token) {
        if (!StringUtils.hasText(token)) throw new SecurityException("Missing token");
        String username = tokens.get(token);
        if (username == null) throw new SecurityException("Invalid or expired token");
        return profiles.get(username);
    }

    public void logout(String token) {
        if (!StringUtils.hasText(token)) return;
        tokens.remove(token);
    }
}
