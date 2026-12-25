package com.example.demo.controller;

import com.example.demo.dto.UserDto;
import com.example.demo.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Tag(
        name = "CRUD Rest APIs For User Resource ",
        description = "CRUD REST API FOR Create User,Update User,Get User,Get All Users,Delete User"
)
@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/users")
public class UserController {

    private UserService userService;

    @Operation(
            summary = "GET User By Id Rest API",
            description = "GET User By Id Rest API is used to get perticular user from the database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP STATUS 200 IS OK"
    )
    @GetMapping("/{id}")
    public ResponseEntity<UserDto>getUserById(@PathVariable("id")Long userId)
    {
        UserDto userDto=userService.getUserById(userId);
        return ResponseEntity.ok(userDto);
    }
    @Operation(
            summary = "GET ALL User Rest API",
            description = "GET ALL User Rest API is used to get all user from the database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP STATUS 200 IS OK"
    )

    @GetMapping()
    public ResponseEntity<List<UserDto>>getAllUsers()
    {
        List<UserDto>userDto=userService.getAllUsers();
        return ResponseEntity.ok(userDto);
    }

    @Operation(
            summary = "Create User Rest API",
            description = "Create User Rest API is Used to saved user into database"
    )
    @ApiResponse(
            responseCode = "201",
            description = "HTTP STATUS 201 CREATED"
    )
    @PostMapping()
    public ResponseEntity<UserDto>createUser(@Valid @RequestBody UserDto userDto)
    {
        UserDto savedUser=userService.createUser(userDto);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }
    @Operation(
            summary = "Update User Rest API",
            description = "Update User Rest API is used to update perticular user from the database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP STATUS 200 IS OK"
    )
    @PutMapping("/{id}")
    public ResponseEntity<UserDto>updateUser(@PathVariable("id")Long userId,@Valid @RequestBody UserDto userDto)
    {
        UserDto updateUser=userService.updateUser(userId,userDto);
        return ResponseEntity.ok(updateUser);
    }

    @Operation(
            summary = "Delete User Rest API",
            description = "Delete User Rest API is used to delete perticular user from the database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP STATUS 200 IS OK"
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<String>deleteUser(@PathVariable("id")Long userId)
    {
        userService.deleteUser(userId);
        return ResponseEntity.ok("user deleted successfully");
    }
}
