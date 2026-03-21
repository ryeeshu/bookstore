package edu.cmu.bookstore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Bookstore Spring Boot application.
 *
 * This class bootstraps the Spring application context and starts
 * the embedded web server used to serve the bookstore API.
 */
@SpringBootApplication
public class BookstoreApplication {

    /**
     * Starts the Bookstore application.
     *
     * @param args command-line arguments passed at application startup
     */
    public static void main(String[] args) {
        SpringApplication.run(BookstoreApplication.class, args);
    }
}