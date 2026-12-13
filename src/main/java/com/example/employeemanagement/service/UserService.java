package com.example.employeemanagement.service;

import com.example.employeemanagement.dto.UserRegistrationDTO;
import com.example.employeemanagement.entity.User;

public interface UserService {
    User registerUser(UserRegistrationDTO registrationDTO);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}
