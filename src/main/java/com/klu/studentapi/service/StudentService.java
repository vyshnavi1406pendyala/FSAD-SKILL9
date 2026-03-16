package com.klu.studentapi.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.klu.studentapi.model.Student;

@Service
public class StudentService {

    private List<Student> students = new ArrayList<>();

    public StudentService() {

        students.add(new Student(1, "Rahul", "Java"));
        students.add(new Student(2, "Ananya", "Spring Boot"));
        students.add(new Student(3, "Kiran", "Cloud Computing"));
    }

    public Student getStudentById(int id) {

        for(Student s : students) {
            if(s.getId() == id) {
                return s;
            }
        }

        return null;
    }
}
