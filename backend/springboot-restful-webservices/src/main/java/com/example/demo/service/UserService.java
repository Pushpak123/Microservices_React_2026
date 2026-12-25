package com.example.demo.service;

import com.example.demo.dto.UserDto;

import java.util.List;

public interface UserService {

    UserDto createUser(UserDto userDto);

    UserDto updateUser(Long userId,UserDto userDto);

    List<UserDto>getAllUsers();

    UserDto getUserById(Long userId);

    void deleteUser(Long userId);
}
