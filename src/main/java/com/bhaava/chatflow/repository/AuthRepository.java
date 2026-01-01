package com.bhaava.chatflow.repository;

import com.bhaava.chatflow.dto.User;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;
import java.util.UUID;

public interface AuthRepository extends CrudRepository<User, UUID> {

    Optional<User> findByEmailId(String emailId);
    
    boolean existsByEmailId(String emailId);

}
