package com.example.StudentCourse.Product;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Arrays;
//@Getter
//@Setter
@Data

public class Register {
    private String name;
    private String email;
    @ToString.Exclude
     private String []Courses;

//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public String getEmail() {
//        return email;
//    }
//
//    public void setEmail(String email) {
//        this.email = email;
//    }
//
//    public String[] getCourses() {
//        return Courses;
//    }
//
//    public void setCourses(String[] courses) {
//        Courses = courses;
//    }
//
//    @Override
//    public String toString() {
//        return "Register{" +
//                "name='" + name + '\'' +
//                ", email='" + email + '\'' +
//                ", Courses=" + Arrays.toString(Courses) +
//                '}';
//    }
}
