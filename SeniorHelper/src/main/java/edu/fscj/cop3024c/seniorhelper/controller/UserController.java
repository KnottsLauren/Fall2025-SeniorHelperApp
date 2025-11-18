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

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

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
        log.info("USER_CREATE_REQUEST username={} role={}", body.getUsername(), body.getRole());

        Profiler profiler = new Profiler("createUser");
        profiler.start("userService.save");
        User saved = userService.save(body);
        profiler.stop().print();

        log.info("USER_CREATED id={} username={}", saved.getId(), saved.getUsername());
        return userService.convertToDTO(saved);
    }

    // EDIT / UPDATE
    @PutMapping("/{id}")
    public UserDto updateUser(@PathVariable Integer id, @Valid @RequestBody UserDto body) {
        log.info("USER_UPDATE_REQUEST id={} username={}", id, body.getUsername());
        return userService.updateUser(id, body);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Integer id) {
        log.warn("USER_DELETE_REQUEST id={}", id);

        Profiler profiler = new Profiler("deleteUser");
        profiler.start("userService.deleteById");
        userService.deleteById(id);
        profiler.stop().print();

        log.warn("USER_DELETED id={}", id);
        return ResponseEntity.noContent().build();
    }
}
