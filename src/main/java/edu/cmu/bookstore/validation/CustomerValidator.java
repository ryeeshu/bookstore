package edu.cmu.bookstore.validation;

import edu.cmu.bookstore.exception.BadRequestException;
import edu.cmu.bookstore.model.request.CreateCustomerRequest;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

@Component
public class CustomerValidator {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    public void validateCreateRequest(CreateCustomerRequest request) {
        if (request == null) {
            throw new BadRequestException("Request body is required.");
        }

        validateUserId(request.getUserId());
        validateName(request.getName());
        validatePhone(request.getPhone());
        validateAddress(request.getAddress());
        validateCity(request.getCity());
        validateState(request.getState());
        validateZipcode(request.getZipcode());
    }

    public void validateCustomerId(Long id) {
        if (id == null || id <= 0) {
            throw new BadRequestException("Customer id must be a positive number.");
        }
    }

    public void validateUserIdQuery(String userId) {
        if (isBlank(userId)) {
            throw new BadRequestException("userId is required.");
        }

        if (!EMAIL_PATTERN.matcher(userId.trim()).matches()) {
            throw new BadRequestException("userId must be a valid email address.");
        }
    }

    private void validateUserId(String userId) {
        if (isBlank(userId)) {
            throw new BadRequestException("userId is required.");
        }

        if (!EMAIL_PATTERN.matcher(userId.trim()).matches()) {
            throw new BadRequestException("userId must be a valid email address.");
        }
    }

    private void validateName(String name) {
        if (isBlank(name)) {
            throw new BadRequestException("Name is required.");
        }
    }

    private void validatePhone(String phone) {
        if (isBlank(phone)) {
            throw new BadRequestException("Phone is required.");
        }
    }

    private void validateAddress(String address) {
        if (isBlank(address)) {
            throw new BadRequestException("Address is required.");
        }
    }

    private void validateCity(String city) {
        if (isBlank(city)) {
            throw new BadRequestException("City is required.");
        }
    }

    private void validateState(String state) {
        if (isBlank(state)) {
            throw new BadRequestException("State is required.");
        }

        if (!UsStates.isValid(state)) {
            throw new BadRequestException("State must be a valid 2-letter US abbreviation.");
        }
    }

    private void validateZipcode(String zipcode) {
        if (isBlank(zipcode)) {
            throw new BadRequestException("Zipcode is required.");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}