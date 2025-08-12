package com.example.controller;

import com.example.entity.User;
import com.example.repo.UserRepo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

/**
 * Controller handling user authentication processes including:
 * - User registration workflows
 * - Login page rendering
 * - Account creation and validation
 */
@Controller
public class AuthController {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Displays the user registration form.
     * Prepares a new User object for form binding.
     * 
     * @param model the Spring Model object to pass attributes to the view
     * @return the logical view name "register" (resolves to register.html)
     */
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }
    
    /**
     * Processes user registration form submissions.
     * Performs validation and creates new user accounts.
     * 
     * @param user the User entity populated with form data
     * @param result the BindingResult containing validation errors
     * @param model the Model object for view attributes
     * @return redirect to login page on success, registration form with errors on failure
     */
    @PostMapping("/register")
    public String registerSubmit(@Valid @ModelAttribute("user") User user, 
                               BindingResult result, 
                               Model model) {
        
        if (result.hasErrors()) {
            return "register";
        }

        if (userRepo.existsByUsername(user.getUsername())) {
            model.addAttribute("error", "Username already exists");
            return "register";
        }

        if (userRepo.existsByEmail(user.getEmail())) {
            model.addAttribute("error", "Email already registered");
            return "register";
        }

        // Securely encode password and assign default USER role
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("USER");
        
        userRepo.save(user);
        return "redirect:/login?registered";
    }

    /**
     * Renders the login page with authentication status messages.
     * Handles both successful logout notifications and failed login attempts.
     * 
     * @param error optional parameter indicating failed login attempt
     * @param logout optional parameter indicating successful logout
     * @param model the Model object for view attributes
     * @return the logical view name "login" (resolves to login.html)
     */
    @GetMapping("/login")
    public String loginPage(
        @RequestParam(value = "error", required = false) String error,
        @RequestParam(value = "logout", required = false) String logout,
        Model model) {
        
        if (error != null) {
            model.addAttribute("error", "Invalid username or password");
        }
        if (logout != null) {
            model.addAttribute("message", "You have been logged out successfully");
        }
        return "login";
    }
}