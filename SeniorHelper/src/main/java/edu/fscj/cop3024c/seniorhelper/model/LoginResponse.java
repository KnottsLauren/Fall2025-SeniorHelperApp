package edu.fscj.cop3024c.seniorhelper.model;

import edu.fscj.cop3024c.seniorhelper.Entities.User;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.time.Instant;

public class LoginResponse {
    private String token;
    private Instant expiresAt;
    private User user;

    public LoginResponse(String token, Instant expiresAt, User user) {
        this.token = token;
        this.expiresAt = expiresAt;
        this.user = user;
    }

    public String getToken() { return token; }
    public Instant getExpiresAt() { return expiresAt; }
    public User getUser() { return user; }
}
