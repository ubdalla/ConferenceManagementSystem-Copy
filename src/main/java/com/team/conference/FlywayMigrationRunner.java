package com.team.conference;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

import org.flywaydb.core.Flyway;

/**
 * Runs Flyway migrations.
 *
 * For the existing database:
 * - Flyway baselines the current schema at version 1.
 * - V1 is not executed against existing tables.
 * - V2 is then applied.
 *
 * Keep flyway-local.properties private and do not commit it.
 */
public class FlywayMigrationRunner {

    public static void main(String[] args) {
        Path configPath = Path.of("flyway-local.properties");

        if (!Files.exists(configPath)) {
            System.err.println("Missing flyway-local.properties in the project root.");
            System.err.println("Create it using flyway-local.properties.example.");
            return;
        }

        Properties properties = new Properties();

        try (InputStream input = Files.newInputStream(configPath)) {
            properties.load(input);

            String url = properties.getProperty("flyway.url");
            String user = properties.getProperty("flyway.user");
            String password = properties.getProperty("flyway.password");

            if (url == null || user == null || password == null
                    || password.isBlank()
                    || password.equals("YOUR_DATABASE_PASSWORD")) {
                throw new IllegalStateException(
                        "Set flyway.url, flyway.user, and your real local flyway.password.");
            }

            Flyway flyway = Flyway.configure()
                    .dataSource(url, user, password)
                    .locations("classpath:db/migration")
                    .baselineOnMigrate(true)
                    .baselineVersion("1")
                    .load();

            var result = flyway.migrate();

            System.out.println("Flyway migration completed.");
            System.out.println("Migrations executed: " + result.migrationsExecuted);
            System.out.println("Schema version: " + result.targetSchemaVersion);
        } catch (Exception ex) {
            System.err.println("Flyway migration failed: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}
