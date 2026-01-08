package it.project.progettobackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main application class for the D&D Project Backend.
 * <p>
 * This class serves as the entry point for the Spring Boot application.
 * It handles the initialization and configuration of the application context.
 * The application provides REST APIs for managing D&D campaigns, characters,
 * items, spells, and user authentication.
 * </p>
 */
@SpringBootApplication
public class ProgettoBackendApplication {

    /**
     * Main method that starts the Spring Boot application.
     *
     * @param args command line arguments passed to the application
     */
    public static void main(String[] args) {
        SpringApplication.run(ProgettoBackendApplication.class, args);
    }

}
