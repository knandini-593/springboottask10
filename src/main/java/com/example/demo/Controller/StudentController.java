
package com.example.demo.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
public class StudentController {

    @GetMapping("/student/{id}")
    public String studentById(@PathVariable int id) {
        return "Student ID: " + id;
    }
}
