package com.example.spring_TD4.validator;


import com.example.spring_TD4.exception.BadRequestException;
import com.example.spring_TD4.model.Student;

import java.util.List;

public class StudentValidator {

    public void validate(List<Student> students) {
        for (Student student : students) {
            if (student.getReference() == null || student.getReference().isBlank()) {
                throw new BadRequestException("Student reference cannot be null or empty");
            }
            if (student.getFirstName() == null || student.getFirstName().isBlank()) {
                throw new BadRequestException("Student firstName cannot be null or empty");
            }
            if (student.getLastName() == null || student.getLastName().isBlank()) {
                throw new BadRequestException("Student lastName cannot be null or empty");
            }
        }
    }
}