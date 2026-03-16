package com.klu.studentapi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.studentapi.exception.InvalidInputException;
import com.klu.studentapi.exception.StudentNotFoundException;
import com.klu.studentapi.model.Student;
import com.klu.studentapi.service.StudentService;

@RestController
public class StudentController {

    @Autowired
    StudentService service;

    @GetMapping("/student/{id}")
    public Student getStudent(@PathVariable int id) {

        if(id <= 0) {
            throw new InvalidInputException("Student ID must be positive");
        }

        Student student = service.getStudentById(id);

        if(student == null) {
            throw new StudentNotFoundException("Student with ID " + id + " not found");
        }

        return student;
    }
}
