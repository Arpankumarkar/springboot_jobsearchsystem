package com.jss.authservice.service;
import com.jss.authservice.model.User;
import com.jss.authservice.repo.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceTest {

    @InjectMocks
    private UserService userService;

    @Mock
    private UserRepository userRepository;

    private BCryptPasswordEncoder encoder;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        encoder = new BCryptPasswordEncoder();
    }

    @Test
    void testRegister_Success() {
        User user = new User();
        user.setUsername("testuser");
        user.setPassword("plainpassword");
        user.setEmail("test@example.com");
        user.setRole("ROLE-USER");

        User savedUser = new User();
        savedUser.setId(1L);
        savedUser.setUsername("testuser");
        savedUser.setPassword(encoder.encode("plainpassword"));
        savedUser.setEmail("test@example.com");
        savedUser.setRole("ROLE-USER");

        when(userRepository.save(any(User.class))).thenReturn(savedUser);

        User result = userService.register(user);

        assertNotNull(result);
        assertEquals("testuser", result.getUsername());
        assertTrue(encoder.matches("plainpassword", result.getPassword()));
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void testRegister_ExceptionHandling() {
        User user = new User();
        user.setUsername("erroruser");
        user.setPassword("password");

        when(userRepository.save(any(User.class))).thenThrow(new RuntimeException("DB error"));

        User result = userService.register(user);

        assertNull(result);
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void testFindByUsername_UserExists() {
        User user = new User();
        user.setUsername("existinguser");

        when(userRepository.findByUsername("existinguser")).thenReturn(Optional.of(user));

        User result = userService.findByUsername("existinguser");

        assertNotNull(result);
        assertEquals("existinguser", result.getUsername());
        verify(userRepository, times(1)).findByUsername("existinguser");
    }

    @Test
    void testFindByUsername_UserNotFound() {
        when(userRepository.findByUsername("unknownuser")).thenReturn(Optional.empty());

        User result = userService.findByUsername("unknownuser");

        assertNull(result);
        verify(userRepository, times(1)).findByUsername("unknownuser");
    }
}
