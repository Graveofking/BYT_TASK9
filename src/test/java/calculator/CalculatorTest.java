package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Your tests for the Calculator class.
 * <p>
 * Write at least one test for every rule in the specification (the JavaDoc in Calculator.java).
 * Above every test, write a short comment explaining WHY you test this case.
 * I picked up the names so you can see what the tests should do.
 */
class CalculatorTest {

    private static final double DELTA = 1e-9;

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // Example "happy path" test: adding two positive numbers.
    @Test
    void addReturnsSumOfTwoPositiveNumbers() { // my teachers code ,didn't want to delete it
        assertEquals(5.0, calculator.add(2.0, 3.0), DELTA);
    }

    @ParameterizedTest
    @CsvSource({
            "2, 3, 5",
            "-2, -3, -5",
            "5, -2, 3",
            "0, 0, 0",
            "2.5, 1.5, 4"
    })
    void addReturnsCorrectSum(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b), DELTA);
    }

    @ParameterizedTest
    @CsvSource({
            "5, 3, 2",
            "3, 5, -2",
            "-5, -3, -2",
            "0, 0, 0",
            "5.5, 2.5, 3"
    })
    void subtractReturnsCorrectDifference(double a, double b, double expected) {
        assertEquals(expected, calculator.subtract(a, b), DELTA);
    }

    @Test
    void subtractSameNumbersReturnsZero() {
        assertEquals(0, calculator.subtract(7, 7), DELTA);
    }

    @ParameterizedTest
    @CsvSource({
            "3, 4, 12",
            "-3, 4, -12",
            "-3, -4, 12",
            "0, 100, 0",
            "2.5, 2, 5"
    })
    void multiplyReturnsCorrectProduct(double a, double b, double expected) {
        assertEquals(expected, calculator.multiply(a, b), DELTA);
    }

    @ParameterizedTest
    @CsvSource({
            "8, 2, 4",
            "7, 2, 3.5",
            "-8, 2, -4",
            "-8, -2, 4",
            "0, 5, 0"
    })
    void divideReturnsCorrectQuotient(double a, double b, double expected) {
        assertEquals(expected, calculator.divide(a, b), DELTA);
    }

    @Test
    void divideByZeroThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.divide(10, 0));
    }

    @ParameterizedTest
    @CsvSource({
            "2, 3, 8",
            "3, 2, 9",
            "5, 0, 1",
            "2, 1, 2",
            "10, 2, 100"
    })
    void powerReturnsCorrectPositivePower(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    @ParameterizedTest
    @CsvSource({
            "2, -1, 0.5",
            "2, -2, 0.25",
            "10, -1, 0.1"
    })
    void powerHandlesNegativeExponents(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    @Test
    void zeroToPositivePowerReturnsZero() {
        assertEquals(0, calculator.power(0, 3), DELTA);
    }

    @Test
    void zeroToNegativePowerThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.power(0, -1));
    }

    @Test
    void zeroToZeroThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.power(0, 0));
    }

    @ParameterizedTest
    @CsvSource({
            "-2, 2, 4",
            "-2, 3, -8",
            "-3, 2, 9"
    })
    void powerHandlesNegativeBases(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    @ParameterizedTest
    @CsvSource({
            "16, 4",
            "25, 5",
            "2, 1.4142135623730951",
            "0.25, 0.5"
    })
    void sqrtReturnsCorrectSquareRoot(double x, double expected) {
        assertEquals(expected, calculator.sqrt(x), DELTA);
    }

    @Test
    void sqrtOfZeroReturnsZero() {
        assertEquals(0, calculator.sqrt(0), DELTA);
    }

    @Test
    void sqrtOfNegativeNumberThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.sqrt(-1));
    }

    @ParameterizedTest
    @CsvSource({
            "0, 1",
            "1, 1",
            "2, 2",
            "3, 6",
            "5, 120",
            "10, 3628800"
    })
    void factorialReturnsCorrectValue(int n, long expected) {
        assertEquals(expected, calculator.factorial(n));
    }

    @Test
    void factorialOfNegativeNumberThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.factorial(-1));
    }

    @Test
    void factorialOverflowThrowsException() {
        assertThrows(ArithmeticException.class,
                () -> calculator.factorial(21));
    }

    @Test
    void addIsCommutative() {
        assertEquals(
                calculator.add(8, 3),
                calculator.add(3, 8),
                DELTA
        );
    }

    @Test
    void subtractPreservesArgumentOrder() {
        assertEquals(7, calculator.subtract(10, 3), DELTA);
        assertEquals(-7, calculator.subtract(3, 10), DELTA);
    }

    @Test
    void multiplyHandlesFractions() {
        assertEquals(0.125, calculator.multiply(0.5, 0.25), DELTA);
    }

    @Test
    void divideHandlesNegativeDivisor() {
        assertEquals(-3.5, calculator.divide(7, -2), DELTA);
    }

    @Test
    void divideHandlesTwoNegativeNumbers() {
        assertEquals(3.5, calculator.divide(-7, -2), DELTA);
    }

    @Test
    void dividePreservesArgumentOrder() {
        assertEquals(2, calculator.divide(8, 4), DELTA);
        assertEquals(0.5, calculator.divide(4, 8), DELTA);
    }

    @Test
    void powerHandlesOddAndEvenExponents() {
        assertEquals(-8, calculator.power(-2, 3), DELTA);
        assertEquals(16, calculator.power(-2, 4), DELTA);
    }

    @Test
    void powerHandlesNegativeBaseAndExponent() {
        assertEquals(-0.125, calculator.power(-2, -3), DELTA);
    }

    @Test
    void powerOfOneAlwaysReturnsOne() {
        assertEquals(1, calculator.power(1, 100), DELTA);
        assertEquals(1, calculator.power(1, -100), DELTA);
    }

    @Test
    void sqrtHandlesFractions() {
        assertEquals(0.5, calculator.sqrt(0.25), DELTA);
        assertEquals(0.1, calculator.sqrt(0.01), DELTA);
    }

    @Test
    void factorialOfTwentyDoesNotOverflow() {
        assertEquals(2432902008176640000L, calculator.factorial(20));
    }

    @Test
    void factorialOfTwentyOneOverflows() {
        assertThrows(ArithmeticException.class,
                () -> calculator.factorial(21));
    }
}
