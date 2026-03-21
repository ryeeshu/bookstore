package edu.cmu.bookstore.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for service health and status endpoints.
 *
 * This controller provides a lightweight endpoint that can be used
 * to verify that the application is running and able to serve requests.
 */
@RestController
public class StatusController {

    /**
     * Returns a simple plain-text health response.
     *
     * This endpoint is useful for quick status checks, deployment
     * verification, and automated health monitoring.
     *
     * @return HTTP 200 response containing the text "OK"
     */
    @GetMapping(value = "/status", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> getStatus() {
        // Return a simple success response indicating that the service is up.
        return ResponseEntity.ok("OK");
    }
}