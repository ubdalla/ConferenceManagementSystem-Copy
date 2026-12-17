package com.team.conference;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Optional Java alternative to sql/seed_data.sql.
 * Run once only, after Hibernate has created the tables.
 */
public final class DataSeeder {
    private DataSeeder() {}

    public static void main(String[] args) {
        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("ConferencePU");

        try {
            EntityManager em = emf.createEntityManager();
            try {
                em.getTransaction().begin();

                Number existing = (Number) em.createNativeQuery(
                        "SELECT COUNT(*) FROM conference")
                        .getSingleResult();

                if (existing.longValue() > 0) {
                    em.getTransaction().rollback();
                    System.out.println(
                            "Conference table is not empty. Seeding skipped.");
                    return;
                }

                em.createNativeQuery("""
                    INSERT INTO conference
                    (name, start_date, end_date, city, country)
                    VALUES
                    ('AI Summit 2026', '2026-03-10', '2026-03-12', 'Cairo', 'Egypt'),
                    ('Data Science Forum 2026', '2026-05-20', '2026-05-22',
                     'Alexandria', 'Egypt')
                    """).executeUpdate();

                em.createNativeQuery("""
                    INSERT INTO session
                    (conference_id, title, start_time, end_time, room_name)
                    VALUES
                    ((SELECT conference_id FROM conference
                      WHERE name='AI Summit 2026'),
                     'Machine Learning', '2026-03-10 09:00:00',
                     '2026-03-10 11:00:00', 'Hall A'),
                    ((SELECT conference_id FROM conference
                      WHERE name='Data Science Forum 2026'),
                     'Big Data', '2026-05-20 10:00:00',
                     '2026-05-20 12:00:00', 'Hall B')
                    """).executeUpdate();

                em.createNativeQuery("""
                    INSERT INTO paper
                    (conference_id, session_id, title, abstract,
                     submission_date, status)
                    VALUES
                    ((SELECT conference_id FROM conference
                      WHERE name='AI Summit 2026'),
                     (SELECT session_id FROM session
                      WHERE title='Machine Learning'),
                     'Deep Learning for Arabic Text',
                     'A study of Arabic text classification.',
                     '2026-01-15', 'Accepted'),
                    ((SELECT conference_id FROM conference
                      WHERE name='Data Science Forum 2026'),
                     (SELECT session_id FROM session WHERE title='Big Data'),
                     'Scalable Data Pipelines',
                     'Design of pipelines for large datasets.',
                     '2026-02-20', 'Under Review')
                    """).executeUpdate();

                em.createNativeQuery("""
                    INSERT INTO participant
                    (first_name, last_name, email, date_of_birth)
                    VALUES
                    ('Mona', 'Hassan', 'mona.hassan@example.com', '1998-04-12'),
                    ('Omar', 'Ali', 'omar.ali@example.com', '1996-09-30')
                    """).executeUpdate();

                em.createNativeQuery("""
                    INSERT INTO participant_phone (participant_id, phone)
                    VALUES
                    ((SELECT participant_id FROM participant
                      WHERE email='mona.hassan@example.com'), '01000000001'),
                    ((SELECT participant_id FROM participant
                      WHERE email='omar.ali@example.com'), '01100000002')
                    """).executeUpdate();

                em.createNativeQuery("""
                    INSERT INTO writes (participant_id, paper_id, author_order)
                    VALUES
                    ((SELECT participant_id FROM participant
                      WHERE email='mona.hassan@example.com'),
                     (SELECT paper_id FROM paper
                      WHERE title='Deep Learning for Arabic Text'), 1),
                    ((SELECT participant_id FROM participant
                      WHERE email='omar.ali@example.com'),
                     (SELECT paper_id FROM paper
                      WHERE title='Scalable Data Pipelines'), 1)
                    """).executeUpdate();

                em.getTransaction().commit();
                System.out.println("Data seeding completed successfully.");
            } catch (RuntimeException ex) {
                if (em.getTransaction().isActive()) {
                    em.getTransaction().rollback();
                }
                throw ex;
            } finally {
                em.close();
            }
        } finally {
            emf.close();
        }
    }
}
