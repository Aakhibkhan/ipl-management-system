package com.example.controller;

import com.example.entity.IPLTeam;
import com.example.service.IPLService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Web controller for IPL Team management operations.
 * Handles all team-related web interactions including CRUD operations through Thymeleaf templates.
 * 
 * <p>Mapped to base path: "/teams"</p>
 * <p>Uses server-side validation and flash attributes for user feedback.</p>
 */
@Controller
@RequestMapping("/teams")
public class TeamWebController {

    @Autowired
    private IPLService service;

    /**
     * Displays the list of all IPL teams.
     * 
     * @param model the Spring Model object to pass attributes to the view
     * @return the logical view name "team-list" (resolves to team-list.html)
     * @apiNote Populates model with "teams" attribute containing all teams
     */
    @GetMapping
    public String listTeams(Model model) {
        model.addAttribute("teams", service.findAll());
        return "team-list";
    }

    /**
     * Shows the form for creating a new IPL team.
     * 
     * @param model the Spring Model object to pass attributes to the view
     * @return the logical view name "team-form" (resolves to team-form.html)
     * @apiNote Initializes model with empty "team" attribute for form binding
     */
    @GetMapping("/new")
    public String newTeamForm(Model model) {
        model.addAttribute("team", new IPLTeam());
        return "team-form";
    }

    /**
     * Processes the submission of team data (create or update).
     * Validates input and persists the team data.
     * 
     * @param team the IPLTeam object bound to form data
     * @param result the BindingResult for validation errors
     * @param redirectAttributes for flash messages after redirect
     * @return redirect to team list on success, or back to form with errors
     * @throws org.springframework.validation.BindException if validation fails
     * @apiNote Sets flash attribute "success" with appropriate creation/update message
     */
    @PostMapping("/save")
    public String saveTeam(@Valid @ModelAttribute("team") IPLTeam team, 
                         BindingResult result, 
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "team-form";
        }
        service.save(team);
        redirectAttributes.addFlashAttribute("success", 
            team.getId() == null ? "Team created!" : "Team updated!");
        return "redirect:/teams";
    }
    
    /**
     * Shows the form for editing an existing IPL team.
     * 
     * @param id the unique identifier of the team to edit (path variable)
     * @param model the Spring Model object to pass attributes to the view
     * @return the logical view name "team-form" (resolves to team-form.html)
     * @throws com.example.exception.TeamNotFoundException if no team exists for given ID
     * @apiNote Populates model with "team" attribute containing team data
     */
    @GetMapping("/edit/{id}")
    public String editTeam(@PathVariable Long id, Model model) {
        model.addAttribute("team", service.findById(id));
        return "team-form";
    }

    /**
     * Deletes an IPL team from the system.
     * 
     * @param id the unique identifier of the team to delete (path variable)
     * @return redirect to team list view
     * @throws com.example.exception.TeamNotFoundException if no team exists for given ID
     * @apiNote Performs permanent deletion of team record
     */
    @GetMapping("/delete/{id}")
    public String deleteTeam(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/teams";
    }
}