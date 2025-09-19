package com.example.jobtrack.config;

import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Security Configuration
 * 
 * This configuration class sets up Spring Security for the application.
 * For personal local use, all security features are disabled to provide
 * unrestricted access to all endpoints and the H2 database console.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    /**
     * Configure the security filter chain
     * 
     * This method configures Spring Security to:
     * - Disable CSRF protection for easier API testing
     * - Allow all requests without authentication
     * - Enable iframe support for H2 console access
     * 
     * @param http The HttpSecurity configuration object
     * @return The configured SecurityFilterChain
     * @throws Exception if configuration fails
     */
    @Bean 
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // Personal local use: completely disable security authentication
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(authz -> authz
                .anyRequest().permitAll() // Allow all requests without authentication
            )
            // Allow H2 console to be displayed in iframe
            .headers(headers -> headers
                .frameOptions(frameOptions -> frameOptions.sameOrigin())
            );
            
        return http.build();
    }
}
