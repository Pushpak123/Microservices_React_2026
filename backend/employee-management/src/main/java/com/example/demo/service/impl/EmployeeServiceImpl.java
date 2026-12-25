package com.example.demo.service.impl;

import com.example.demo.dto.EmployeeDto;
import com.example.demo.entity.Department;
import com.example.demo.entity.Employee;
import com.example.demo.exception.BadRequestException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.DepartmentRepository;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.service.EmployeeService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRepository employeeRepository;
    private DepartmentRepository departmentRepository;
    private ModelMapper modelMapper;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository, ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public EmployeeDto addEmployee(Long departmentId, EmployeeDto employeeDto) {

        Department department=departmentRepository.findById(departmentId)
                .orElseThrow(()->new ResourceNotFoundException("Departments not exists with mention departmentId:"+departmentId));

        Employee employee=modelMapper.map(employeeDto,Employee.class);

        employee.setDepartment(department);

        Employee savedEmployee=employeeRepository.save(employee);
        EmployeeDto savedEmployeeDto=modelMapper.map(savedEmployee,EmployeeDto.class);
        savedEmployeeDto.setDepartmentId(departmentId);
        return savedEmployeeDto;

    }

    @Override
    public EmployeeDto getEmployeeById(Long departmentId, Long employeeId) {
        Department department=departmentRepository.findById(departmentId)
                .orElseThrow(()->new ResourceNotFoundException("Departments not exists with mention departmentId:"+departmentId));

        Employee employee=employeeRepository.findById(employeeId)
                .orElseThrow(()->new ResourceNotFoundException("Employee not available with id:"+employeeId));

        if(!employee.getDepartment().getId().equals(department.getId()))
        {
            throw  new BadRequestException("this employee does not belong to department with id:"+departmentId);

        }

        EmployeeDto employeeDto = modelMapper.map(employee,EmployeeDto.class);
        employeeDto.setDepartmentId(employee.getDepartment().getId());
        return employeeDto;
    }

    @Override
    public List<EmployeeDto> getAllEmployeesByDepartmentId(Long departmentId) {
        Department department=departmentRepository.findById(departmentId)
                .orElseThrow(()->new ResourceNotFoundException("Departments not exists with mention departmentId:"+departmentId));

       List<Employee>employees=employeeRepository.findByDepartmentId(departmentId);
      return employees.stream().map((employee)->modelMapper.map(employee,EmployeeDto.class))
               .collect(Collectors.toList());

    }

    @Override
    public EmployeeDto updateEmployee(Long departmentId, Long employeeId, EmployeeDto employeeDto) {
        Department department=departmentRepository.findById(departmentId)
                .orElseThrow(()->new ResourceNotFoundException("Departments not exists with mention departmentId:"+departmentId));

        Employee employee=employeeRepository.findById(employeeId)
                .orElseThrow(()->new ResourceNotFoundException("Employee not available with id:"+employeeId));

        if(!employee.getDepartment().getId().equals(department.getId()))
        {
            throw  new BadRequestException("this employee does not belong to department with id:"+departmentId);

        }
        employee.setFirstName(employeeDto.getFirstName());
        employee.setLastName(employeeDto.getLastName());
        employee.setEmail(employeeDto.getEmail());

        Employee updateEmployee=employeeRepository.save(employee);
        EmployeeDto savedEmployeeDto=modelMapper.map(updateEmployee,EmployeeDto.class);
        savedEmployeeDto.setDepartmentId(departmentId);
        return savedEmployeeDto;

    }

    @Override
    public void deleteEmployee(Long departmentId, Long employeeId) {
        Department department=departmentRepository.findById(departmentId)
                .orElseThrow(()->new ResourceNotFoundException("Departments not exists with mention departmentId:"+departmentId));

        Employee employee=employeeRepository.findById(employeeId)
                .orElseThrow(()->new ResourceNotFoundException("Employee not available with id:"+employeeId));

        if(!employee.getDepartment().getId().equals(department.getId()))
        {
            throw  new BadRequestException("this employee does not belong to department with id:"+departmentId);

        }

        employeeRepository.delete(employee);

    }
}
