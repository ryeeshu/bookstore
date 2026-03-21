package edu.cmu.bookstore.controller;

import edu.cmu.bookstore.model.Book;
import edu.cmu.bookstore.model.BookDetailsResponse;
import edu.cmu.bookstore.model.BookResponse;
import edu.cmu.bookstore.model.request.CreateBookRequest;
import edu.cmu.bookstore.model.request.UpdateBookRequest;
import edu.cmu.bookstore.service.BookService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for book-related endpoints.
 *
 * This controller handles creation, update, and retrieval of books.
 * It delegates the business logic to {@link BookService} and converts
 * domain objects into API response models.
 */
@RestController
@RequestMapping("/books")
public class BookController {

    /**
     * Service layer dependency used for book operations.
     */
    private final BookService bookService;

    /**
     * Constructs the controller with the required service dependency.
     *
     * @param bookService service used to manage book operations
     */
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    /**
     * Creates a new book.
     *
     * On successful creation, this endpoint returns:
     * - HTTP 201 Created
     * - a Location header pointing to the created resource
     * - the created book in the response body
     *
     * @param request request payload containing book creation data
     * @return response containing the created book and Location header
     */
    @PostMapping
    public ResponseEntity<BookResponse> createBook(@RequestBody CreateBookRequest request) {
        Book createdBook = bookService.createBook(request);

        // Add Location header so clients can directly access the created resource.
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.LOCATION, "/books/" + createdBook.getIsbn());

        return new ResponseEntity<>(BookResponse.fromBook(createdBook), headers, HttpStatus.CREATED);
    }

    /**
     * Updates an existing book identified by ISBN.
     *
     * @param isbn ISBN of the book to update
     * @param request request payload containing updated book fields
     * @return response containing the updated book
     */
    @PutMapping("/{isbn}")
    public ResponseEntity<BookResponse> updateBook(@PathVariable("isbn") String isbn,
                                                   @RequestBody UpdateBookRequest request) {
        Book updatedBook = bookService.updateBook(isbn, request);
        return ResponseEntity.ok(BookResponse.fromBook(updatedBook));
    }

    /**
     * Retrieves a book by ISBN using the primary path format.
     *
     * @param isbn ISBN of the requested book
     * @return response containing detailed information about the book
     */
    @GetMapping("/{isbn}")
    public ResponseEntity<BookDetailsResponse> getBookByIsbn(@PathVariable("isbn") String isbn) {
        Book book = bookService.getBookByIsbn(isbn);
        return ResponseEntity.ok(BookDetailsResponse.fromBook(book));
    }

    /**
     * Retrieves a book by ISBN using an alternative route.
     *
     * This endpoint provides an additional access pattern for clients
     * while returning the same book details as the primary lookup route.
     *
     * @param isbn ISBN of the requested book
     * @return response containing detailed information about the book
     */
    @GetMapping("/isbn/{isbn}")
    public ResponseEntity<BookDetailsResponse> getBookByAlternativePath(@PathVariable("isbn") String isbn) {
        Book book = bookService.getBookByIsbn(isbn);
        return ResponseEntity.ok(BookDetailsResponse.fromBook(book));
    }
}