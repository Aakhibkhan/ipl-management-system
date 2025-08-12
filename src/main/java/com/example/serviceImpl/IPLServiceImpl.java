package com.example.serviceImpl;

import com.example.entity.IPLTeam;
import com.example.repo.IplRepo;
import com.example.service.IPLService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Concrete implementation of {@link IPLService} business logic.
 * 
 * <p>Provides transactional operations for IPL team management including:</p>
 * <ul>
 *   <li>Team persistence and retrieval</li>
 *   <li>Data validation and transformation</li>
 *   <li>Repository interaction handling</li>
 * </ul>
 */
@Service
public class IPLServiceImpl implements IPLService {

    @Autowired
    private IplRepo repo;

    /**
     * Persists a team entity in the database.
     * Handles both creation and update operations.
     * 
     * @param team the team entity to persist
     * @return the managed team entity
     */
    @Override
    public IPLTeam save(IPLTeam team) {
        return repo.save(team);
    }

    /**
     * Retrieves all team entities from the database.
     * 
     * @return list of all teams in persistence order
     */
    @Override
    public List<IPLTeam> findAll() {
        return repo.findAll();
    }

    /**
     * Retrieves a specific team by its unique identifier.
     * 
     * @param id the team's primary key
     * @return the requested team entity
     * @throws RuntimeException if no team exists with given ID
     */
    @Override
    public IPLTeam findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Team not found with id: " + id));
    }

    /**
     * Updates an existing team's properties.
     * 
     * @param id the team's primary key
     * @param team the team data containing updates
     * @return the updated team entity
     */
    @Override
    public IPLTeam update(Long id, IPLTeam team) {
        IPLTeam existing = findById(id);
        existing.setTeamName(team.getTeamName());
        existing.setTrophies(team.getTrophies());
        existing.setCaptainName(team.getCaptainName());
        return repo.save(existing);
    }

    /**
     * Removes a team entity from the database.
     * 
     * @param id the team's primary key
     */
    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}