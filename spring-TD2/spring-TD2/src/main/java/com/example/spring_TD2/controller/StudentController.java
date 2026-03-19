package com.example.spring_TD2.controller;

import com.example.spring_TD2.model.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class StudentController {
    private final List<Student> students = new ArrayList<>();


    @GetMapping("/welcome")
    public String welcome(@RequestParam("name") String name) {
        return "Welcome " + name;
    }

    @PostMapping(value = "/students",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.TEXT_PLAIN_VALUE)
    public String addStudents(@RequestBody List<Student> newStudents) {

        students.addAll(newStudents);

        return students.stream()
                .map(s -> s.getFirstName() + " " + s.getLastName())
                .collect(Collectors.joining("\n"));
    }


    @GetMapping(value = "/students", produces = {MediaType.TEXT_PLAIN_VALUE, "application/json"})
    public ResponseEntity<String> getStudents(
            @RequestHeader(value = "Accept", defaultValue = "text/plain") String acceptHeader) {

        if ("text/plain".equals(acceptHeader) || acceptHeader.contains("text/plain")) {
            if (students.isEmpty()) {
                return ResponseEntity.ok("Aucun étudiant enregistré.");
            }

            String names = students.stream()
                    .map(s -> s.getFirstName() + " " + s.getLastName())
                    .collect(Collectors.joining("\n"));

            return ResponseEntity.ok(names);
        }
        else {
            return ResponseEntity
                    .status(HttpStatus.NOT_ACCEPTABLE)
                    .body("Format non supporté");
        }
    }
}
