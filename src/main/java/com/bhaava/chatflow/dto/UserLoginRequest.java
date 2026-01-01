package com.bhaava.chatflow.dto;

import jakarta.validation.constraints.NotBlank;

public record UserLoginRequest(
    @NotBlank(message = "Email is required")
    String emailId,

    @NotBlank(message = "Password is required")
    String password
) {}
