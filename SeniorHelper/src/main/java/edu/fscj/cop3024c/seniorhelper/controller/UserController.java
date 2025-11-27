package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.entities.User;
import edu.fscj.cop3024c.seniorhelper.enums.Role;
import edu.fscj.cop3024c.seniorhelper.model.UserDto;
import edu.fscj.cop3024c.seniorhelper.repository.UserRepository;
import edu.fscj.cop3024c.seniorhelper.service.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.profiler.Profiler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;
import java.util.Locale;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    // ---- helpers -------------------------------------------------

    private User currentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated())
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Authentication required");

        Object principal = auth.getPrincipal();
        if (principal instanceof User u) return u;

        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Authentication required");
    }

    private boolean isAdmin(User u) {
        return u != null && u.getRole() == Role.ADMIN;
    }

    private Role parseRoleFromDto(UserDto dto) {
        String r = dto.getRole();
        if (r == null || r.isBlank()) return null; // no role specified in payload
        try {
            return Role.valueOf(r.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid role: " + r);
        }
    }

    // READ ALL
    @GetMapping
    public List<UserDto> getAllUsers() {
        return userService.findAll();
    }

    // READ ONE
    @GetMapping("/{id}")
    public UserDto getUserById(@PathVariable Integer id) {
        return userService.findById(id);
    }

    // LIST SENIORS
    @GetMapping("/seniors")
    public List<UserDto> listSeniors() {
        return userRepository.findByRole(Role.SENIOR).stream()
                .map(userService::convertToDTO)
                .toList();
    }

    // CREATE
    @PostMapping
    public UserDto createUser(@Valid @RequestBody UserDto body) {
        User requester = currentUser();
        Role requestedRole = parseRoleFromDto(body);

        // Only admins may create admins
        if (requestedRole == Role.ADMIN && !isAdmin(requester)) {
            log.warn("USER_CREATE_DENIED requester={} attempted to create ADMIN user {}",
                    requester.getUsername(), body.getUsername());
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,
                    "Only administrators may create admin accounts");
        }

        log.info("USER_CREATE_REQUEST by={} username={} role={}",
                requester.getUsername(), body.getUsername(), body.getRole());

        Profiler profiler = new Profiler("createUser");
        profiler.start("userService.save");
        User saved = userService.save(body);
        profiler.stop().print();

        log.info("USER_CREATED id={} username={} role={}",
                saved.getId(), saved.getUsername(), saved.getRole());
        return userService.convertToDTO(saved);
    }

    // EDIT / UPDATE
    @PutMapping("/{id}")
    public UserDto updateUser(@PathVariable Integer id, @Valid @RequestBody UserDto body) {
        User requester = currentUser();
        Role requestedRole = parseRoleFromDto(body);

        // Only admins may elevate anyone to ADMIN (including self or others)
        if (requestedRole == Role.ADMIN && !isAdmin(requester)) {
            log.warn("USER_UPDATE_DENIED requester={} attempted to elevate id={} to ADMIN", requester.getUsername(), id);
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,
                    "Only administrators may assign the ADMIN role");
        }

        log.info("USER_UPDATE_REQUEST by={} id={} username={} role={}",
                requester.getUsername(), id, body.getUsername(), body.getRole());

        return userService.updateUser(id, body);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Integer id) {
        User requester = currentUser();
        log.warn("USER_DELETE_REQUEST by={} id={}", requester.getUsername(), id);

        Profiler profiler = new Profiler("deleteUser");
        profiler.start("userService.deleteById");
        userService.deleteById(id);
        profiler.stop().print();

        log.warn("USER_DELETED id={}", id);
        return ResponseEntity.noContent().build();
    }
}
