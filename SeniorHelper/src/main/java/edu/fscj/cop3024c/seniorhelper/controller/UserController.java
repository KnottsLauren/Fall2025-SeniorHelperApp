package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.entities.User;
import edu.fscj.cop3024c.seniorhelper.model.UserDto;
import edu.fscj.cop3024c.seniorhelper.repository.UserRepository;
import edu.fscj.cop3024c.seniorhelper.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;


    @CrossOrigin(origins = {"http://example.com", "http://localhost"})
    @GetMapping
    public List<UserDto> getAllUsers() {
        return userService.findAll();
    }


    @GetMapping("/{id}")
    public UserDto getUserById(@PathVariable Integer id) {
        return userService.findById(id);
    }
    // POST /api/users  (return 201 Created)
    @PostMapping
    public UserDto createUser(@RequestBody UserDto dto) {
        User savedUser = UserService.save(dto);
        return UserService.convertToDTO(savedUser);
    }

    @PutMapping("/{id}")
    public UserDto updateUser(@PathVariable Integer id, @RequestBody UserDto userDTO) {
        return userService.updateUser(id, userDTO);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Integer id) {
        userService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
