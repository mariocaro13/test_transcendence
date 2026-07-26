package com.transcendence.backend.service;

import com.transcendence.backend.model.User;
import com.transcendence.backend.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Service responsible for handling user authentication logic,
 * including signup, login, and password hashing using BCrypt.
 */
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    /**
     * Registers a new user in the system.
     * The password is hashed using BCrypt before being stored.
     *
     * @param username the desired username
     * @param password the plain-text password to be hashed
     * @return the newly created User entity
     * @throws IllegalArgumentException if the username already exists
     */
    public User signup(String username, String password) {
        if (userRepository.findByUsername(username).isPresent()) {
            throw new IllegalArgumentException("Username already exists");
        }

        User user = User.builder()
                .username(username)
                .password(passwordEncoder.encode(password))
                .build();

        return userRepository.save(user);
    }

    /**
     * Authenticates a user by verifying their username and password.
     * The provided password is compared with the stored BCrypt hash.
     *
     * @param username the username attempting to log in
     * @param password the plain-text password provided
     * @return the authenticated User entity
     * @throws IllegalArgumentException if credentials are invalid
     */
    public User login(String username, String password) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("Invalid username or password"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new IllegalArgumentException("Invalid username or password");
        }

        return user;
    }
}
