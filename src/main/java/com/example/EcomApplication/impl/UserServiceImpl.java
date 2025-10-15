package com.example.EcomApplication.impl;

import com.example.EcomApplication.dto.AddressDto;
import com.example.EcomApplication.dto.UserRequest;
import com.example.EcomApplication.dto.UserResponse;
import com.example.EcomApplication.entity.Address;
import com.example.EcomApplication.entity.User;
import com.example.EcomApplication.repository.UserRepository;
import com.example.EcomApplication.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Override
    public List<UserResponse> fetchAllUsers() {
        return userRepository.findAll().stream()
                .map(this :: maptoUserResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void addUser(UserRequest userRequest) {
        User user = new User();
        mapToSAddUser(user, userRequest);
        userRepository.save(user);
    }

    @Override
    public Optional<UserResponse> fetchUser(Long id) {
        return userRepository.findById(id)
                .map(this :: maptoUserResponse);

    }

    @Override
    public boolean updateUser(Long id, UserRequest userRequest) {
       return userRepository.findById(id)
                .map(existingUser -> {
                    mapToSAddUser(existingUser, userRequest);
                    userRepository.save(existingUser);
                    return true;
                })
                .orElse(false);
    }

    private void mapToSAddUser(User user, UserRequest userRequest){

        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());
        user.setEmail(userRequest.getEmail());
        user.setPhoneNumber(userRequest.getPhoneNumber());

        if(userRequest.getAddress() != null){
            Address address = new Address();
            address.setStreet(userRequest.getAddress().getStreet());
            address.setCity(userRequest.getAddress().getCity());
            address.setState(userRequest.getAddress().getState());
            address.setCountry(userRequest.getAddress().getCountry());
            address.setZipcode(userRequest.getAddress().getZipcode());
            user.setAddress(address);
        }
    }

    private UserResponse maptoUserResponse(User user){
        UserResponse userResponse = new UserResponse();
        userResponse.setId(String.valueOf(user.getId()));
        userResponse.setFirstName(user.getFirstName());
        userResponse.setLastName(user.getLastName());
        userResponse.setEmail(user.getEmail());
        userResponse.setPhoneNumber(user.getPhoneNumber());
        userResponse.setRole(user.getRole());

        if(user.getAddress() != null){
            AddressDto addressDto = new AddressDto();
          addressDto.setCity(user.getAddress().getCity());
          addressDto.setState(user.getAddress().getState());
          addressDto.setCountry(user.getAddress().getCountry());
          addressDto.setZipcode(user.getAddress().getZipcode());
          userResponse.setAddressDto(addressDto);
        }
        return userResponse;
    }
}
