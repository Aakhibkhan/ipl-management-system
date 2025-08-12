package com.example.service;

import com.example.entity.IPLTeam;
import java.util.List;

/**
 * Service layer interface for IPL Team management operations.
 * 
 * <p>Defines the business contract for:</p>
 * <ul>
 *   <li>Team persistence operations</li>
 *   <li>Team data retrieval</li>
 *   <li>Team information modification</li>
 *   <li>Team lifecycle management</li>
 * </ul>
 */
public interface IPLService {
    
    /**
     * Persists a new IPL team or updates an existing one.
     * 
     * @param team the team entity to save
     * @return the persisted team entity
     */
    IPLTeam save(IPLTeam team);
    
    /**
     * Retrieves all IPL teams from the system.
     * 
     * @return list of all teams in unspecified order
     */
    List<IPLTeam> findAll();
    
    /**
     * Retrieves a specific team by its unique identifier.
     * 
     * @param id the team's primary key
     * @return the requested team entity
     */
    IPLTeam findById(Long id);
    
    /**
     * Updates an existing team's information.
     * 
     * @param id the team's primary key
     * @param team the updated team data
     * @return the modified team entity
     */
    IPLTeam update(Long id, IPLTeam team);
    
    /**
     * Removes a team from the system.
     * 
     * @param id the team's primary key
     */
    void delete(Long id);
}