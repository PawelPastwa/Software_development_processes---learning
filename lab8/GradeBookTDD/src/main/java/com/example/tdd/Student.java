package com.example.tdd;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Student {

    private final String indexNumber;
    private final String firstName;
    private final String lastName;
    private final Map<String, List<Double>> gradesBySubject = new HashMap<>();

    public Student(String indexNumber, String firstName, String lastName) {
        if (isBlank(indexNumber) || isBlank(firstName) || isBlank(lastName)) {
            throw new IllegalArgumentException("Numer indeksu, imię i nazwisko studenta nie mogą być puste.");
        }
        this.indexNumber = indexNumber;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getIndexNumber() {
        return indexNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void addGrade(String subject, double grade) {
        if (isBlank(subject)) {
            throw new IllegalArgumentException("Nazwa przedmiotu nie może być pusta.");
        }
        if (grade < 2.0 || grade > 5.0) {
            throw new IllegalArgumentException("Ocena musi mieścić się w przedziale od 2.0 do 5.0.");
        }
        gradesBySubject.computeIfAbsent(subject, key -> new ArrayList<>()).add(grade);
    }

    public List<Double> getGrades(String subject) {
        List<Double> grades = gradesBySubject.get(subject);
        return grades == null ? Collections.emptyList() : Collections.unmodifiableList(grades);
    }

    public double calculateSubjectAverage(String subject) {
        List<Double> grades = gradesBySubject.get(subject);
        if (grades == null || grades.isEmpty()) {
            return 0.0;
        }
        return grades.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);
    }

    public double calculateOverallAverage() {
        return gradesBySubject.values().stream()
                .flatMap(List::stream)
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " (" + indexNumber + ")";
    }
}