package com.bhaava.chatflow.util;

import com.bhaava.chatflow.common.core.exception.ValidationException;
import com.bhaava.chatflow.dto.UserRegistrationRequest;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.time.Period;
import java.util.regex.Pattern;

public class ValidationUtils {

    private static final Pattern PASSWORD_PATTERN = Pattern.compile("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\\S+$).{8,}$");

    private ValidationUtils() {
        // Private constructor to hide the implicit public one
    }

    public static void validateRegistrationRequest(UserRegistrationRequest request) {
        if (!PASSWORD_PATTERN.matcher(request.password()).matches()) {
            throw new ValidationException("Password must contain at least 8 characters, including uppercase, lowercase, number and special character", request.emailId());
        }
        if (!request.password().equals(request.confirmPassword())) {
            throw new ValidationException("Password and confirm password do not match", request.emailId());
        }
        if (request.dateOfBirth() == null) {
            throw new ValidationException("Date of birth is required", request.emailId());
        }

        var age = Period.between(request.dateOfBirth(), LocalDate.now()).getYears();
        if (age < 13) {
            throw new ValidationException("User must be at least 13 years old", request.emailId());
        }

        if (request.phoneNumber().length() < 10) {
            throw new ValidationException("Invalid phone number", request.emailId());
        }
    }
}
