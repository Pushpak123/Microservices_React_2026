package com.example.demo.controller;

import com.example.demo.dto.EmployeeDto;
import com.example.demo.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.HTML;
import java.util.List;

@RestController
@RequestMapping("/api/v1/departments")
public class EmployeeController {

    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/{departmentId}/employees")
    public ResponseEntity<EmployeeDto>addEmployee(@PathVariable Long departmentId,@RequestBody EmployeeDto employeeDto)
    {
        EmployeeDto savedEmployee=employeeService.addEmployee(departmentId,employeeDto);
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    @GetMapping("/{departmentId}/employees/{employeeId}")
    public ResponseEntity<EmployeeDto>getDepartment(@PathVariable Long departmentId,@PathVariable Long employeeId)
    {
        EmployeeDto employeeDto=employeeService.getEmployeeById(departmentId,employeeId);
        return ResponseEntity.ok(employeeDto);
    }
    @GetMapping("/{departmentId}/employees")
        public ResponseEntity<List<EmployeeDto>>getAllEmployeesByDepartmentId(@PathVariable Long departmentId)
    {
        List<EmployeeDto>employees=employeeService.getAllEmployeesByDepartmentId(departmentId);
        return ResponseEntity.ok(employees);
    }

    @PutMapping("/{departmentId}/employees/{employeeId}")
    public ResponseEntity<EmployeeDto>updateEmployee(@PathVariable Long departmentId,@PathVariable Long employeeId,@RequestBody EmployeeDto employeeDto)
    {
        EmployeeDto updateEmployee=employeeService.updateEmployee(departmentId,employeeId,employeeDto);
        return ResponseEntity.ok(updateEmployee);
    }

    @DeleteMapping("/{departmentId}/employees/{employeeId}")
    public ResponseEntity<String>deleteEmployee(@PathVariable Long departmentId,@PathVariable Long employeeId)
    {
        employeeService.deleteEmployee(departmentId,employeeId);
        return ResponseEntity.ok("employee deleted successfully");
    }
}
