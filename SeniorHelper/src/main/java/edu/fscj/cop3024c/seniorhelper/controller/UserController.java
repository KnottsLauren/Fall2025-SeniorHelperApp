package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.entities.User;
import edu.fscj.cop3024c.seniorhelper.enums.Role;
import edu.fscj.cop3024c.seniorhelper.model.UserDto;
import edu.fscj.cop3024c.seniorhelper.repository.UserRepository;
import edu.fscj.cop3024c.seniorhelper.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private final UserRepository userRepository;

    @Autowired
    public UserController(UserService userService, UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }

    // ===== READ endpoints =====

    /** Get all users */
    @GetMapping
    public List<UserDto> getAllUsers() {
        return userService.findAll();
    }

    /** Get a user by id */
    @GetMapping("/{id}")
    public UserDto getUserById(@PathVariable Integer id) {
        return userService.findById(id);
    }

    /** Get all seniors (role = SENIOR) */
    @GetMapping("/seniors")
    public List<UserDto> listSeniors() {
        return userRepository.findByRole(Role.SENIOR).stream()
                .map(userService::convertToDTO)
                .toList();
    }

    // ===== WRITE endpoints =====

    /** Create a user */
    @PostMapping
    public UserDto createUser(@RequestBody UserDto body) {
        User saved = userService.save(body);
        return userService.convertToDTO(saved);
    }

    /** Update a user */
    @PutMapping("/{id}")
    public UserDto updateUser(@PathVariable Integer id, @RequestBody UserDto body) {
        return userService.updateUser(id, body);
    }

    /** Delete a user */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Integer id) {
        userService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}