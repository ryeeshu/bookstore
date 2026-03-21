package edu.cmu.bookstore.controller;

import edu.cmu.bookstore.model.Customer;
import edu.cmu.bookstore.model.request.CreateCustomerRequest;
import edu.cmu.bookstore.service.CustomerService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for customer-related endpoints.
 *
 * This controller exposes APIs for creating customers and retrieving
 * customer information by internal identifier or user identifier.
 * Business logic is delegated to {@link CustomerService}.
 */
@RestController
@RequestMapping("/customers")
public class CustomerController {

    /**
     * Service layer dependency used for customer operations.
     */
    private final CustomerService customerService;

    /**
     * Constructs the controller with the required service dependency.
     *
     * @param customerService service used to manage customer operations
     */
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    /**
     * Creates a new customer.
     *
     * On successful creation, this endpoint returns:
     * - HTTP 201 Created
     * - a Location header pointing to the created resource
     * - the created customer in the response body
     *
     * @param request request payload containing customer creation data
     * @return response containing the created customer and Location header
     */
    @PostMapping
    public ResponseEntity<Customer> createCustomer(@RequestBody CreateCustomerRequest request) {
        Customer createdCustomer = customerService.createCustomer(request);

        // Add Location header so clients can directly access the created customer resource.
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.LOCATION, "/customers/" + createdCustomer.getId());

        return new ResponseEntity<>(createdCustomer, headers, HttpStatus.CREATED);
    }

    /**
     * Retrieves a customer by numeric identifier.
     *
     * @param id internal identifier of the requested customer
     * @return response containing the customer details
     */
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable("id") Long id) {
        Customer customer = customerService.getCustomerById(id);
        return ResponseEntity.ok(customer);
    }

    /**
     * Retrieves a customer by user identifier.
     *
     * This endpoint expects the user identifier as a query parameter,
     * for example: /customers?userId=sampleuser@gmail.com
     *
     * @param userId user identifier associated with the customer
     * @return response containing the customer details
     */
    @GetMapping
    public ResponseEntity<Customer> getCustomerByUserId(@RequestParam("userId") String userId) {
        Customer customer = customerService.getCustomerByUserId(userId);
        return ResponseEntity.ok(customer);
    }
}