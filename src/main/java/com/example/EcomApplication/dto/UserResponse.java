package com.example.EcomApplication.dto;

import com.example.EcomApplication.UserRole;
import lombok.Data;

@Data
public class UserResponse {
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private int phoneNumber;
    private UserRole role;
    private AddressDto addressDto;
}
