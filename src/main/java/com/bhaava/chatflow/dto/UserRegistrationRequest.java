package com.bhaava.chatflow.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record UserRegistrationRequest(
    @NotBlank(message = "First name is required")
    String firstName,

    String middleName,

    @NotBlank(message = "Last name is required")
    String lastName,

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    String emailId,

    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must be at least 8 characters")
    String password,

    @NotBlank(message = "Confirm Password is required")
    @Size(min = 8, message = "Confirm Password must be at least 8 characters")
    String confirmPassword,

    String displayName,

    @Past(message = "Date of birth must be in the past")
    LocalDate dateOfBirth,

    Gender gender,
    String address,
    String city,
    String state,
    String country,

    @NotNull(message = "Phone number is required")
    String phoneNumber
) {}
