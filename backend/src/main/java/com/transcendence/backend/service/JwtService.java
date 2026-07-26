package com.transcendence.backend.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * Service responsible for generating JSON Web Tokens (JWT)
 * used for stateless authentication across the application.
 */
@Service
public class JwtService {

    /**
     * Secret key used to sign JWT tokens.
     * Must be replaced with a secure environment variable in production.
     */
    private static final String SECRET_KEY = "change-in-production";

    /**
     * Generates a JWT token for the given username.
     * The token includes an expiration time and is signed using HS512.
     *
     * @param username the username to embed in the token
     * @return a signed JWT token as a String
     */
    public String generateToken(String username) {

        Date expirationDate = new Date(System.currentTimeMillis() + 86400000); // 24 hours

        return Jwts.builder()
                .setSubject(username)
                .setExpiration(expirationDate)
                .signWith(SignatureAlgorithm.HS512, SECRET_KEY)
                .compact();
    }
}
