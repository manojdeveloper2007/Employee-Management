package com.manoj.EmployeeManagement.controller;

import com.manoj.EmployeeManagement.model.Employee;
import com.manoj.EmployeeManagement.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class EmployeeController {

    private final EmployeeService service;

//    constructor injection
    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

//    create a new employee
    @PostMapping("/create")
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee emp) {
        Employee e = service.createEmployee(emp);
        return ResponseEntity.status(HttpStatus.OK).body(e);
    }

    //Get All students
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployee() {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(service.getAllEmployee());
    }

//    get employee by id
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable long id) {
        Employee emp = service.getEmployeeId(id);
        if (emp.equals(null)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(emp);
    }

//    update employee by id
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployeeById(@PathVariable long id,@RequestBody Employee emp) {
        return ResponseEntity.status(HttpStatus.OK).body(service.updateEmployeeById(id,emp));
    }

//    delete employee by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteEmployeeById(@PathVariable long id) {
        if (service.deleteEmployeeById(id)) {
            return ResponseEntity.status(HttpStatus.ACCEPTED).build();
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }
}
