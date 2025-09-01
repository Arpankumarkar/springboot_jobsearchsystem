package com.jss.authservice.dto;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AuthResponseTest {

    @Test
    void testConstructorAndGetter() {
        AuthResponse response = new AuthResponse("token123");
        assertEquals("token123", response.getToken());
    }

    @Test
    void testSetter() {
        AuthResponse response = new AuthResponse();
        response.setToken("newToken");
        assertEquals("newToken", response.getToken());
    }
}

