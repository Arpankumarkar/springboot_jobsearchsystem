package com.jss.authservice.dto;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AuthRequestTest {

    @Test
    void testGettersAndSetters() {
        AuthRequest request = new AuthRequest();
        request.setUsername("user");
        request.setPassword("pass");
        request.setEmail("email@example.com");
        request.setRole("ROLE-USER");

        assertEquals("user", request.getUsername());
        assertEquals("pass", request.getPassword());
        assertEquals("email@example.com", request.getEmail());
        assertEquals("ROLE-USER", request.getRole());
    }
}

