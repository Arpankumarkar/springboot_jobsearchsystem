import com.jss.authservice.dto.AuthRequest;
import com.jss.authservice.dto.AuthResponse;
import com.jss.authservice.model.User;
import com.jss.authservice.security.JwtUtils;
import com.jss.authservice.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AuthControllerTest {

    @InjectMocks
    private AuthController authController;

    @Mock
    private UserService userService;

    @Mock
    private JwtUtils jwtUtils;

    private BCryptPasswordEncoder encoder;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        encoder = new BCryptPasswordEncoder();
    }

    @Test
    void testRegisterUser_Success() {
        AuthRequest request = new AuthRequest();
        request.setUsername("testuser");
        request.setPassword("password123");
        request.setEmail("test@example.com");
        request.setRole(null);

        User mockUser = new User();
        mockUser.setId(1L);
        mockUser.setUsername("testuser");
        mockUser.setPassword("password123");
        mockUser.setEmail("test@example.com");
        mockUser.setRole("ROLE-USER");

        when(userService.register(any(User.class))).thenReturn(mockUser);

        ResponseEntity<?> response = authController.register(request);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(mockUser, response.getBody());
    }

    @Test
    void testLoginUser_Success() {
        AuthRequest request = new AuthRequest();
        request.setUsername("testuser");
        request.setPassword("password123");

        User mockUser = new User();
        mockUser.setUsername("testuser");
        mockUser.setPassword(encoder.encode("password123"));

        when(userService.findByUsername("testuser")).thenReturn(mockUser);
        when(jwtUtils.generateToken("testuser")).thenReturn("mocked-jwt-token");

        ResponseEntity<?> response = authController.login(request);

        assertEquals(200, response.getStatusCodeValue());
        assertTrue(response.getBody() instanceof AuthResponse);
        assertEquals("mocked-jwt-token", ((AuthResponse) response.getBody()).getToken());
    }

    @Test
    void testLoginUser_InvalidUsername() {
        AuthRequest request = new AuthRequest();
        request.setUsername("invaliduser");
        request.setPassword("password123");

        when(userService.findByUsername("invaliduser")).thenReturn(null);

        ResponseEntity<?> response = authController.login(request);

        assertEquals(401, response.getStatusCodeValue());
        assertEquals("Invalid credential", response.getBody());
    }

    @Test
    void testLoginUser_InvalidPassword() {
        AuthRequest request = new AuthRequest();
        request.setUsername("testuser");
        request.setPassword("wrongpassword");

        User mockUser = new User();
        mockUser.setUsername("testuser");
        mockUser.setPassword(encoder.encode("correctpassword"));

        when(userService.findByUsername("testuser")).thenReturn(mockUser);

        ResponseEntity<?> response = authController.login(request);

        assertEquals(401, response.getStatusCodeValue());
        assertEquals("Invalid credential", response.getBody());
    }
}
