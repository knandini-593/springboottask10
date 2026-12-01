
package com.example.demo.Controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    List<Employee> employees = new ArrayList<>();

    public EmployeeController() {
        employees.add(new Employee(1, "Nandini", "IT", 35000));
        employees.add(new Employee(2, "Rahul", "HR", 30000));
        employees.add(new Employee(3, "Priya", "Finance", 40000));
    }

    // Display all employees
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employees;
    }

    // Retrieve employee by ID
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable int id) {
        for (Employee e : employees) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }

    // Add employee
    @PostMapping
    public String addEmployee(@RequestBody Employee employee) {
        employees.add(employee);
        return "Employee added successfully";
    }

    // Update employee salary
    @PutMapping("/{id}")
    public String updateSalary(@PathVariable int id, @RequestBody Employee newEmployee) {
        for (Employee e : employees) {
            if (e.getId() == id) {
                e.setSalary(newEmployee.getSalary());
                return "Employee salary updated successfully";
            }
        }
        return "Employee not found";
    }

    // Delete employee
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) {
        boolean removed = employees.removeIf(e -> e.getId() == id);
        return removed ? "Employee deleted successfully" : "Employee not found";
    }
}
