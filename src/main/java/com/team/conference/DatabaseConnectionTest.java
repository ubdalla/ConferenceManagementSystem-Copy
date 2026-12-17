
package com.team.conference;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class DatabaseConnectionTest {

    public static void main(String[] args) {

        EntityManagerFactory emf = null;

        try {
            System.out.println("Connecting to PostgreSQL...");

            emf = Persistence.createEntityManagerFactory("ConferencePU");

            System.out.println("================================");
            System.out.println("DATABASE CONNECTION SUCCESSFUL!");
            System.out.println("Hibernate is working correctly.");
            System.out.println("================================");

        } catch (Exception e) {

            System.out.println("DATABASE CONNECTION FAILED!");
            e.printStackTrace();

        } finally {

            if (emf != null && emf.isOpen()) {
                emf.close();
                System.out.println("Connection resources closed.");
            }
        }
    }
}
