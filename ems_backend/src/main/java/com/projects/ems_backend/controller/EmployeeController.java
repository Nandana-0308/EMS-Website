package com.projects.ems_backend.controller;

import com.projects.ems_backend.dto.EmployeeDto;
import com.projects.ems_backend.entity.Employee;
import com.projects.ems_backend.services.EmployeeServices;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@AllArgsConstructor
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private EmployeeServices employeeServices;

    //Build add employee REST API
    @PostMapping
    public ResponseEntity<EmployeeDto>  createEmployee(@RequestBody EmployeeDto employeeDto){
      EmployeeDto savedEmployee=employeeServices.createEmployee(employeeDto);
      return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    //Build get Employee REST API
    @GetMapping("{id}")
    public  ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable("id") Long employeeId){
        EmployeeDto employeeDto=employeeServices.getEmployeeById(employeeId);
        return  ResponseEntity.ok(employeeDto);
    }

    //Build get all Employees REST API
    @GetMapping
    public ResponseEntity<List<EmployeeDto>> getAllEmployees(){
        List<EmployeeDto> employees =employeeServices.getAllEmployees();
        return  ResponseEntity.ok(employees);
    }

    //Build update  Employees REST API

    @PutMapping("{id}")
    public ResponseEntity<EmployeeDto> updateEmployee(@PathVariable("id") Long employeeId,
                                                      @RequestBody EmployeeDto updatedEmployee){
        EmployeeDto employeeDto =employeeServices.updateEmployee(employeeId,updatedEmployee);
        return  ResponseEntity.ok(employeeDto);
    }

    //Build delete Employees REST API

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable("id") Long employeeId){
        employeeServices.deleteEmployee(employeeId);
        return  ResponseEntity.ok("Employee deleted successfully...");
    }
}
