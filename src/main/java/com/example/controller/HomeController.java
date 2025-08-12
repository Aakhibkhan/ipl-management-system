package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller handling application root and home page navigation.
 * Manages basic routing for the application's entry points.
 */
@Controller
public class HomeController {

    /**
     * Handles requests to the application root path ("/").
     * Performs a client-side redirect to the canonical home page URL.
     * 
     * @return String directing to the home page route ("/home")
     */
    @GetMapping("/")
    public String home() {
        return "redirect:/home";
    }

    /**
     * Renders the application's primary landing page.
     * Serves as the main entry point for authenticated users.
     * 
     * @return String representing the home page view template ("home")
     */
    @GetMapping("/home")
    public String showHome() {
        return "home";
    }
}