package com.bhaava.chatflow.repository;

import com.bhaava.chatflow.dto.User;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface AuthRepository extends CrudRepository<User, UUID> {

    public User findByEmailIdAndPassword(String emailId, String password);

}
