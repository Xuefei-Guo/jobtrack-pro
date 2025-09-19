package com.example.jobtrack.config;

import org.springframework.context.annotation.*;
import org.springframework.web.servlet.config.annotation.*;

/**
 * CORS Configuration
 * 
 * This configuration class enables Cross-Origin Resource Sharing (CORS) 
 * for the API endpoints to allow the frontend application running on 
 * localhost:5173 to make requests to the backend API.
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {
  
  /**
   * Configure CORS mappings for API endpoints
   * 
   * This method allows the React frontend (running on localhost:5173) to:
   * - Access all API endpoints under /api/**
   * - Use standard HTTP methods (GET, POST, PUT, DELETE)
   * - Send credentials with requests
   * 
   * @param registry The CORS registry to configure mappings
   */
  @Override 
  public void addCorsMappings(CorsRegistry registry) {
    registry.addMapping("/api/**")
        .allowedOrigins("http://localhost:5173")
        .allowedMethods("GET", "POST", "PUT", "DELETE")
        .allowCredentials(true);
  }
}
