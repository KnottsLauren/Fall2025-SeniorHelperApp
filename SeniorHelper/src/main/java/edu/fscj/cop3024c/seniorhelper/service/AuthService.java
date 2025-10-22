/*package edu.fscj.cop3024c.seniorhelper.service;

import edu.fscj.cop3024c.seniorhelper.entities.User;
import edu.fscj.cop3024c.seniorhelper.error.NotFoundException;
import edu.fscj.cop3024c.seniorhelper.model.LoginRequest;
import edu.fscj.cop3024c.seniorhelper.model.LoginResponse;
import edu.fscj.cop3024c.seniorhelper.model.UserDto;
import edu.fscj.cop3024c.seniorhelper.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.*;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    // In-memory token store: token -> username
    private final Map<String, String> tokens = new HashMap<>();

    // Basic CRUD passthroughs
    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User findById(Integer id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(id));
    }

    public User save(User user) {
        return userRepository.save(user);
    }

    public void deleteById(Integer id) {
        userRepository.deleteById(id);
    }

    // Registration (with auto-login)
    @Transactional
    public LoginResponse register(LoginRequest req) {
        if (userRepository.findByUsername(req.getUsername()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already exists");
        }

        User u = new User();
        u.setUsername(req.getUsername());
        u.setPassword(req.getPassword());
        u = userRepository.save(u);

        // Token issuance
        String token = UUID.randomUUID().toString();
        tokens.put(token, u.getUsername());
        Instant exp = Instant.now().plus(60, ChronoUnit.MINUTES);

        UserDto safeUser = new UserDto(u.getId(), u.getUsername(), u.getRole());
        return new LoginResponse(token, exp, safeUser);
    }

    // Login / Me / Logout
    @Transactional
    public LoginResponse login(LoginRequest req) {
        User user = userRepository.findByUsername(req.getUsername())
                .orElseThrow(() -> new NotFoundException("User not found"));

        if (!Objects.equals(user.getPassword(), req.getPassword())) {
            throw new SecurityException("Invalid credentials");
        }

        String token = UUID.randomUUID().toString();
        tokens.put(token, user.getUsername());
        Instant exp = Instant.now().plus(60, ChronoUnit.MINUTES);

        UserDto safeUser = new UserDto(user.getId(), user.getUsername(), user.getRole());
        return new LoginResponse(token, exp, safeUser);
    }

    public User me(String token) {
        if (token == null || !tokens.containsKey(token)) {
            throw new SecurityException("Invalid or missing token");
        }
        String username = tokens.get(token);
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("User not found"));
    }

    public void logout(String token) {
        if (token != null) tokens.remove(token);
    }

    // Seed demo users for testing
    @Transactional
    public void seedUsers() {
        if (userRepository.findByUsername("caregiver1").isEmpty()) {
            User caregiver = new User();
            caregiver.setUsername("caregiver1");
            caregiver.setPassword("password123");
            caregiver.setRole("CAREGIVER");
            userRepository.save(caregiver);
        }

        if (userRepository.findByUsername("senior1").isEmpty()) {
            User senior = new User();
            senior.setUsername("senior1");
            senior.setPassword("letmein");
            senior.setRole("SENIOR");
            userRepository.save(senior);
        }

        if (userRepository.findByUsername("senior2").isEmpty()) {
            User senior2 = new User();
            senior2.setUsername("senior2");
            senior2.setPassword("letmein");
            senior2.setRole("SENIOR");
            userRepository.save(senior2);
        }
    }
}*/