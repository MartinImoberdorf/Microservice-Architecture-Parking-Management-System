package com.parking.auth_service.services;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Base64;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JwtServiceTest {

    private final JwtService jwtService = new JwtService();

    @Test
    void tokenCarriesSubjectAndRolesClaim() {
        UserDetails user = User.withUsername("admin").password("x").roles("ADMIN").build();

        String token = jwtService.generateToken(user);

        Claims claims = Jwts.parser()
                .verifyWith(Keys.hmacShaKeyFor(Base64.getDecoder().decode(JwtService.SECRET)))
                .build()
                .parseSignedClaims(token)
                .getPayload();
        assertEquals("admin", claims.getSubject());
        assertEquals(List.of("ROLE_ADMIN"), claims.get("roles", List.class));
        assertTrue(jwtService.isTokenValid(token));
    }
}
