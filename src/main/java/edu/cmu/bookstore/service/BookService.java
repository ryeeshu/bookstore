package edu.cmu.bookstore.service;

import edu.cmu.bookstore.exception.BadRequestException;
import edu.cmu.bookstore.exception.ConflictException;
import edu.cmu.bookstore.exception.NotFoundException;
import edu.cmu.bookstore.model.Book;
import edu.cmu.bookstore.model.request.CreateBookRequest;
import edu.cmu.bookstore.model.request.UpdateBookRequest;
import edu.cmu.bookstore.repository.BookRepository;
import edu.cmu.bookstore.validation.BookValidator;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final BookValidator bookValidator;
    private final LlmService llmService;

    public BookService(BookRepository bookRepository,
                       BookValidator bookValidator,
                       LlmService llmService) {
        this.bookRepository = bookRepository;
        this.bookValidator = bookValidator;
        this.llmService = llmService;
    }

    public Book createBook(CreateBookRequest request) {
        bookValidator.validateCreateRequest(request);

        String isbn = request.getIsbn().trim();

        if (bookRepository.existsByIsbn(isbn)) {
            throw new ConflictException("This ISBN already exists in the system.");
        }

        Book book = new Book();
        book.setIsbn(isbn);
        book.setTitle(request.getTitle().trim());
        book.setAuthor(request.getAuthor().trim());
        book.setDescription(request.getDescription().trim());
        book.setGenre(request.getGenre().trim());
        book.setPrice(request.getPrice());
        book.setQuantity(request.getQuantity());
        book.setSummary(null);

        bookRepository.insertBook(book);

        try {
            String summary = llmService.generateSummary(book);
            if (summary != null && !summary.trim().isEmpty()) {
                bookRepository.updateSummary(book.getIsbn(), summary);
            }
        } catch (Exception ignored) {
            // POST should still succeed even if LLM fails.
        }

        return book;
    }

    public Book updateBook(String pathIsbn, UpdateBookRequest request) {
        bookValidator.validatePathIsbn(pathIsbn);
        bookValidator.validateUpdateRequest(request);

        String trimmedPathIsbn = pathIsbn.trim();
        String bodyIsbn = request.getIsbn().trim();

        if (!trimmedPathIsbn.equals(bodyIsbn)) {
            throw new BadRequestException("ISBN in path and body must match.");
        }

        Book existingBook = bookRepository.findByIsbn(trimmedPathIsbn)
                .orElseThrow(() -> new NotFoundException("Book not found."));

        existingBook.setTitle(request.getTitle().trim());
        existingBook.setAuthor(request.getAuthor().trim());
        existingBook.setDescription(request.getDescription().trim());
        existingBook.setGenre(request.getGenre().trim());
        existingBook.setPrice(request.getPrice());
        existingBook.setQuantity(request.getQuantity());

        bookRepository.updateBook(existingBook);

        return bookRepository.findByIsbn(trimmedPathIsbn)
                .orElseThrow(() -> new NotFoundException("Book not found."));
    }

    public Book getBookByIsbn(String isbn) {
        bookValidator.validatePathIsbn(isbn);

        Book book = bookRepository.findByIsbn(isbn.trim())
                .orElseThrow(() -> new NotFoundException("Book not found."));

        if (book.getSummary() == null || book.getSummary().trim().isEmpty()) {
            try {
                String summary = llmService.generateSummary(book);
                if (summary != null && !summary.trim().isEmpty()) {
                    bookRepository.updateSummary(book.getIsbn(), summary);
                    book.setSummary(summary);
                }
            } catch (Exception ignored) {
                // GET should still succeed even if LLM fails.
            }
        }

        return book;
    }
}