package com.example;

import java.util.Date;
import java.util.List;
import java.util.logging.Logger;

/*
 * Copyright (C) 2021,2022
 * by Lublin University of Technology.
 * All rights reserved.
 * Released under the terms
 * of the GNU General Public License version 2 or later.
 */
public class Student {

    private String studentName;
    private int studentIndex;
    private Logger logger;

    Student(String studentName, int studentIndex) {
        this.studentName = studentName;
        this.studentIndex = studentIndex;
        logger.info("Student: " + studentName + " created.");
    }

    /**
     * This method publishes results based on date
     *
     * @param date date from when results should be published
     * @return List of Result entities
     * @since 16.0
     */
    public List<Mark> publishStudentMarks(Date date, int studentIndex) {
        // Logika biznesowa
        return null;
    }

    public Student setStudentPromotion(Student student, Lecture lecture) {
        // Logika biznesowa
        return student;
    }

    public Student getFifthYearStudent() {
        // Logika biznesowa
        return new Student("", 0);
    }

    public void graduateStudent() {
        // Logika biznesowa
    }

    // TODO: this method should be extended Feature 10.1
    public void checkStudentAbsence() {
        // Logika biznesowa
    }
}