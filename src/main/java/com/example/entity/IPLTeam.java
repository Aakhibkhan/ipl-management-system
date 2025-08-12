package com.example.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * Represents an IPL (Indian Premier League) team entity.
 * Maps to and from the 'ipl_team' database table.
 * 
 * <p>Contains core team attributes and enforces business rules
 * through JPA annotations and validation constraints.</p>
 */
@Entity
@Table(name = "ipl_team")
@Data
public class IPLTeam {

    /**
     * Primary key identifier for the team.
     * Auto-generated using database identity column strategy.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Official name of the IPL team.
     * Mandatory field with non-blank validation.
     */
    @NotBlank(message = "Team name is required")
    @Column(nullable = false)
    private String teamName;
    
    /**
     * Current captain of the team.
     * Mandatory field with non-blank validation.
     */
    @NotBlank(message = "Captain name is required")
    @Column(nullable = false)
    private String captainName;
    
    /**
     * Number of trophies won by the team.
     * Defaults to 0 and enforces non-negative values.
     */
    @Min(value = 0, message = "Trophies cannot be negative")
    @Column(nullable = false)
    private Integer trophies = 0;
}