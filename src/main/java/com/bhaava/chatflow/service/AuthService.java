package com.bhaava.chatflow.service;

import com.bhaava.chatflow.common.core.exception.ResourceNotFoundException;
import com.bhaava.chatflow.dto.User;
import com.bhaava.chatflow.repository.AuthRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

@Service
public class AuthService {

    @Autowired
    private AuthRepository authRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void registerUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        authRepository.save(user);
    }

    public void login(User user) {
        String email = user.getEmailId();
        String password = passwordEncoder.encode(user.getPassword());
        User userDetails = authRepository.findByEmailIdAndPassword(email, password);
        if(ObjectUtils.isEmpty(userDetails)) {
           throw new ResourceNotFoundException("user", email);
        }
    }

}
