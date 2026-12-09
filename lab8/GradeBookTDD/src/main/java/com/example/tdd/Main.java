package com.example.tdd;

public class Main {

    public static void main(String[] args) {
        GradeBook gradeBook = new GradeBook("Procesy wytwarzania oprogramowania");
        gradeBook.createGroup("1ID11A");

        Student s1 = new Student("s1001", "Jan", "Kowalski");
        Student s2 = new Student("s1002", "Anna", "Nowak");

        gradeBook.addStudentToGroup(s1, "1ID11A");
        gradeBook.addStudentToGroup(s2, "1ID11A");

        Student fetched = gradeBook.getStudent("s1001");
        System.out.println("Pobrano studenta z dziennika: " + fetched);

        gradeBook.addGrade("s1001", 4.5);
        gradeBook.addGrade("s1001", 5.0);
        gradeBook.addGrade("s1002", 3.5);
        gradeBook.addGrade("s1002", 4.0);

        System.out.printf("Średnia %s (PWO): %.2f%n", fetched, gradeBook.calculateStudentAverage("s1001"));

        System.out.printf("Średnia grupy 1ID11A (PWO): %.2f%n", gradeBook.calculateGroupAverage("1ID11A"));

        gradeBook.addGrade("s1001", "Bazy danych", 4.0);
        System.out.printf("Średnia %s (Bazy danych): %.2f%n", fetched, gradeBook.calculateStudentAverage("s1001", "Bazy danych"));
        System.out.printf("Średnia całkowita %s: %.2f%n", fetched, gradeBook.calculateStudentOverallAverage("s1001"));
    }
}