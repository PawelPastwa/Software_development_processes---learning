package com.example.tdd;

import java.util.LinkedHashMap;
import java.util.Map;

public class GradeBook {

    public static final String DEFAULT_SUBJECT = "Procesy wytwarzania oprogramowania";

    private final String defaultSubject;
    private final Map<String, Student> students = new LinkedHashMap<>();
    private final Map<String, StudentGroup> groups = new LinkedHashMap<>();

    public GradeBook() {
        this(DEFAULT_SUBJECT);
    }

    public GradeBook(String defaultSubject) {
        if (defaultSubject == null || defaultSubject.trim().isEmpty()) {
            throw new IllegalArgumentException("Nazwa przedmiotu nie może być pusta.");
        }
        this.defaultSubject = defaultSubject;
    }

    public static void addStudentToGradeBook(GradeBook gradeBook, Student student) {
        if (gradeBook == null) {
            throw new IllegalArgumentException("Dziennik zajęć nie istnieje.");
        }
        gradeBook.addStudent(student);
    }

    public StudentGroup createGroup(String groupName) {
        if (groups.containsKey(groupName)) {
            throw new IllegalArgumentException("Grupa już istnieje: " + groupName);
        }
        StudentGroup group = new StudentGroup(groupName);
        groups.put(groupName, group);
        return group;
    }

    public StudentGroup getGroup(String groupName) {
        StudentGroup group = groups.get(groupName);
        if (group == null) {
            throw new IllegalArgumentException("Grupa o podanej nazwie nie istnieje: " + groupName);
        }
        return group;
    }

    public void addStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student nie może być wartością null.");
        }
        if (students.containsKey(student.getIndexNumber())) {
            throw new IllegalArgumentException("Student o podanym indeksie już istnieje w dzienniku: " + student.getIndexNumber());
        }
        students.put(student.getIndexNumber(), student);
    }

    public void addStudentToGroup(Student student, String groupName) {
        StudentGroup group = getGroup(groupName);
        if (!students.containsKey(student.getIndexNumber())) {
            addStudent(student);
        }
        group.addStudent(student);
    }

    public Student getStudent(String indexNumber) {
        Student student = students.get(indexNumber);
        if (student == null) {
            throw new IllegalArgumentException("Nie znaleziono studenta o indeksie: " + indexNumber);
        }
        return student;
    }

    public void addGrade(String indexNumber, double grade) {
        addGrade(indexNumber, defaultSubject, grade);
    }

    public void addGrade(String indexNumber, String subject, double grade) {
        Student student = getStudent(indexNumber);
        student.addGrade(subject, grade);
    }

    public double calculateStudentAverage(String indexNumber) {
        return calculateStudentAverage(indexNumber, defaultSubject);
    }

    public double calculateStudentAverage(String indexNumber, String subject) {
        Student student = getStudent(indexNumber);
        return student.calculateSubjectAverage(subject);
    }

    public double calculateStudentOverallAverage(String indexNumber) {
        Student student = getStudent(indexNumber);
        return student.calculateOverallAverage();
    }

    public double calculateGroupAverage(String groupName) {
        return calculateGroupAverage(groupName, defaultSubject);
    }

    public double calculateGroupAverage(String groupName, String subject) {
        StudentGroup group = getGroup(groupName);
        return group.calculateSubjectAverage(subject);
    }
}