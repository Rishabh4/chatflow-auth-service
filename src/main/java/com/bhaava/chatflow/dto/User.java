package com.bhaava.chatflow.dto;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "users")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(updatable = false, nullable = false)
    private UUID userId;
    private String firstName;
    private String middleName;
    private String lastName;

    @Column(nullable = false, unique = true)
    private String emailId;

    @Column(nullable = false)
    private String password;
    private String displayName;
    private LocalDate dateOfBirth;
    private Gender gender;
    private String address;
    private String city;
    private String state;
    private String country;

    @Column(nullable = false)
    private Long phoneNumber;

    @Column(nullable = false)
    private boolean isActive;
}
