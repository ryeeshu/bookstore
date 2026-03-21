package edu.cmu.bookstore.validation;

import edu.cmu.bookstore.exception.BadRequestException;
import edu.cmu.bookstore.model.request.CreateBookRequest;
import edu.cmu.bookstore.model.request.UpdateBookRequest;
import edu.cmu.bookstore.util.PriceUtil;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class BookValidator {

    public void validateCreateRequest(CreateBookRequest request) {
        if (request == null) {
            throw new BadRequestException("Request body is required.");
        }

        validateIsbn(request.getIsbn());
        validateTitle(request.getTitle());
        validateAuthor(request.getAuthor());
        validateDescription(request.getDescription());
        validateGenre(request.getGenre());
        validatePrice(request.getPrice());
        validateQuantity(request.getQuantity());
    }

    public void validateUpdateRequest(UpdateBookRequest request) {
        if (request == null) {
            throw new BadRequestException("Request body is required.");
        }

        validateIsbn(request.getIsbn());
        validateTitle(request.getTitle());
        validateAuthor(request.getAuthor());
        validateDescription(request.getDescription());
        validateGenre(request.getGenre());
        validatePrice(request.getPrice());
        validateQuantity(request.getQuantity());
    }

    public void validatePathIsbn(String isbn) {
        if (isBlank(isbn)) {
            throw new BadRequestException("ISBN is required.");
        }
    }

    private void validateIsbn(String isbn) {
        if (isBlank(isbn)) {
            throw new BadRequestException("ISBN is required.");
        }
    }

    private void validateTitle(String title) {
        if (isBlank(title)) {
            throw new BadRequestException("Title is required.");
        }
    }

    private void validateAuthor(String author) {
        if (isBlank(author)) {
            throw new BadRequestException("Author is required.");
        }
    }

    private void validateDescription(String description) {
        if (isBlank(description)) {
            throw new BadRequestException("Description is required.");
        }
    }

    private void validateGenre(String genre) {
        if (isBlank(genre)) {
            throw new BadRequestException("Genre is required.");
        }
    }

    private void validatePrice(BigDecimal price) {
        if (price == null) {
            throw new BadRequestException("Price is required.");
        }

        if (price.compareTo(BigDecimal.ZERO) < 0) {
            throw new BadRequestException("Price must be non-negative.");
        }

        if (!PriceUtil.hasAtMostTwoDecimalPlaces(price)) {
            throw new BadRequestException("Price must have at most two decimal places.");
        }
    }

    private void validateQuantity(Integer quantity) {
        if (quantity == null) {
            throw new BadRequestException("Quantity is required.");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}