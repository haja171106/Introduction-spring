package com.example.spring_TD4.controller;

import com.example.spring_TD4.exception.BadRequestException;
import com.example.spring_TD4.model.Student;
import com.example.spring_TD4.service.StudentService;
import com.example.spring_TD4.validator.StudentValidator;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    private final StudentService studentService = new StudentService();
    private final StudentValidator studentValidator = new StudentValidator();

    @GetMapping("/welcome")
    public String welcome(@RequestParam(name = "name") String name) {
        return "Welcome " + name;
    }

    @PostMapping("/students")
    public ResponseEntity<?> createStudents(@RequestBody List<Student> students) {
        try {
            studentValidator.validate(students);
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(studentService.saveAll(students));
        } catch (BadRequestException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }

    @GetMapping("/students")
    public ResponseEntity<?> getStudents(@RequestHeader(name = "Accept") String header) {
        if (header != null && !header.equals("text/plain")) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Format not supported");
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(studentService.getAll()
                        .stream()
                        .map(Student::getFirstName)
                        .toList());
    }
}