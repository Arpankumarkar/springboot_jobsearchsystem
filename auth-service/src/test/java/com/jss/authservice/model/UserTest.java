package com.jss.authservice.model;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void testUserModel() {
        User user = new User();
        user.setId(1L);
        user.setUsername("user");
        user.setPassword("pass");
        user.setEmail("email@example.com");
        user.setRole("ROLE-USER");

        assertEquals(1L, user.getId());
        assertEquals("user", user.getUsername());
        assertEquals("pass", user.getPassword());
        assertEquals("email@example.com", user.getEmail());
        assertEquals("ROLE-USER", user.getRole());
    }
}

