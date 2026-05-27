//package com.example.employee_service.controller;
//
//public class EmployeeController {
//
//}
package com.example.employee_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.employee_service.model.Employee;
import com.example.employee_service.repository.EmployeeRepository;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeRepository repository;

    // Add Employee
    @PostMapping
    public Employee addEmployee(@RequestBody Employee emp) {
        return repository.save(emp);
    }

    // Get Employee by ID
    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable int id) {
        return repository.findById(id).orElse(null);
    }

    // Get All Employees (optional but useful)
    @GetMapping
    public java.util.List<Employee> getAllEmployees() {
        return repository.findAll();
    }
}