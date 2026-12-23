package com.manoj.EmployeeManagement.service;

import com.manoj.EmployeeManagement.model.Employee;
import com.manoj.EmployeeManagement.repo.EmployeeRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private EmployeeRepo repo;

    public EmployeeService(EmployeeRepo repo) {
        this.repo = repo;
    }

//    create employee
    public Employee createEmployee(Employee emp) {
        return repo.save(emp);
    }

//    get employee
    public List<Employee> getAllEmployee() {
        return repo.findAll();
    }

//    get employee by id
    public Employee getEmployeeId(long id) {
        return repo.findById(id).orElse(null);
    }

//    update employee by id
    public Employee updateEmployeeById(long id,Employee emp) {
        return repo.save(emp);
    }

//    update employee by object
    public Employee updateEmployee(Employee emp) {
        return repo.save(emp);
    }

//    delete employee by id
    public boolean deleteEmployeeById(long id) {
        repo.deleteById(id);
        return true;
    }

}
