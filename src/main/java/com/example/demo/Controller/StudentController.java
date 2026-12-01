
package com.example.demo.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class StudentController {

    @GetMapping("/student")
    public String student() {
        return "Student ID: 101, Name: K. Nandini, Department: CSE";
    }

    @GetMapping("/student/name")
    public String studentName() {
        return "K. Nandini";
    }

    @GetMapping("/student/department")
    public String department() {
        return "Computer Science and Engineering";
    }
}
