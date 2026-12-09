package calculations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.DynamicTest.dynamicTest;

import java.util.Arrays;
import java.util.stream.Stream;

import org.example.calculations.Calculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class CalculatorTest {
    Calculator calculator;

    @BeforeEach
    void init() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("Addition test")
    void testAdd() {
        assertEquals(7, calculator.add(2, 5), "Addition should work");
    }

    @Test
    @DisplayName("Subtraction test")
    void testSubtract() {
        assertEquals(3, calculator.subtract(8, 5), "Subtraction should work");
    }

    @TestFactory
    Stream<DynamicTest> testDifferentDivisions() {
        int[][] data = new int[][] {{6, 2, 3}, {10, 5, 2}, {4, 1, 4}};
        Stream<DynamicTest> standardTests = Arrays.stream(data).map(entry -> {
            int val1 = entry[0];
            int val2 = entry[1];
            int result = entry[2];
            return dynamicTest(val1 + " / " + val2 + " = " + result,
                    () -> assertEquals(result, calculator.divide(val1, val2)));
        });

        DynamicTest exceptionTest = dynamicTest("Divide by zero exception",
                () -> assertThrows(ArithmeticException.class, () -> calculator.divide(5, 0)));

        return Stream.concat(standardTests, Stream.of(exceptionTest));
    }

    @ParameterizedTest
    @CsvSource({ "10, 5, 50", "2, 3, 6", "0, 5, 0" })
    void testMultiplyWithCsv(int firstArg, int secondArg, int expectedResult) {
        assertEquals(expectedResult, calculator.multiply(firstArg, secondArg));
    }
}