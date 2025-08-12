package com.example.repo;

import com.example.entity.IPLTeam;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository interface for {@link IPLTeam} entity persistence operations.
 * 
 * <p>Extends {@link JpaRepository} to inherit standard CRUD functionality
 * and JPA-specific operations. Serves as the data access layer for
 * IPL team management.</p>
 * 
 * <p>Automatically implemented by Spring Data JPA at runtime with
 * zero implementation required.</p>
 */
public interface IplRepo extends JpaRepository<IPLTeam, Long> {
}