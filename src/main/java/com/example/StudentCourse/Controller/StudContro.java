package com.example.StudentCourse.Controller;

import com.example.StudentCourse.Product.Register;
import com.example.StudentCourse.Service.StudentServ;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudContro {
    @Autowired
    private StudentServ studentService;

    @PostMapping("/register")
    public String register(@RequestBody Register register) {
        return studentService.registerStudent(register);
    }
    @GetMapping("/view")
    public List<Register> viewAllStudents() {
        return studentService.getAllStudents();
    }

    @DeleteMapping("/delete")
    public String deleteStudent(@RequestParam String email) {
        return studentService.deleteStudentByEmail(email);
    }
}