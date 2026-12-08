package com.apexvelocity;

import com.apexvelocity.security.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JwtServiceTest {
    private final JwtService jwtService = new JwtService(
            "ApexVelocitySuperSecretJwtKeyForHS256Signing2026ProductionReady!",
            3600_000L,
            86400_000L
    );

    @Test
    void generatesAndValidatesToken() {
        var userDetails = new User("test_racer", "pwd", List.of(new SimpleGrantedAuthority("ROLE_USER")));
        String token = jwtService.generateToken(42L, "test_racer", false, userDetails);

        assertEquals("test_racer", jwtService.extractUsername(token));
        assertEquals(42L, jwtService.extractUserId(token));
        assertTrue(jwtService.isTokenValid(token, userDetails));
        assertFalse(jwtService.isTokenExpired(token));
    }
}
