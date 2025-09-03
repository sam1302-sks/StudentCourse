package com.example.StudentCourse.Service;

import com.example.StudentCourse.Product.Register;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentServ {
    private final List<Register> studentList = new ArrayList<>();

    public String registerStudent(Register register) {
        studentList.add(register);
        return "Thank you, " + register.getName() +
                "! You selected: " + String.join(", ", register.getCourses()) +
                ". Confirmation sent to: " + register.getEmail();
    }

    public List<Register> getAllStudents() {
        return new ArrayList<>(studentList);
    }

    public String deleteStudentByEmail(String email) {
        List<Register> toRemove = studentList.stream()
                .filter(student -> student.getEmail().equals(email))
                .collect(Collectors.toList());

        if (toRemove.isEmpty()) {
            return "No student found with email: " + email;
        }

        studentList.removeAll(toRemove);
        return "Student with email " + email + " deleted successfully. Remaining students: " + studentList.size();
    }
}