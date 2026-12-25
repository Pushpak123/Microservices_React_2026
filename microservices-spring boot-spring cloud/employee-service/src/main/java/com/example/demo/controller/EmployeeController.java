package com.example.demo.controller;

import com.example.demo.dto.APIResponseDto;
import com.example.demo.dto.EmployeeDto;
import com.example.demo.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@Tag(
        name = "Employee Service Employee Controller",
        description = "Employee Controller Exposes REST APIS For Employee-Service"
)
@CrossOrigin
@RestController
@RequestMapping("/api/v1/employees")
@AllArgsConstructor
public class EmployeeController {
    private EmployeeService employeeService;
    @Operation(
            summary = "Save Employee REST API",
            description = "Save Employee REST APIS is Used to save Employee into database"
    )
    @ApiResponse(
            responseCode = "201",
            description = "HTTP STATUS 201 CREATED"
    )

    @PostMapping()
    public ResponseEntity<EmployeeDto>saveEmployee(@RequestBody EmployeeDto employeeDto)
    {
        EmployeeDto savedEmployee=employeeService.saveEmployee(employeeDto);
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    @Operation(
            summary = "GET Employee REST API",
            description = "GET Employee REST APIS is Used to Get particular employee Object From employee database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP STATUS 200 SUCCESS"
    )
    @GetMapping("/{employeeId}")
    public ResponseEntity<APIResponseDto>getEmployeeById(@PathVariable Long employeeId)
    {
        APIResponseDto apiResponseDto=employeeService.getEmployeeById(employeeId);
        return ResponseEntity.ok(apiResponseDto);
    }
}
