package com.example.demo.service;

import com.example.demo.dto.DepartmentDto;

import java.util.List;

public interface DepartmentService {
    DepartmentDto addDepartment(DepartmentDto departmentDto);

    DepartmentDto getDepartment(Long departmentId);

    List<DepartmentDto>getAllDepartments();

    DepartmentDto updateDepartment(DepartmentDto departmentDto,Long id);

    void deleteDepartment(Long departmentId);
}
