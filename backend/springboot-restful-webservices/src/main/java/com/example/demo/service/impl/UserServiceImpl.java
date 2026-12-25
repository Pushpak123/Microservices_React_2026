package com.example.demo.service.impl;

import com.example.demo.dto.UserDto;
import com.example.demo.entity.User;
import com.example.demo.exception.EmailAlreadyExistsException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.mapper.AutoUserMapper;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {
    private UserRepository userRepository;

    @Override
    public UserDto createUser(UserDto userDto) {
        Optional<User>optionalUser=userRepository.findByEmail(userDto.getEmail());
        if(optionalUser.isPresent())
        {
            throw new EmailAlreadyExistsException("email already exists");
        }
       User user= AutoUserMapper.MAPPER.mapToUser(userDto);
        User savedUser=userRepository.save(user);
        UserDto savedUserDto=AutoUserMapper.MAPPER.mapToUserDto(savedUser);
        return savedUserDto;
    }

    @Override
    public UserDto updateUser(Long userId, UserDto userDto) {
        User user=userRepository.findById(userId).orElseThrow(()->
                new ResourceNotFoundException("User","id",userId)

        );
        user.setFirstName(userDto.getFirstName());
        user.setLastName(userDto.getLastName());
        user.setEmail(userDto.getEmail());
        User updateUser=userRepository.save(user);
        return AutoUserMapper.MAPPER.mapToUserDto(updateUser);
    }

    @Override
    public List<UserDto> getAllUsers() {
       List<User>users=userRepository.findAll();
        return users.stream().map((user) -> AutoUserMapper.MAPPER.mapToUserDto(user))
                .collect(Collectors.toList());
    }

    @Override
    public UserDto getUserById(Long userId) {
      User user=userRepository.findById(userId).orElseThrow(()->
          new ResourceNotFoundException("User","id",userId)

      );
      return AutoUserMapper.MAPPER.mapToUserDto(user);
    }

    @Override
    public void deleteUser(Long userId) {
        User user=userRepository.findById(userId).orElseThrow(()->
                new ResourceNotFoundException("User","id",userId)

        );
        userRepository.deleteById(userId);

    }
}
