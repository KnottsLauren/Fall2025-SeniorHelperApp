package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.entities.User;
import edu.fscj.cop3024c.seniorhelper.enums.Role;
import edu.fscj.cop3024c.seniorhelper.model.UserDto;
import edu.fscj.cop3024c.seniorhelper.repository.UserRepository;
import edu.fscj.cop3024c.seniorhelper.service.AuthService;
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

    @Autowired
    private AuthService authService;

    @Autowired
    private edu.fscj.cop3024c.seniorhelper.repository.CareLinkRepository careLinkRepository;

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

//    // READ ALL
//    @GetMapping
//    public List<UserDto> getAllUsers() {
//        return userService.findAll();
//    }
//
//    // READ ONE
//    @GetMapping("/{id}")
//    public UserDto getUserById(@PathVariable Integer id) {
//        return userService.findById(id);
//    }
//
//    // LIST SENIORS
//    @GetMapping("/seniors")
//    public List<UserDto> listSeniors() {
//        return userRepository.findByRole(Role.SENIOR).stream()
//                .map(userService::convertToDTO)
//                .toList();
//    }

    // GET your own profile
    @GetMapping("/me")
    public UserDto me() {
        return userService.convertToDTO(currentUser());
    }

    // READ ALL — ADMIN only
    @GetMapping
    public List<UserDto> getAllUsers() {
        User requester = currentUser();
        if (requester.getRole() != Role.ADMIN) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Only administrators may list all users");
        }
        return userService.findAll();
    }

    // READ ONE — ADMIN or self
    @GetMapping("/{id}")
    public UserDto getUserById(@PathVariable Integer id) {
        User requester = currentUser();
        boolean isAdmin = requester.getRole() == Role.ADMIN;
        boolean isSelf  = requester.getId().equals(id);
        if (!(isAdmin || isSelf)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not allowed to view this user");
        }
        return userService.findById(id);
    }

    // LIST SENIORS — ADMIN gets all; CAREGIVER/FAMILY only their linked seniors; SENIOR forbidden
    @GetMapping("/seniors")
    public List<UserDto> listSeniors() {
        User requester = currentUser();
        Role role = requester.getRole();

        // Admin: return all seniors
        if (role == Role.ADMIN) {
            return userRepository.findByRole(Role.SENIOR).stream()
                    .map(userService::convertToDTO)
                    .toList();
        }

        // Caregiver/Family: return seniors they’re linked with
        if (role == Role.CAREGIVER || role == Role.FAMILY) {
            return careLinkRepository.findAllByCaregiver_Id(requester.getId()).stream()
                    .map(edu.fscj.cop3024c.seniorhelper.entities.CareLink::getSenior)
                    .map(userService::convertToDTO)
                    .toList();
        }

        // Seniors (or other roles): forbidden
        throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not allowed to list seniors");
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
        boolean isAdmin = requester.getRole() == Role.ADMIN;
        boolean isSelf  = requester.getId().equals(id);

        // Only admins may edit others
        if (!isAdmin && !isSelf) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.FORBIDDEN,
                    "Only administrators may update other users"
            );
        }

        // Parse requested role (if present)
        Role requestedRole = null;
        if (body.getRole() != null && !body.getRole().isBlank()) {
            try {
                requestedRole = Role.valueOf(body.getRole().trim().toUpperCase(java.util.Locale.ROOT));
            } catch (IllegalArgumentException ex) {
                throw new org.springframework.web.server.ResponseStatusException(
                        org.springframework.http.HttpStatus.BAD_REQUEST, "Invalid role: " + body.getRole()
                );
            }
        }

        // Only admins may change any user's role (including their own)
        if (!isAdmin && requestedRole != null) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.FORBIDDEN,
                    "Only administrators may change user roles"
            );
        }

        // Prevent demoting the last remaining admin
        if (isAdmin && requestedRole != null && requestedRole != Role.ADMIN) {
            // load target to see current role
            UserDto existing = userService.findById(id);
            if (existing.getRole() != null
                    && existing.getRole().equalsIgnoreCase("ADMIN")
                    && userRepository.countByRole(Role.ADMIN) == 1) {
                throw new org.springframework.web.server.ResponseStatusException(
                        org.springframework.http.HttpStatus.BAD_REQUEST,
                        "Cannot change role: this is the last remaining admin"
                );
            }
        }

        log.info("USER_UPDATE_REQUEST by={} id={} username={} role={}",
                requester.getUsername(), id, body.getUsername(), body.getRole());

        return userService.updateUser(id, body);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Integer id) {
        User requester = currentUser(); // helper that returns principal User

        boolean isAdmin = requester.getRole() == Role.ADMIN;
        boolean isSelf = requester.getId().equals(id);

        // 1) Only admins or self can delete
        if (!(isAdmin || isSelf)) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.FORBIDDEN,
                    "Only administrators may delete other accounts; users may delete their own");
        }

        // 2) Don’t allow deleting the last admin
        long adminCount = userRepository.countByRole(Role.ADMIN);
        if (adminCount == 1) {
            // If target is the last admin, block (even if self)
            var target = userService.findByIdEntity(id); // add helper returning User entity
            if (target.getRole() == Role.ADMIN) {
                throw new org.springframework.web.server.ResponseStatusException(
                        org.springframework.http.HttpStatus.BAD_REQUEST,
                        "Cannot delete the last remaining admin");
            }
        }

        // 3) Revoke tokens, delete, logout if self
        authService.logoutAllForUser(id);
        userService.deleteById(id);

        // 4) If self-delete, clear their auth context so “just works” in Swagger/UI
        if (isSelf) {
            org.springframework.security.core.context.SecurityContextHolder.clearContext();
        }

        return ResponseEntity.noContent().build();
    }
}
