package com.example.controller;

import com.example.entity.IPLTeam;
import com.example.service.IPLService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * REST API controller for managing IPL Team resources.
 * Provides comprehensive CRUD operations through RESTful endpoints.
 * 
 * <p>All endpoints require proper authentication and are protected by Spring Security.
 * Returns standardized HTTP status codes and JSON responses.</p>
 */
@RestController
@RequestMapping("/api/teams")
public class TeamApiController {

    @Autowired
    private IPLService service;

    /**
     * Retrieves all IPL teams from the system.
     * 
     * @return ResponseEntity containing List of all IPLTeam entities with HTTP 200 OK status
     * @apiNote Returns empty list if no teams exist
     */
    @GetMapping
    public ResponseEntity<List<IPLTeam>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    /**
     * Retrieves a specific team by its unique identifier.
     * 
     * @param id The unique ID of the team to retrieve
     * @return ResponseEntity with the team and HTTP 200 OK if found
     * @throws com.example.exception.TeamNotFoundException if no team exists for given ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<IPLTeam> getById(@PathVariable Long id) {
        IPLTeam team = service.findById(id);
        return ResponseEntity.ok(team);
    }

    /**
     * Creates a new IPL team resource in the system.
     * 
     * @param team The team data to create (provided in request body)
     * @return ResponseEntity with created team and HTTP 201 Created status
     * @throws com.example.exception.InvalidTeamDataException if validation fails
     * @apiNote Team ID should not be provided in request (auto-generated)
     */
    @PostMapping
    public ResponseEntity<IPLTeam> create(@RequestBody IPLTeam team) {
        IPLTeam saved = service.save(team);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    /**
     * Fully updates an existing IPL team resource.
     * 
     * @param id The ID of the team to update
     * @param team The updated team data (provided in request body)
     * @return ResponseEntity with updated team and HTTP 200 OK status
     * @throws com.example.exception.TeamNotFoundException if no team exists for given ID
     */
    @PutMapping("/{id}")
    public ResponseEntity<IPLTeam> update(@PathVariable Long id, @RequestBody IPLTeam team) {
        IPLTeam updated = service.update(id, team);
        return ResponseEntity.ok(updated);
    }

    /**
     * Deletes an IPL team resource from the system.
     * 
     * @param id The ID of the team to delete
     * @return ResponseEntity with confirmation map and HTTP 200 OK status
     * @throws com.example.exception.TeamNotFoundException if no team exists for given ID
     * @apiNote Returns {"deleted": true} on successful deletion
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String,Boolean>> delete(@PathVariable Long id) {
        service.delete(id);
        Map<String,Boolean> response = new HashMap<>();
        response.put("deleted", true);
        return ResponseEntity.ok(response);
    }
}