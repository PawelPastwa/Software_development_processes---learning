package org.example.FlightOperations;

public class TurnRight implements FlightOperations {
    private double angle;
    private double direction;

    public double getAngle() {
        return angle;
    }

    public void setAngle(double angle) {
        this.angle = angle;
    }

    public double getDirection() {
        return direction;
    }

    public void setDirection(double direction) {
        this.direction = direction;
    }

    @Override
    public void execute() {
        this.direction = this.direction + this.angle;
    }
}
