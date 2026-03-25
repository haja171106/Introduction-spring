package com.example.spring_TD4.service;

import com.example.spring_TD4.model.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentService {

    private final List<Student> students = new ArrayList<>();

    public List<Student> saveAll(List<Student> newStudents) {
        students.addAll(newStudents);
        return students;
    }

    public List<Student> getAll() {
        return students;
    }
}