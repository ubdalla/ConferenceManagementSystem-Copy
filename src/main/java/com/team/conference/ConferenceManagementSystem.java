
package com.team.conference;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class ConferenceManagementSystem {

    public static void main(String[] args) {

        EntityManagerFactory emf = null;
        EntityManager em = null;

        try {
            System.out.println("================================");
            System.out.println("Conference Management System");
            System.out.println("================================");

            // Connect to the database
            emf = Persistence.createEntityManagerFactory("ConferencePU");
            em = emf.createEntityManager();

            System.out.println("Database connection successful!");

            // Test all entities
            System.out.println("\nDatabase Records:");

            System.out.println("Conferences: " +
                em.createQuery(
                    "SELECT COUNT(c) FROM Conference c", Long.class
                ).getSingleResult());

            System.out.println("Sessions: " +
                em.createQuery(
                    "SELECT COUNT(s) FROM Session s", Long.class
                ).getSingleResult());

            System.out.println("Papers: " +
                em.createQuery(
                    "SELECT COUNT(p) FROM Paper p", Long.class
                ).getSingleResult());

            System.out.println("Participants: " +
                em.createQuery(
                    "SELECT COUNT(p) FROM Participant p", Long.class
                ).getSingleResult());

            System.out.println("Participant Phones: " +
                em.createQuery(
                    "SELECT COUNT(p) FROM ParticipantPhone p", Long.class
                ).getSingleResult());

            System.out.println("Writes: " +
                em.createQuery(
                    "SELECT COUNT(w) FROM Writes w", Long.class
                ).getSingleResult());

            System.out.println("\nAll entities tested successfully!");

        } catch (Exception e) {
            System.err.println("Application Error:");
            e.printStackTrace();

        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }

            if (emf != null && emf.isOpen()) {
                emf.close();
            }

            System.out.println("\nDatabase resources closed.");
        }
    }
}
