package calculator;

public class Calculator {

    private double lastResult;
    private String history;

    public Calculator() {
        this.lastResult = 0;
        this.history = "";
    }

    public double add(double a, double b) {
        lastResult = a + b;
        logHistory(a, "+", b, lastResult);
        return lastResult;
    }

    public double subtract(double a, double b) {
        lastResult = a - b;
        logHistory(a, "-", b, lastResult);
        return lastResult;
    }

    public double multiply(double a, double b) {
        lastResult = a * b;
        logHistory(a, "*", b, lastResult);
        return lastResult;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Error: Division by zero is not allowed.");
        }
        lastResult = a / b;
        logHistory(a, "/", b, lastResult);
        return lastResult;
    }

    public double modulus(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Error: Modulus by zero is not allowed.");
        }
        lastResult = a % b;
        logHistory(a, "%", b, lastResult);
        return lastResult;
    }

    public double power(double base, double exponent) {
        lastResult = Math.pow(base, exponent);
        logHistory(base, "^", exponent, lastResult);
        return lastResult;
    }

    public double squareRoot(double a) {
        if (a < 0) {
            throw new ArithmeticException("Error: Cannot compute square root of a negative number.");
        }
        lastResult = Math.sqrt(a);
        history += String.format("√%.4f = %.4f%n", a, lastResult);
        return lastResult;
    }

    public double getLastResult() {
        return lastResult;
    }

    public String getHistory() {
        return history.isEmpty() ? "No calculations yet." : history;
    }

    public void clearHistory() {
        history = "";
        lastResult = 0;
    }

    private void logHistory(double a, String op, double b, double result) {
        history += String.format("%.4f %s %.4f = %.4f%n", a, op, b, result);
    }
}