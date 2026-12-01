
package com.example.demo.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
public class EmployeeController {

    @GetMapping("/employee/{id}")
    public String employeeDetails(@PathVariable int id,
                                  @RequestParam String department) {
        return "Employee ID: " + id + " Department: " + department;
    }
}
