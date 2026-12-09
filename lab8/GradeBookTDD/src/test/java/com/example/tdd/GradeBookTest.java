package com.example.tdd;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class GradeBookTest {

    private GradeBook gradeBook;

    @BeforeEach
    void setUp() {
        gradeBook = new GradeBook("Procesy wytwarzania oprogramowania");
    }

    @Test
    @DisplayName("Schemat Zadania 8.1: utworzenie studenta, dodanie do dziennika i pobranie")
    void givenNewStudent_whenAddedToGradeBook_thenCanBeRetrieved() {
        Student student = new Student("s1001", "Jan", "Kowalski");

        gradeBook.addStudent(student);

        Student retrieved = gradeBook.getStudent("s1001");
        assertNotNull(retrieved);
        assertEquals("Jan", retrieved.getFirstName());
        assertEquals("Kowalski", retrieved.getLastName());
    }

    @Test
    @DisplayName("Schemat Zadania 8.1: dodanie ocen i obliczenie średniej dla jednego studenta")
    void givenStudentWithGrades_whenCalculateStudentAverage_thenReturnCorrectAverage() {
        Student student = new Student("s1001", "Anna", "Nowak");
        gradeBook.addStudent(student);

        gradeBook.addGrade("s1001", 4.0);
        gradeBook.addGrade("s1001", 5.0);

        double average = gradeBook.calculateStudentAverage("s1001");
        assertEquals(4.5, average, 0.001);
    }

    @Test
    @DisplayName("Schemat Zadania 8.1: obliczenie średniej ocen dla całej grupy studenckiej")
    void givenStudentGroupWithGrades_whenCalculateGroupAverage_thenReturnCorrectAverage() {
        gradeBook.createGroup("1ID11A");
        Student s1 = new Student("s1001", "Jan", "Kowalski");
        Student s2 = new Student("s1002", "Anna", "Nowak");

        gradeBook.addStudentToGroup(s1, "1ID11A");
        gradeBook.addStudentToGroup(s2, "1ID11A");

        gradeBook.addGrade("s1001", 4.0);
        gradeBook.addGrade("s1001", 5.0); // średnia s1 = 4.5
        gradeBook.addGrade("s1002", 3.0);
        gradeBook.addGrade("s1002", 4.0); // średnia s2 = 3.5

        double groupAverage = gradeBook.calculateGroupAverage("1ID11A");
        assertEquals(4.0, groupAverage, 0.001);
    }


    @Test
    @DisplayName("Przypadek brzegowy: liczenie średniej dla studenta bez ocen zwraca 0.0")
    void givenStudentWithoutGrades_whenCalculateAverage_thenReturnZero() {
        Student student = new Student("s1003", "Piotr", "Zieliński");
        gradeBook.addStudent(student);

        assertEquals(0.0, gradeBook.calculateStudentAverage("s1003"), 0.001);
    }

    @Test
    @DisplayName("Przypadek brzegowy: liczenie średniej dla grupy bez ocen zwraca 0.0")
    void givenGroupWithoutGrades_whenCalculateGroupAverage_thenReturnZero() {
        gradeBook.createGroup("1ID12B");
        gradeBook.addStudentToGroup(new Student("s1004", "Ewa", "Wiśniewska"), "1ID12B");

        assertEquals(0.0, gradeBook.calculateGroupAverage("1ID12B"), 0.001);
    }

    @Test
    @DisplayName("Przypadek brzegowy: dodanie studenta do nieistniejącej grupy rzuca wyjątek")
    void givenNonExistentGroup_whenAddStudentToGroup_thenThrowException() {
        Student student = new Student("s1005", "Tomasz", "Wójcik");

        assertThrows(IllegalArgumentException.class,
                () -> gradeBook.addStudentToGroup(student, "NIEISTNIEJACA_GRUPA"));
    }

    @Test
    @DisplayName("Przypadek brzegowy: dodanie studenta do nieistniejącego dziennika rzuca wyjątek")
    void givenNullGradeBook_whenAddStudent_thenThrowException() {
        Student student = new Student("s1006", "Katarzyna", "Kamińska");

        assertThrows(IllegalArgumentException.class,
                () -> GradeBook.addStudentToGradeBook(null, student));
    }

    @Test
    @DisplayName("Przypadek brzegowy: pobranie nieistniejącego studenta rzuca wyjątek")
    void givenUnknownIndex_whenGetStudent_thenThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> gradeBook.getStudent("s9999"));
    }

    @Test
    @DisplayName("Przypadek brzegowy: ocena spoza skali 2.0-5.0 rzuca wyjątek")
    void givenInvalidGrade_whenAddGrade_thenThrowException() {
        gradeBook.addStudent(new Student("s1007", "Marek", "Lewandowski"));

        assertThrows(IllegalArgumentException.class, () -> gradeBook.addGrade("s1007", 6.0));
        assertThrows(IllegalArgumentException.class, () -> gradeBook.addGrade("s1007", 1.5));
    }


    @Test
    @DisplayName("Zadanie dodatkowe: średnia z konkretnego przedmiotu oraz średnia całkowita ze wszystkich przedmiotów")
    void givenStudentWithMultipleSubjects_whenCalculateSubjectAndOverallAverages_thenReturnCorrectValues() {
        Student student = new Student("s2001", "Michał", "Kaczmarek");
        gradeBook.addStudent(student);

        gradeBook.addGrade("s2001", "Procesy wytwarzania oprogramowania", 5.0);
        gradeBook.addGrade("s2001", "Procesy wytwarzania oprogramowania", 4.0); // średnia PWO = 4.5
        gradeBook.addGrade("s2001", "Bazy danych", 3.0);
        gradeBook.addGrade("s2001", "Bazy danych", 4.0); // średnia BD = 3.5

        assertEquals(4.5, gradeBook.calculateStudentAverage("s2001", "Procesy wytwarzania oprogramowania"), 0.001);
        assertEquals(3.5, gradeBook.calculateStudentAverage("s2001", "Bazy danych"), 0.001);
        assertEquals(0.0, gradeBook.calculateStudentAverage("s2001", "Sieci komputerowe"), 0.001);
        assertEquals(4.0, gradeBook.calculateStudentOverallAverage("s2001"), 0.001);
    }
}