package edu.fscj.cop3024c.seniorhelper.model;

import edu.fscj.cop3024c.seniorhelper.entities.User;

import java.time.Instant;

public class LoginResponse {
    private String token;
    private Instant expiresAt;
    private UserDto user;

    public LoginResponse(String token, Instant expiresAt, UserDto user) {
        this.token = token;
        this.expiresAt = expiresAt;
        this.user = user;
    }

    public String getToken() { return token; }
    public Instant getExpiresAt() { return expiresAt; }
    public UserDto getUser() { return user; }
}
