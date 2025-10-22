/*package edu.fscj.cop3024c.seniorhelper.service;

import edu.fscj.cop3024c.seniorhelper.entities.User;
import edu.fscj.cop3024c.seniorhelper.enums.Role;
import edu.fscj.cop3024c.seniorhelper.model.LoginRequest;
import edu.fscj.cop3024c.seniorhelper.model.LoginResponse;
import edu.fscj.cop3024c.seniorhelper.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;

@Service
public class AuthService {

    private final UserRepository userRepository;
    // In-memory token store: token -> username
    private final Map<String, String> tokens = new HashMap<>();

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> findAll() { return userRepository.findAll(); }

    @Transactional
    public User register(User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already taken");
        }
        if (user.getRole() == null) user.setRole(Role.FAMILY);
        return userRepository.save(user);
    }

    public LoginResponse login(LoginRequest req) {
        User user = userRepository.findByUsername(req.getUsername())
                .filter(u -> u.getPassword().equals(req.getPassword()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password"));

        String token = generateToken(user.getUsername());
        tokens.put(token, user.getUsername());

        return new LoginResponse(token);
    }

    public void logout(String token) { tokens.remove(token); }

    public Optional<User> findUserByToken(String token) {
        if (token == null || token.isBlank()) return Optional.empty();
        String username = tokens.get(token);
        if (username == null) return Optional.empty();
        return userRepository.findByUsername(username);
    }

    public User requireUserByToken(String token) {
        return findUserByToken(token)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid or missing token"));
    }

    public User me(String token) { return requireUserByToken(token); }

    private String generateToken(String username) {
        return UUID.randomUUID().toString();
    }

    @Transactional
    public List<User> initDemoUsers() {
        if (userRepository.count() > 0) return userRepository.findAll();

        User s1 = new User(null, "alice_senior", "password123", Role.SENIOR);
        User c1 = new User(null, "bob_caregiver", "password123", Role.CAREGIVER);
        User f1 = new User(null, "cindy_family", "password123", Role.FAMILY);
        User a1 = new User(null, "admin", "admin123", Role.ADMIN);

        return userRepository.saveAll(Arrays.asList(s1, c1, f1, a1));
    }
}*/
