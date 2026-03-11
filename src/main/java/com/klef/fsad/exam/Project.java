package com.klef.fsad.exam;

import javax.persistence.*;
import java.time.LocalDate;

/**
 * Project Entity Class - mapped to 'projects' table in 'fsadexam' database.
 *
 * Annotations used:
 *   @Entity       - marks this class as a Hibernate persistent entity
 *   @Table        - specifies the database table name
 *   @Id           - marks the primary key field
 *   @GeneratedValue - auto-increments the ID (no manual input needed)
 *   @Column       - customises column constraints (name, length, nullable, etc.)
 */
@Entity
@Table(name = "projects")
public class Project {

    // ----------------------------------------------------------------
    // 1. PRIMARY KEY — auto-generated (IDENTITY strategy = AUTO_INCREMENT)
    // ----------------------------------------------------------------
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "project_id")
    private int id;

    // ----------------------------------------------------------------
    // 2. PROJECT NAME — required, max 100 characters
    // ----------------------------------------------------------------
    @Column(name = "project_name", nullable = false, length = 100)
    private String name;

    // ----------------------------------------------------------------
    // 3. DESCRIPTION — optional, stored as TEXT in MySQL
    // ----------------------------------------------------------------
    @Column(name = "project_description", columnDefinition = "TEXT")
    private String description;

    // ----------------------------------------------------------------
    // 4. START DATE — the date the project was created / kicked off
    // ----------------------------------------------------------------
    @Column(name = "project_date")
    private LocalDate date;

    // ----------------------------------------------------------------
    // 5. STATUS — e.g. "Planning", "In Progress", "Completed", "On Hold"
    // ----------------------------------------------------------------
    @Column(name = "project_status", length = 50)
    private String status;

    // ----------------------------------------------------------------
    // 6. TEAM LEAD — person responsible for the project
    // ----------------------------------------------------------------
    @Column(name = "team_lead", length = 100)
    private String teamLead;

    // ----------------------------------------------------------------
    // 7. BUDGET — estimated cost allocated for the project
    // ----------------------------------------------------------------
    @Column(name = "budget")
    private double budget;

    // ----------------------------------------------------------------
    // 8. PRIORITY — Low / Medium / High
    // ----------------------------------------------------------------
    @Column(name = "priority", length = 20)
    private String priority;

    // ================================================================
    //  CONSTRUCTORS
    // ================================================================

    /** No-arg constructor required by Hibernate */
    public Project() {}

    /** Full-arg constructor for convenience */
    public Project(String name, String description, LocalDate date,
                   String status, String teamLead, double budget, String priority) {
        this.name        = name;
        this.description = description;
        this.date        = date;
        this.status      = status;
        this.teamLead    = teamLead;
        this.budget      = budget;
        this.priority    = priority;
    }

    // ================================================================
    //  GETTERS & SETTERS
    // ================================================================

    public int getId()                   { return id; }
    public void setId(int id)            { this.id = id; }

    public String getName()              { return name; }
    public void setName(String name)     { this.name = name; }

    public String getDescription()                   { return description; }
    public void setDescription(String description)   { this.description = description; }

    public LocalDate getDate()           { return date; }
    public void setDate(LocalDate date)  { this.date = date; }

    public String getStatus()               { return status; }
    public void setStatus(String status)    { this.status = status; }

    public String getTeamLead()                  { return teamLead; }
    public void setTeamLead(String teamLead)     { this.teamLead = teamLead; }

    public double getBudget()                { return budget; }
    public void setBudget(double budget)     { this.budget = budget; }

    public String getPriority()                  { return priority; }
    public void setPriority(String priority)     { this.priority = priority; }

    // ================================================================
    //  toString — for easy console display
    // ================================================================
    @Override
    public String toString() {
        return "\n========================================" +
               "\n  Project Details"                       +
               "\n========================================" +
               "\n  ID          : " + id                  +
               "\n  Name        : " + name                +
               "\n  Description : " + description         +
               "\n  Date        : " + date                +
               "\n  Status      : " + status              +
               "\n  Team Lead   : " + teamLead            +
               "\n  Budget      : $" + budget             +
               "\n  Priority    : " + priority            +
               "\n========================================";
    }
}
