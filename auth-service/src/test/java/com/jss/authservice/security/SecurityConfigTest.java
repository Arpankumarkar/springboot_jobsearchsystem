package com.jss.authservice.security;
import org.junit.jupiter.api.Test;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import static org.junit.jupiter.api.Assertions.*;

class SecurityConfigTest {

    @Test
    void testSecurityFilterChainBean() throws Exception {
        SecurityConfig config = new SecurityConfig();
        HttpSecurity http = new HttpSecurity(null, null, null);
        SecurityFilterChain chain = config.securityFilterChain(http);
        assertNotNull(chain);
    }
}

