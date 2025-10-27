package com.healthbenefits101.healthbenefitsbackend.mapper;

import com.healthbenefits101.healthbenefitsbackend.dto.UserDto;
import com.healthbenefits101.healthbenefitsbackend.entity.User;

public class UserMapper {
    public static UserDto mapToUserDto(User user) {
        return new UserDto(
                user.getId(),
                user.getAuthProvider(),
                user.getAuthSub(),
                user.getEmail(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }
    public static User mapToUser(UserDto userDto) {
        return new User(
                userDto.getId(),
                userDto.getAuthProvider(),
                userDto.getAuthSub(),
                userDto.getEmail(),
                userDto.getCreatedAt(),
                userDto.getUpdatedAt()
        );

    }
}
