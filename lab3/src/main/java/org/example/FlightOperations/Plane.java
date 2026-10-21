package org.example.FlightOperations;

import java.security.InvalidParameterException;

public class Plane {
    public void fly(FlightOperations operation) {
        if (operation == null) {
            throw new InvalidParameterException("Can not perform operation");
        }

        operation.execute();
    }
}
