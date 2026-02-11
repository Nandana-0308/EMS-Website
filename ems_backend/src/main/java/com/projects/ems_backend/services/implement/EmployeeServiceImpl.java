package com.projects.ems_backend.services.implement;

import com.projects.ems_backend.dto.EmployeeDto;
import com.projects.ems_backend.entity.Employee;
import com.projects.ems_backend.exception.ResourceNotFoundException;
import com.projects.ems_backend.mapper.EmployeeMapper;
import com.projects.ems_backend.repository.EmployeeRepo;
import com.projects.ems_backend.services.EmployeeServices;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeServices {

    private EmployeeRepo employeeRepo;

    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {

        Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
        Employee savedEmployee = employeeRepo.save(employee);
        return EmployeeMapper.mapToEmployeeDto(savedEmployee);
    }

    @Override
    public EmployeeDto getEmployeeById(Long employeeId) {
        Employee employee = employeeRepo.findById(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee is not exists with given id : " + employeeId)
                );
        return EmployeeMapper.mapToEmployeeDto(employee);
    }

    @Override
    public List<EmployeeDto> getAllEmployees() {
        List<Employee> employees = employeeRepo.findAll();
        return employees.stream().map((employee) -> EmployeeMapper.mapToEmployeeDto(employee))
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeDto updateEmployee(Long employeeId, EmployeeDto updatedemployee) {
       Employee employee =employeeRepo.findById(employeeId).orElseThrow(
               ()->new ResourceNotFoundException("Employee is not exists with given id : "+employeeId)
       );
       employee.setFirstName(updatedemployee.getFirstName());
       employee.setLastName(updatedemployee.getLastName());
       employee.setEmail(updatedemployee.getEmail());

       Employee updatedEmployeeObj=employeeRepo.save(employee);

        return EmployeeMapper.mapToEmployeeDto(updatedEmployeeObj);
    }

    @Override
    public void deleteEmployee(Long employeeId) {
        Employee employee=employeeRepo.findById(employeeId).orElseThrow(
                ()-> new ResourceNotFoundException("Employee is not exsists with given id : "+employeeId)
        );
        employeeRepo.deleteById(employeeId);
    }
}
