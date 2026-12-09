package org.example.calculations;

public class Thermometer {
    int minTemp;
    int maxTemp;
    int currentTemp;

    public Thermometer(int minTemp, int maxTemp) {
        this.minTemp = minTemp;
        this.maxTemp = maxTemp;
    }

    public static Thermometer createInstance(int minTemp, int maxTemp) {
        return new Thermometer(minTemp, maxTemp);
    }

    public int getCurrentTemp() { return currentTemp; }

    public void setCurrentTemp(int currentTemp) { this.currentTemp = currentTemp; }

    public void setCurrentTemp(String temp) {
        throw new IllegalArgumentException("CurrentTemp must be an Integer.");
    }

    public int addDegrees(int degrees) {
        currentTemp += degrees;
        return currentTemp;
    }

    public int subtractDegrees(int degrees) {
        currentTemp -= degrees;
        return currentTemp;
    }

    public boolean isBelowZero() {
        return currentTemp < 0;
    }
}