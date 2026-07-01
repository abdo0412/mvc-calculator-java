package controller;

/**
 * BinaryCalculatorController - Controller for the Binary View.
 *
 * Converts binary strings from the view to decimal doubles,
 * calls the shared model, then converts the result back to binary
 * and updates the view.
 *
 * @author Student - based on Y. Baroudi's example
 */

import java.awt.event.*;
import model.CalculatorModel;
import view.BinaryView;

public class BinaryCalculatorController {

    private final BinaryView      view;
    private final CalculatorModel model;

    public BinaryCalculatorController(BinaryView view, CalculatorModel model) {
        this.view  = view;
        this.model = model;

        view.addAddListener(      new AddListener());
        view.addSubtractListener( new SubtractListener());
        view.addMultiplyListener( new MultiplyListener());
        view.addDivideListener(   new DivideListener());
        view.addClearListener(    e -> view.clearFields());
    }

    // ─── Helper: parse binary string to long ──────────────────────────────────

    private long parseBinary(String s) throws NumberFormatException {
        if (s == null || s.isEmpty()) throw new NumberFormatException("Empty input");
        return Long.parseLong(s, 2);
    }

    private long[] getInputs() throws NumberFormatException {
        String b1 = view.getBinaryFirst();
        String b2 = view.getBinarySecond();
        return new long[]{ parseBinary(b1), parseBinary(b2) };
    }

    private void handleResult() {
        if (model.hasError()) {
            view.displayError(model.getErrorMessage());
        } else {
            view.setResult(model.getCalculationValue());
        }
    }

    // ─── Listeners ────────────────────────────────────────────────────────────

    private class AddListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                long[] nums = getInputs();
                model.add(nums[0], nums[1]);
                handleResult();
            } catch (NumberFormatException ex) {
                view.displayError("Please enter valid binary numbers (only 0s and 1s).");
            }
        }
    }

    private class SubtractListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                long[] nums = getInputs();
                model.subtract(nums[0], nums[1]);
                handleResult();
            } catch (NumberFormatException ex) {
                view.displayError("Please enter valid binary numbers (only 0s and 1s).");
            }
        }
    }

    private class MultiplyListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                long[] nums = getInputs();
                model.multiply(nums[0], nums[1]);
                handleResult();
            } catch (NumberFormatException ex) {
                view.displayError("Please enter valid binary numbers (only 0s and 1s).");
            }
        }
    }

    private class DivideListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                long[] nums = getInputs();
                model.divide(nums[0], nums[1]);
                handleResult();
            } catch (NumberFormatException ex) {
                view.displayError("Please enter valid binary numbers (only 0s and 1s).");
            }
        }
    }
}
