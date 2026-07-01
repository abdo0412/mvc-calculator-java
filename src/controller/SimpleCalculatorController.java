package controller;

/**
 * SimpleCalculatorController - Controller for the Simple View.
 *
 * Coordinates interactions between SimpleView and CalculatorModel.
 * Registers listeners on the view; calls model methods; updates view with results.
 *
 * @author Student - based on Y. Baroudi's example
 */

import java.awt.event.*;
import model.CalculatorModel;
import view.SimpleView;

public class SimpleCalculatorController {

    private final SimpleView      view;
    private final CalculatorModel model;

    public SimpleCalculatorController(SimpleView view, CalculatorModel model) {
        this.view  = view;
        this.model = model;

        view.addAddListener(      new AddListener());
        view.addSubtractListener( new SubtractListener());
        view.addMultiplyListener( new MultiplyListener());
        view.addDivideListener(   new DivideListener());
        view.addClearListener(    e -> view.clearFields());
    }

    // ─── Inner listener classes ───────────────────────────────────────────────

    private class AddListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                model.add(view.getFirstNumber(), view.getSecondNumber());
                handleResult();
            } catch (NumberFormatException ex) {
                view.displayError("Please enter valid decimal numbers.");
            }
        }
    }

    private class SubtractListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                model.subtract(view.getFirstNumber(), view.getSecondNumber());
                handleResult();
            } catch (NumberFormatException ex) {
                view.displayError("Please enter valid decimal numbers.");
            }
        }
    }

    private class MultiplyListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                model.multiply(view.getFirstNumber(), view.getSecondNumber());
                handleResult();
            } catch (NumberFormatException ex) {
                view.displayError("Please enter valid decimal numbers.");
            }
        }
    }

    private class DivideListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                model.divide(view.getFirstNumber(), view.getSecondNumber());
                handleResult();
            } catch (NumberFormatException ex) {
                view.displayError("Please enter valid decimal numbers.");
            }
        }
    }

    // ─── Shared result handler ────────────────────────────────────────────────

    private void handleResult() {
        if (model.hasError()) {
            view.displayError(model.getErrorMessage());
        } else {
            view.setResult(model.getCalculationValue());
        }
    }
}
