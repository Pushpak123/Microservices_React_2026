package com.example.demo.controller;

import com.example.demo.dto.DepartmentDto;
import com.example.demo.service.DepartmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@Tag(
        name = "Department Service Department Controller",
        description = "Department Controller Exposes REST APIS For Department-Service"
)
@CrossOrigin
@RestController
@RequestMapping("/api/v1/departments")
@AllArgsConstructor
public class DepartmentController {
    private DepartmentService departmentService;

    @Operation(
            summary = "Save Department REST API",
            description = "Save Department REST APIS is Used to save department into database"
    )
    @ApiResponse(
            responseCode = "201",
            description = "HTTP STATUS 201 CREATED"
    )

    @PostMapping()
    public ResponseEntity<DepartmentDto>saveDepartment(@RequestBody DepartmentDto departmentDto)
    {
        DepartmentDto savedDepartment=departmentService.saveDepartment(departmentDto);
        return new ResponseEntity<>(savedDepartment, HttpStatus.CREATED);
    }
    @Operation(
            summary = "GET Department REST API",
            description = "GET Department REST APIS is Used to Get department Object From department database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP STATUS 200 SUCCESS"
    )

    @GetMapping("/{departmentCode}")
    public ResponseEntity<DepartmentDto>getDepartmentByCode(@PathVariable String departmentCode)
    {
        DepartmentDto departmentDto=departmentService.getDepartmentByCode(departmentCode);
        return ResponseEntity.ok(departmentDto);
    }


}
