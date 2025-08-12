package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main application class for IPL Team Management System.
 * 
 * <p>This class serves as the primary configuration and bootstrap class for the Spring Boot application.
 * The {@code @SpringBootApplication} annotation enables three key features:</p>
 * <ol>
 *   <li>Auto-configuration of Spring and third-party libraries</li>
 *   <li>Component scanning within the application's package hierarchy</li>
 *   <li>Declaration of configuration classes for bean definitions</li>
 * </ol>
 * 
 * <p>The application provides comprehensive management capabilities for:</p>
 * <ul>
 *   <li>IPL team roster administration</li>
 *   <li>Player statistics tracking</li>
 *   <li>User authentication and authorization</li>
 *   <li>Data visualization and reporting</li>
 * </ul>
 */
@SpringBootApplication
public class IplTeamManagementSystemApplication {

    /**
     * Entry point for the Spring Boot application.
     * 
     * <p>Initializes the Spring application context and starts the embedded servlet container.
     * Supports the following command-line arguments:</p>
     * <ul>
     *   <li>{@code --spring.profiles.active}: Sets the active profile(s)</li>
     *   <li>{@code --debug}: Enables debug mode with additional startup logging</li>
     *   <li>{@code --spring.config.location}: Specifies alternative configuration locations</li>
     * </ul>
     * 
     * @param args command-line arguments passed during application startup
     */
    public static void main(String[] args) {
        SpringApplication.run(IplTeamManagementSystemApplication.class, args);
    }
}