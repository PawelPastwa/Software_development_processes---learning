package org.example.Human;

public class Teacher implements Human {
    private double employeeNumber;

    public Teacher(double employeeNumber) {
        this.employeeNumber = employeeNumber;
    }

    public double getEmploeeNumber() {
        return employeeNumber;
    }

    @Override
    public double getId() {
        return getEmploeeNumber();
    }
}
