package org.example.Human;

public class Student implements Human {
    private double index;

    public Student(double index) {
        this.index = index;
    }

    public double getIndex() {
        return index;
    }

    @Override
    public double getId() {
        return getIndex();
    }
}
