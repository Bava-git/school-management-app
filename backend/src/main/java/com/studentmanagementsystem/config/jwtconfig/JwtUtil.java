package com.studentmanagementsystem.config.jwtconfig;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.crypto.SecretKey;

@Component
public class JwtUtil {

    private static final Logger log = LoggerFactory.getLogger(JwtUtil.class);

    private final SecretKey signingKey;
    private final SecretKey refreshSigningKey;
        private final long expirationTime = 1000L * 60 * 60; // 1 hour
        private final long refreshExpirationTime = 1000L * 60 * 60 * 24 * 7; // 7 days

    public JwtUtil(@Value("${jwt.secret}") String secret,
                   @Value("${jwt.refresh-secret}") String refreshSecret) {
        if (secret == null || secret.length() < 32) {
            throw new IllegalStateException(
                    "jwt.secret (JWT_SECRET) must be configured and be at least 32 characters long");
        }
        if (refreshSecret == null || refreshSecret.length() < 32) {
            throw new IllegalStateException(
                    "jwt.refresh-secret (JWT_REFRESH_SECRET) must be configured and be at least 32 characters long");
        }
        this.signingKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.refreshSigningKey = Keys.hmacShaKeyFor(refreshSecret.getBytes(StandardCharsets.UTF_8));
        log.info("JWT signing secrets loaded from configuration");
    }

    public String generateToken(UserDetails userDetails, String userID) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("roles", rolesOf(userDetails));
        claims.put("userId", userID);

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(userDetails.getUsername())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expirationTime))
                .signWith(signingKey, SignatureAlgorithm.HS256)
                .compact();
    }

    public String generateRefreshToken(UserDetails userDetails) {
        return Jwts.builder()
                .setSubject(userDetails.getUsername())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + refreshExpirationTime))
                .signWith(refreshSigningKey, SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * Validates a refresh token and returns the contained username, or {@code null} if the token is invalid/expired.
     */
    public String extractUsernameFromRefreshToken(String token) {
        try {
            Claims claims = parseClaims(token, refreshSigningKey);
            return claims != null ? claims.getSubject() : null;
        } catch (Exception e) {
            log.warn("Invalid refresh token: {}", e.getMessage());
            return null;
        }
    }

    public String extractUsername(String token) {
        try {
            Claims claims = parseClaims(token, signingKey);
            return claims != null ? claims.getSubject() : null;
        } catch (Exception e) {
            log.warn("Token parsing error: {}", e.getMessage());
            return null;
        }
    }

    /**
     * Returns the first role encoded in the token, or an empty string when the token carries no roles.
     */
    @SuppressWarnings("unchecked")
    public String extractRoles(String token) {
        try {
            List<String> roles = (List<String>) parseClaims(token, signingKey).get("roles");
            return (roles == null || roles.isEmpty()) ? "" : roles.get(0);
        } catch (Exception e) {
            log.warn("Role extraction error: {}", e.getMessage());
            return "";
        }
    }

    public boolean validateToken(String token, UserDetails userDetails) {
        String username = extractUsername(token);
        return userDetails != null && username != null && username.equals(userDetails.getUsername());
    }

    public boolean isTokenExpired(String token) {
        try {
            Date expiration = parseClaims(token, signingKey).getExpiration();
            return expiration == null || expiration.before(new Date());
        } catch (Exception e) {
            log.warn("Token expiry check error: {}", e.getMessage());
            return true;
        }
    }

    /**
     * Parses and verifies the token signature. Returns {@code null} when the token cannot be trusted.
     */
    private Claims parseClaims(String token, SecretKey key) {
        if (token == null || token.isBlank()) {
            return null;
        }
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
        } catch (Exception e) {
            log.warn("Token parsing error: {}", e.getMessage());
            return null;
        }
    }

    private List<String> rolesOf(UserDetails userDetails) {
        return userDetails.getAuthorities().stream().map(Object::toString).toList();
    }
}
