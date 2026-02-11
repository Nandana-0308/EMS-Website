package com.projects.ems_backend.services;

import com.projects.ems_backend.dto.EmployeeDto;

import java.util.List;

public interface EmployeeServices {
EmployeeDto createEmployee(EmployeeDto employeeDto);
EmployeeDto getEmployeeById(Long employeeId);
List<EmployeeDto> getAllEmployees();
EmployeeDto updateEmployee(Long employeeId,EmployeeDto updatedemployee);
void deleteEmployee(Long employeeId);
}
