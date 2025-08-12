package com.example.repo;

import com.example.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * Repository interface for {@link User} entity persistence operations.
 * Extends {@link JpaRepository} to provide custom authentication queries
 * alongside standard CRUD operations.
 */
@Repository
public interface UserRepo extends JpaRepository<User, Long> {
    
    /**
     * Retrieves a user entity by unique username.
     * 
     * @param username the username to search for (case-sensitive)
     * @return {@link Optional} containing the user if found
     * @apiNote Primary method for Spring Security authentication lookup
     */
    Optional<User> findByUsername(String username);
    
    /**
     * Retrieves a user entity by registered email address.
     * 
     * @param email the email to search for (case-sensitive)
     * @return {@link Optional} containing the user if found
     * @apiNote Used for password recovery and email-based operations
     */
    Optional<User> findByEmail(String email);
    
    /**
     * Verifies existence of a username in the system.
     * 
     * @param username the username to verify
     * @return true if username exists, false otherwise
     * @apiNote Used during registration for duplicate checking
     */
    boolean existsByUsername(String username);
    
    /**
     * Verifies existence of an email address in the system.
     * 
     * @param email the email to verify
     * @return true if email exists, false otherwise
     * @apiNote Used during registration for duplicate checking
     */
    boolean existsByEmail(String email);
}