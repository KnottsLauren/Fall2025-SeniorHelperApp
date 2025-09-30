package edu.fscj.cop3024c.seniorhelper.controller;

import org.springframework.web.bind.annotation.*;

import edu.fscj.cop3024c.seniorhelper.entities.User;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping("/users")
public class UserController {

    private List<User> users = new ArrayList<>();
    private AtomicInteger idCounter = new AtomicInteger(0);

    // List all users
    @GetMapping
    public List<User> getAllUsers() {
        return users;
    }

    // Create a new user
    @PostMapping
    public User createUser(@RequestBody User user) {
        user.setId(idCounter.incrementAndGet()); // assign unique ID
        users.add(user);
        return user;
    }

    // Delete a user by ID
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable int id) {
        boolean removed = users.removeIf(u -> u.getId() == id);
        if (removed) {
            return "Deleted user with ID " + id;
        } else {
            return "User with ID " + id + " not found.";
        }
    }
}

