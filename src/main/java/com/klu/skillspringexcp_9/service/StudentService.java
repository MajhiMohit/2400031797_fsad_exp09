package com.klu.skillspringexcp_9.service;

import com.klu.skillspringexcp_9.exception.StudentNotFoundException;
import com.klu.skillspringexcp_9.model.Student;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class StudentService {

    private static Map<Integer, Student> studentMap = new HashMap<>();

    static {
        studentMap.put(1, new Student(1, "Mohit", "CSE"));
        studentMap.put(2, new Student(2, "Rahul", "ECE"));
    }

    public Student getStudentById(int id) {
        Student student = studentMap.get(id);

        if (student == null) {
            throw new StudentNotFoundException("Student ID " + id + " not found");
        }

        return student;
    }
}