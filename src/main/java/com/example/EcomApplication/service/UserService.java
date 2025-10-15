package com.example.EcomApplication.service;

import com.example.EcomApplication.dto.UserRequest;
import com.example.EcomApplication.dto.UserResponse;
import com.example.EcomApplication.entity.User;
import java.util.List;
import java.util.Optional;

public interface UserService {
    List<UserResponse> fetchAllUsers();
    void addUser(UserRequest userRequest);
    Optional<UserResponse> fetchUser(Long id);

    boolean updateUser(Long id, UserRequest userRequest);
}