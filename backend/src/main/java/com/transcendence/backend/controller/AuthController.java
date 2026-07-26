package com.transcendence.backend.controller;

import com.transcendence.backend.model.User;
import com.transcendence.backend.service.AuthService;
import com.transcendence.backend.service.JwtService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller that exposes authentication endpoints
 * for user signup and login. Returns JWT tokens upon successful login.
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;

    /**
     * Registers a new user using username and password.
     *
     * @param username the desired username
     * @param password the plain-text password
     * @return a confirmation message containing the created username
     */
    @PostMapping("/signup")
    public String signup(@RequestParam String username, @RequestParam String password) {
        User user = authService.signup(username, password);
        return "User created: " + user.getUsername();
    }

    /**
     * Authenticates a user and returns a JWT token.
     *
     * @param username the username attempting to log in
     * @param password the plain-text password
     * @return a signed JWT token if authentication succeeds
     */
    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {
        User user = authService.login(username, password);
        return jwtService.generateToken(user.getUsername());
    }
}
