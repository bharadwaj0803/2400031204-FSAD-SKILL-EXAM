package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;

/**
 * ClientDemo - demonstrates Hibernate CRUD operations on the Project entity.
 *
 * Operations implemented:
 *   I.  insertProject()  — Insert a new Project record into the database.
 *   II. viewProject(id)  — Retrieve and display a Project record by its ID.
 *
 * Package : com.klef.fsad.exam
 * Database: fsadexam
 */
public class ClientDemo {

    // ----------------------------------------------------------------
    //  Shared SessionFactory — created once, reused across operations
    // ----------------------------------------------------------------
    private static SessionFactory sessionFactory;

    /**
     * Builds (or returns the cached) SessionFactory from hibernate.cfg.xml.
     */
    private static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            sessionFactory = new Configuration()
                                 .configure("hibernate.cfg.xml")   // loads src/main/resources/hibernate.cfg.xml
                                 .addAnnotatedClass(Project.class)  // registers the entity
                                 .buildSessionFactory();
        }
        return sessionFactory;
    }

    // ================================================================
    //  OPERATION I — Insert a new Project record
    // ================================================================

    /**
     * Creates a sample Project object and persists it to the database.
     * The ID is generated automatically by the database (AUTO_INCREMENT).
     *
     * @return the auto-generated ID of the saved project
     */
    public static int insertProject() {

        System.out.println("\n--- OPERATION I: INSERT PROJECT ---");

        // Build a sample project (no ID set — Hibernate/DB generates it)
        Project project = new Project(
            "Smart Campus System",                                    // name
            "An IoT-based system to automate campus infrastructure.", // description
            LocalDate.of(2025, 6, 1),                                // start date
            "In Progress",                                            // status
            "Dr. Ravi Kumar",                                         // team lead
            150000.00,                                                // budget
            "High"                                                    // priority
        );

        Session session = null;
        Transaction tx  = null;
        int generatedId = -1;

        try {
            session = getSessionFactory().openSession();
            tx      = session.beginTransaction();

            // session.save() persists the object and returns the generated PK
            generatedId = (int) session.save(project);

            tx.commit();

            System.out.println("\n✔ Project inserted successfully!");
            System.out.println("  Auto-generated Project ID : " + generatedId);

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("✘ Insert failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (session != null) session.close();
        }

        return generatedId;
    }

    // ================================================================
    //  OPERATION II — View a Project record by ID
    // ================================================================

    /**
     * Retrieves a Project from the database using its primary key (ID).
     *
     * session.get() returns:
     *   - the persistent object if found
     *   - null if no record exists for the given ID
     *
     * @param projectId the ID to look up
     */
    public static void viewProject(int projectId) {

        System.out.println("\n--- OPERATION II: VIEW PROJECT BY ID ---");
        System.out.println("  Searching for Project ID : " + projectId);

        Session session = null;

        try {
            session = getSessionFactory().openSession();

            // session.get() hits the database (or L1 cache) and returns the entity
            Project project = session.get(Project.class, projectId);

            if (project != null) {
                System.out.println("\n✔ Record found:");
                System.out.println(project);           // calls Project.toString()
            } else {
                System.out.println("✘ No project found with ID: " + projectId);
            }

        } catch (Exception e) {
            System.err.println("✘ View failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (session != null) session.close();
        }
    }

    // ================================================================
    //  MAIN — entry point; runs both operations sequentially
    // ================================================================
    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║  Hibernate Demo — fsadexam Database      ║");
        System.out.println("║  Package : com.klef.fsad.exam            ║");
        System.out.println("╚══════════════════════════════════════════╝");

        // ------- OPERATION I : Insert a new project -------
        int newId = insertProject();

        // ------- OPERATION II : View the inserted project by its auto-generated ID -------
        if (newId != -1) {
            viewProject(newId);
        }

        // ------- Optional: view a hardcoded ID (useful after prior runs) -------
        // viewProject(1);

        // Close the factory gracefully
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
            System.out.println("\n  SessionFactory closed. Exiting...");
        }
    }
}
