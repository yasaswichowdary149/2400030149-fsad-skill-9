package com.example.studentapi.controller;

import com.example.studentapi.exception.InvalidInputException;
import com.example.studentapi.exception.StudentNotFoundException;
import com.example.studentapi.model.Student;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping(value = "/student", produces = MediaType.APPLICATION_JSON_VALUE)
public class StudentController {

    private static final Map<Integer, Student> STUDENT_STORE = new HashMap<>();

    static {
        STUDENT_STORE.put(1, new Student(1, "Alice Hurley", "alice.hurley@example.edu"));
        STUDENT_STORE.put(2, new Student(2, "Brian Chen", "brian.chen@example.edu"));
        STUDENT_STORE.put(3, new Student(3, "Carla Singh", "carla.singh@example.edu"));
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable("id") String idStr) {
        int id;
        try {
            id = Integer.parseInt(idStr);
        } catch (NumberFormatException ex) {
            throw new InvalidInputException("Student ID must be a number");
        }

        Student student = STUDENT_STORE.get(id);
        if (student == null) {
            throw new StudentNotFoundException("No student found with id " + id);
        }

        return student;
    }
}
