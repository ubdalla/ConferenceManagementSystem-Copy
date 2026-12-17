package com.team.conference;

import com.team.conference.entity.Paper;
import com.team.conference.entity.PaperStatus;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Bonus task: demonstrates UPDATE and DELETE using JPA EntityManager.
 *
 * The methods are not called automatically from main, so running this class
 * does not modify or delete the sample data.
 */
public class EntityManagerOperations {

    private static final String PERSISTENCE_UNIT = "ConferencePU";

    /**
     * Updates the status of an existing paper.
     *
     * Example:
     * updatePaperStatus(1, PaperStatus.ACCEPTED);
     */
    public int updatePaperStatus(Integer paperId, PaperStatus newStatus) {
        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            Paper paper = em.find(Paper.class, paperId);
            if (paper == null) {
                em.getTransaction().rollback();
                return 0;
            }

            paper.setStatus(newStatus);
            em.getTransaction().commit();
            return 1;

        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw ex;
        } finally {
            em.close();
            emf.close();
        }
    }

    /**
     * Deletes one participant phone using the composite primary key.
     *
     * Example:
     * deleteParticipantPhone(1, "01000000001");
     */
    public int deleteParticipantPhone(Integer participantId, String phone) {
        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            int deletedRows = em.createNativeQuery(
                    "DELETE FROM participant_phone " +
                    "WHERE participant_id = :participantId AND phone = :phone")
                    .setParameter("participantId", participantId)
                    .setParameter("phone", phone)
                    .executeUpdate();

            em.getTransaction().commit();
            return deletedRows;

        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw ex;
        } finally {
            em.close();
            emf.close();
        }
    }

    public static void main(String[] args) {
    System.out.println("EntityManagerOperations is ready.");
    System.out.println("Update and Delete methods are available.");
}
}
