package com.bhaava.chatflow.service;

import com.bhaava.chatflow.common.core.exception.ResourceNotFoundException;
import com.bhaava.chatflow.common.core.exception.ValidationException;
import com.bhaava.chatflow.dto.User;
import com.bhaava.chatflow.dto.UserLoginRequest;
import com.bhaava.chatflow.dto.UserRegistrationRequest;
import com.bhaava.chatflow.repository.AuthRepository;
import com.bhaava.chatflow.util.ValidationUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthRepository authRepository;
    private final PasswordEncoder passwordEncoder;

    public void registerUser(UserRegistrationRequest request) {
        ValidationUtils.validateRegistrationRequest(request);

        if (authRepository.existsByEmailId(request.emailId())) {
            throw new ValidationException("Email already exists", request.emailId());
        }

        User user = mapToUser(request);
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setActive(true); // Default to active
        authRepository.save(user);
    }

    public void login(UserLoginRequest request) {
        var email = request.emailId();
        var userDetails = authRepository.findByEmailId(email)
                .orElseThrow(() -> new ResourceNotFoundException("user", email));

        if (!passwordEncoder.matches(request.password(), userDetails.getPassword())) {
            throw new ValidationException("Invalid credentials", request.emailId());
        }

        if (!userDetails.isActive()) {
            throw new ValidationException("User account is inactive", request.emailId());
        }
    }

    private User mapToUser(UserRegistrationRequest request) {
        User user = new User();
        user.setFirstName(request.firstName());
        user.setMiddleName(request.middleName());
        user.setLastName(request.lastName());
        user.setEmailId(request.emailId());
        user.setDisplayName(request.displayName());
        user.setDateOfBirth(request.dateOfBirth());
        user.setGender(request.gender());
        user.setAddress(request.address());
        user.setCity(request.city());
        user.setState(request.state());
        user.setCountry(request.country());
        user.setPhoneNumber(request.phoneNumber());
        return user;
    }
}
