package com.example.demo.controller;

import com.example.demo.dto.DepartmentDto;
import com.example.demo.service.DepartmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/departments")
public class DepartmentController {
    private DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping()
    public ResponseEntity<DepartmentDto>addDepartment(@RequestBody DepartmentDto departmentDto)
    {
        DepartmentDto savedDepartment=departmentService.addDepartment(departmentDto);
        return new ResponseEntity<>(savedDepartment, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartmentDto>getDepartment(@PathVariable("id")Long departmentId)
    {
        DepartmentDto departmentDto=departmentService.getDepartment(departmentId);
        return ResponseEntity.ok(departmentDto);
    }

    @GetMapping()
    public ResponseEntity<List<DepartmentDto>>getAllDepartments()
    {
        List<DepartmentDto>departmentDtos=departmentService.getAllDepartments();
        return ResponseEntity.ok(departmentDtos);
    }

    @PutMapping("{id}")
    public ResponseEntity<DepartmentDto> updateDepartment(@RequestBody DepartmentDto departmentDto,
                                                          @PathVariable("id") Long departmentId){
        DepartmentDto updateDepartment = departmentService.updateDepartment(departmentDto, departmentId);
        return ResponseEntity.ok(updateDepartment);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String>deleteDepartment(@PathVariable("id")Long departmentId)
    {
        departmentService.deleteDepartment(departmentId);
        return ResponseEntity.ok("Department deleted successfully");
    }



}
