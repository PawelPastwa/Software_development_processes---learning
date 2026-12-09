package com.example.tdd;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StudentGroup {

    private final String name;
    private final List<Student> students = new ArrayList<>();

    public StudentGroup(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Nazwa grupy studenckiej nie może być pusta.");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public List<Student> getStudents() {
        return Collections.unmodifiableList(students);
    }

    public void addStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student nie może być wartością null.");
        }
        boolean alreadyExists = students.stream()
                .anyMatch(s -> s.getIndexNumber().equals(student.getIndexNumber()));
        if (alreadyExists) {
            throw new IllegalArgumentException("Student o indeksie " + student.getIndexNumber() + " jest już w tej grupie.");
        }
        students.add(student);
    }

    public double calculateSubjectAverage(String subject) {
        return students.stream()
                .flatMap(student -> student.getGrades(subject).stream())
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);
    }
}