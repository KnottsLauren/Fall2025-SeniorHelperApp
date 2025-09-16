package edu.fscj.cop3024c.seniorhelper.service;


import edu.fscj.cop3024c.seniorhelper.error.NotFoundException;
import edu.fscj.cop3024c.seniorhelper.Entities.User;
import edu.fscj.cop3024c.seniorhelper.Repositories.UserRepository;
import edu.fscj.cop3024c.seniorhelper.model.LoginRequest;
import edu.fscj.cop3024c.seniorhelper.model.LoginResponse;
import edu.fscj.cop3024c.seniorhelper.model.UserDto;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.*;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    private final Map<String, String> tokens = new HashMap<>();

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User findById(Integer id) {
        return userRepository.findById(id).orElseThrow(() -> new NotFoundException(id));
    }

    public User save(User user) {
        return userRepository.save(user);
    }

    public void deleteById(Integer id) {
        userRepository.deleteById(id);
    }
    public LoginResponse login(LoginRequest req) {
        // Fetch user from database
        User user = (User) userRepository.findByUsername(req.getUsername())
                .orElseThrow(() -> new NotFoundException("User not found"));

        // Check password
        if (!Objects.equals(user.getPassword(), req.getPassword())) {
            throw new SecurityException("Invalid credentials");
        }

        // Generate a token (UUID here)
        String token = UUID.randomUUID().toString();
        tokens.put(token, user.getUsername());

        Instant exp = Instant.now().plus(60, ChronoUnit.MINUTES);

        // Map User → UserDto for safe response
        UserDto safeUser = new UserDto(user.getId(), user.getUsername(), user.getRole());

        return new LoginResponse(token, exp, safeUser);
    }
    public User me(String token) {
        if (token == null || !tokens.containsKey(token)) {
            throw new SecurityException("Invalid or missing token");
        }
        String username = tokens.get(token);
        return (User) userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("User not found"));
    }

    public void logout(String token) {
        if (token != null) {
            tokens.remove(token);
        }
    }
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
    }
}





    /*
        // In-memory "users". Key=username, value=password
        private final Map<String, String> users = new HashMap<>();

        // In-memory "profiles"
        private final Map<String, UserDto> profiles = new HashMap<>();



        public AuthService() {
            users.put("caregiver1", "password123");
            users.put("senior1", "letmein");
            profiles.put("caregiver1", new UserDto("u-1001", "Care Giver", List.of("CAREGIVER")));
            profiles.put("senior1", new UserDto("u-2001", "Senior One", List.of("SENIOR")));
        }
    */
  /*public LoginResponse login(LoginRequest req) {
        String expected = User.get(req.getUsername());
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
*/
    /*public UserDto me(String token) {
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

     */
