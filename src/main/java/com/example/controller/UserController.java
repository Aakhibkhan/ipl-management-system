package com.example.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller handling user profile and account settings views.
 * Manages authenticated user-specific pages and personalization.
 */
@Controller
public class UserController {

    /**
     * Displays the authenticated user's profile page.
     * Retrieves current user details from Spring Security context.
     * 
     * @param model the Spring Model object for view attributes
     * @return the logical view name "profile" (resolves to profile.html)
     * @apiNote Populates model with "username" attribute from authentication context
     */
    @GetMapping("/profile")
    public String showProfile(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        model.addAttribute("username", username);
        return "profile";
    }

    /**
     * Displays the user account settings page.
     * 
     * @param model the Spring Model object for view attributes
     * @return the logical view name "settings" (resolves to settings.html)
     * @apiNote Can be extended to include user-specific settings data
     */
    @GetMapping("/settings")
    public String showSettings(Model model) {
        // Future implementation can add user-specific settings to model
        return "settings";
    }
}