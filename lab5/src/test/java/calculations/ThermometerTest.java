package calculations;

import static org.junit.jupiter.api.Assertions.*;

import org.example.calculations.Thermometer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ThermometerTest {
    Thermometer thermometer;

    @BeforeEach
    void init() {
        thermometer = new Thermometer(-20, 50);
    }

    @Test
    void stateTesting() {
        thermometer.setCurrentTemp(10);

        assertNotNull(thermometer, "Thermometer should not be null");
        assertNotEquals(0, thermometer.getCurrentTemp(), "Current temp should not be 0");
        assertFalse(thermometer.isBelowZero(), "10 degrees is not below zero");

        thermometer.setCurrentTemp(-5);
        assertTrue(thermometer.isBelowZero(), "-5 degrees is below zero");

        Thermometer emptyThermometer = null;
        assertNull(emptyThermometer, "Thermometer should be null");
    }

    @Test
    void exceptionTesting() {
        Throwable exception = assertThrows(IllegalArgumentException.class,
                () -> thermometer.setCurrentTemp("0"));
        assertEquals("CurrentTemp must be an Integer.", exception.getMessage());
    }
}