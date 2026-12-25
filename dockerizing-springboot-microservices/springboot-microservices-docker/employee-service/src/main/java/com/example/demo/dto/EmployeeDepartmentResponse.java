package com.example.demo.dto;

public record EmployeeDepartmentResponse(
        EmployeeDto employee,
        DepartmentDto department,
        OrganizationDto organization
) {
}
