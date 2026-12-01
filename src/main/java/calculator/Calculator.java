package calculator;

/**
 * A simple calculator. I changed the comments so the code was looking readable to me.
 */
public class Calculator {

    /**
     * Returns the sum of a and b.
     */
    public double add(double a, double b) {
        return a + b;
    }

    /**
     * Returns the difference: a minus b.
     */
    public double subtract(double a, double b) {
        return a - b;
    }

    /**
     * Returns the product of a and b.
     */
    public double multiply(double a, double b) {
        return a * b;
    }

    /**
     * Returns the quotient: a divided by b.
     */
    public double divide(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }

        return a / b;
    }

    /**
     * Returns base raised to the integer power exponent.
     */
    public double power(double base, int exponent) {

        if (base == 0 && exponent <= 0) {
            throw new IllegalArgumentException(
                    "Zero cannot be raised to zero or a negative power"
            );
        }

        return Math.pow(base, exponent);
    }

    /**
     * Returns the square root of x.
     */
    public double sqrt(double x) {

        if (x < 0) {
            throw new IllegalArgumentException(
                    "Cannot calculate square root of a negative number"
            );
        }

        return Math.sqrt(x);
    }

    /**
     * Returns the factorial n! = 1 * 2 * ... * n.
     */
    public long factorial(int n) {

        if (n < 0) {
            throw new IllegalArgumentException(
                    "Factorial is not defined for negative numbers"
            );
        }

        long result = 1;

        for (int i = 1; i <= n; i++) {
            if (result > Long.MAX_VALUE / i) {
                throw new ArithmeticException("Factorial overflow");
            }

            result *= i;
        }

        return result;
    }
}