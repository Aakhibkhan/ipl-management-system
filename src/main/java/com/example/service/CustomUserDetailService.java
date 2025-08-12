package com.example.service;

import com.example.entity.User;
import com.example.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Custom implementation of Spring Security's {@link UserDetailsService}.
 * 
 * <p>Responsible for loading user-specific data during authentication
 * by querying the application's user repository.</p>
 */
@Service
public class CustomUserDetailService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;

    /**
     * Loads user details during authentication.
     * 
     * @param username the username identifying the user to authenticate
     * @return fully populated {@link UserDetails} implementation
     * @throws UsernameNotFoundException if the user could not be found
     *         or has no granted authorities
     * @apiNote Converts application {@link User} entity to Spring Security's
     *          {@link UserDetails} representation
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        
        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRole())
                .build();
    }
}