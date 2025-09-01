package com.jss.authservice.security;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;

class JwtUtilsTest {

    private JwtUtils jwtUtils;

    @BeforeEach
    void setUp() {
        jwtUtils = new JwtUtils();
        // Inject test values for secret and expiration
        ReflectionTestUtils.setField(jwtUtils, "jwtSecret", "testSecretKey");
        ReflectionTestUtils.setField(jwtUtils, "jwtExpirationMs", 3600000); // 1 hour
    }

    @Test
    void testGenerateTokenAndExtractUsername() {
        String username = "testuser";
        String token = jwtUtils.generateToken(username);

        assertNotNull(token);
        String extractedUsername = jwtUtils.getUserNameFromJwtToken(token);
        assertEquals(username, extractedUsername);
    }

    @Test
    void testValidateJwtToken_ValidToken() {
        String token = jwtUtils.generateToken("validuser");
        boolean isValid = jwtUtils.validateJwtToken(token);
        assertTrue(isValid);
    }

    @Test
    void testValidateJwtToken_InvalidToken() {
        String invalidToken = "this.is.not.a.valid.token";
        boolean isValid = jwtUtils.validateJwtToken(invalidToken);
        assertFalse(isValid);
    }

    @Test
    void testValidateJwtToken_ExpiredToken() throws InterruptedException {
        // Set expiration to 1 second for testing
        ReflectionTestUtils.setField(jwtUtils, "jwtExpirationMs", 1000);
        String token = jwtUtils.generateToken("expireduser");

        // Wait for token to expire
        Thread.sleep(1500);

        boolean isValid = jwtUtils.validateJwtToken(token);
        assertFalse(isValid);
    }
}
