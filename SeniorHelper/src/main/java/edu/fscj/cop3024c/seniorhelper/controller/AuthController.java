package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.model.LoginRequest;
import edu.fscj.cop3024c.seniorhelper.model.LoginResponse;
import edu.fscj.cop3024c.seniorhelper.model.UserDto;
import edu.fscj.cop3024c.seniorhelper.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private static final String AUTH_HEADER = "X-AUTH-TOKEN";

    private final AuthService auth;

    public AuthController(AuthService auth) {
        this.auth = auth;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(auth.login(request));
    }

    @GetMapping("/me")
    public ResponseEntity<UserDto> me(@RequestHeader(name = AUTH_HEADER, required = false) String token) {
        return ResponseEntity.ok(auth.me(token));
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@RequestHeader(name = AUTH_HEADER, required = false) String token) {
        auth.logout(token);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/init-users")
    public String initUsers() {
        auth.seedUsers();
        return "Users seeded";
    }
}
