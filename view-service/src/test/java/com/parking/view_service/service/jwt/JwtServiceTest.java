package com.parking.view_service.service.jwt;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.Test;

import java.util.Base64;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JwtServiceTest {

    private final JwtService jwtService = new JwtService();

    // Mirrors how auth-service signs tokens: Base64-decoded shared secret, HS512, "roles" claim.
    private String tokenSignedLikeAuthService(String secret) {
        return Jwts.builder()
                .setSubject("admin")
                .claim("roles", List.of("ROLE_ADMIN"))
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 60_000))
                .signWith(Keys.hmacShaKeyFor(Base64.getDecoder().decode(secret)), SignatureAlgorithm.HS512)
                .compact();
    }

    @Test
    void acceptsTokenIssuedByAuthService() {
        String token = tokenSignedLikeAuthService(JwtService.SECRET_KEY);

        assertTrue(jwtService.isTokenValid(token));
        assertEquals("admin", jwtService.extractUsername(token));
        assertEquals(List.of("ROLE_ADMIN"), jwtService.extractRoles(token));
    }

    @Test
    void rejectsTokenSignedWithAnotherKey() {
        String otherSecret = Base64.getEncoder().encodeToString(new byte[64]);
        String token = tokenSignedLikeAuthService(otherSecret);

        assertFalse(jwtService.isTokenValid(token));
    }
}
