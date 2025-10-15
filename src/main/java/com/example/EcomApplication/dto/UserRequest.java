package com.example.EcomApplication.dto;

import com.example.EcomApplication.UserRole;
import lombok.Data;

@Data
public class UserRequest {
    private String firstName;
    private String lastName;
    private String email;
    private int phoneNumber;
    private AddressDto address;
}
