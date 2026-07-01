package model;

/**
 * CalculatorModel - The Model in the MVC pattern.
 *
 * Handles all business logic (calculations).
 * The model does NOT know the view exists.
 * It is shared by all three views (Simple, Binary, Scientific).
 *
 * @author Student - based on Y. Baroudi's example
 */
public class CalculatorModel {

    private double calculationValue;
    private String errorMessage = "";

    // ─── Basic Operations ────────────────────────────────────────────────────

    public void add(double a, double b) {
        errorMessage = "";
        calculationValue = a + b;
    }

    public void subtract(double a, double b) {
        errorMessage = "";
        calculationValue = a - b;
    }

    public void multiply(double a, double b) {
        errorMessage = "";
        calculationValue = a * b;
    }

    public void divide(double a, double b) {
        errorMessage = "";
        if (b == 0) {
            errorMessage = "Error: Division by zero is not allowed.";
            calculationValue = 0;
        } else {
            calculationValue = a / b;
        }
    }

    // ─── Scientific Operations ───────────────────────────────────────────────

    public void sine(double a) {
        errorMessage = "";
        calculationValue = Math.sin(Math.toRadians(a));
    }

    public void cosine(double a) {
        errorMessage = "";
        calculationValue = Math.cos(Math.toRadians(a));
    }

    public void tangent(double a) {
        errorMessage = "";
        if (Math.cos(Math.toRadians(a)) == 0) {
            errorMessage = "Error: tan is undefined at this angle.";
            calculationValue = 0;
        } else {
            calculationValue = Math.tan(Math.toRadians(a));
        }
    }

    public void squareRoot(double a) {
        errorMessage = "";
        if (a < 0) {
            errorMessage = "Error: Square root of a negative number is undefined.";
            calculationValue = 0;
        } else {
            calculationValue = Math.sqrt(a);
        }
    }

    public void power(double a, double b) {
        errorMessage = "";
        calculationValue = Math.pow(a, b);
    }

    public void logarithm(double a) {
        errorMessage = "";
        if (a <= 0) {
            errorMessage = "Error: Logarithm is undefined for non-positive numbers.";
            calculationValue = 0;
        } else {
            calculationValue = Math.log10(a);
        }
    }

    // ─── Getters ─────────────────────────────────────────────────────────────

    public double getCalculationValue() {
        return calculationValue;
    }

    public boolean hasError() {
        return !errorMessage.isEmpty();
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}
