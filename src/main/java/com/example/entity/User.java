package com.example.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

/**
 * Represents a system user entity for authentication and authorization.
 * Maps to the 'users' database table and serves as the foundation
 * for Spring Security integration.
 */
@Entity
@Table(name = "users")
@Data
public class User {
  
    /**
     * Primary key identifier for the user.
     * Auto-generated using database identity strategy.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Unique username for authentication.
     * Required field with length constraints (3-20 characters).
     */
    @Column(unique = true, nullable = false)
    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 20, message = "Username must be 3-20 characters")
    private String username;
    
    /**
     * Unique email address for user identification.
     * Required field with email format validation.
     */
    @Column(unique = true, nullable = false)
    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;

    /**
     * Encrypted password for authentication.
     * Required field with minimum length requirement (6 characters).
     */
    @Column(nullable = false)
    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    /**
     * Role assigned to the user for authorization.
     * Defaults to 'USER' if not specified.
     */
    @Column(nullable = false)
    private String role = "USER";
}