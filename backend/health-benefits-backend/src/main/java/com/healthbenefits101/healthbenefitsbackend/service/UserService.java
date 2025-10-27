package com.healthbenefits101.healthbenefitsbackend.service;

import com.healthbenefits101.healthbenefitsbackend.dto.UserDto;

import java.util.List;
import java.util.UUID;

public interface UserService {
    UserDto createUser(UserDto userDto);

    UserDto getUserbyId(UUID id);

    UserDto getUserbyEmail(String email);

    List<UserDto> getAllUsers();

    UserDto updateUser(UUID userId, UserDto updatedUser);

    void deleteUser(UUID userId);
}
