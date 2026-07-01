package controller;

/**
 * ScientificCalculatorController - Controller for the Scientific View.
 *
 * Handles both binary operations (+,-,*,/, x^y) and
 * unary scientific operations (sin, cos, tan, sqrt, log).
 *
 * @author Student - based on Y. Baroudi's example
 */

import java.awt.event.*;
import model.CalculatorModel;
import view.ScientificView;

public class ScientificCalculatorController {

    private final ScientificView   view;
    private final CalculatorModel  model;

    public ScientificCalculatorController(ScientificView view, CalculatorModel model) {
        this.view  = view;
        this.model = model;

        // Basic binary operations
        view.addAddListener(      e -> binaryOp("add"));
        view.addSubtractListener( e -> binaryOp("subtract"));
        view.addMultiplyListener( e -> binaryOp("multiply"));
        view.addDivideListener(   e -> binaryOp("divide"));
        view.addPowerListener(    e -> binaryOp("power"));

        // Unary scientific operations (Number 1 only)
        view.addSinListener(  e -> unaryOp("sin"));
        view.addCosListener(  e -> unaryOp("cos"));
        view.addTanListener(  e -> unaryOp("tan"));
        view.addSqrtListener( e -> unaryOp("sqrt"));
        view.addLogListener(  e -> unaryOp("log"));

        view.addClearListener(e -> view.clearFields());
    }

    // ─── Operation dispatchers ────────────────────────────────────────────────

    private void binaryOp(String op) {
        try {
            double a = view.getFirstNumber();
            double b = view.getSecondNumber();
            switch (op) {
                case "add"      -> model.add(a, b);
                case "subtract" -> model.subtract(a, b);
                case "multiply" -> model.multiply(a, b);
                case "divide"   -> model.divide(a, b);
                case "power"    -> model.power(a, b);
            }
            handleResult();
        } catch (NumberFormatException ex) {
            view.displayError("Please enter valid numbers in both fields.");
        }
    }

    private void unaryOp(String op) {
        try {
            double a = view.getFirstNumber();
            switch (op) {
                case "sin"  -> model.sine(a);
                case "cos"  -> model.cosine(a);
                case "tan"  -> model.tangent(a);
                case "sqrt" -> model.squareRoot(a);
                case "log"  -> model.logarithm(a);
            }
            handleResult();
        } catch (NumberFormatException ex) {
            view.displayError("Please enter a valid number in Number 1.");
        }
    }

    private void handleResult() {
        if (model.hasError()) {
            view.displayError(model.getErrorMessage());
        } else {
            view.setResult(model.getCalculationValue());
        }
    }
}
