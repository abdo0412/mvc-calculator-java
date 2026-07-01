import javax.swing.*;
import model.CalculatorModel;
import view.SimpleView;
import view.BinaryView;
import view.ScientificView;
import controller.SimpleCalculatorController;
import controller.BinaryCalculatorController;
import controller.ScientificCalculatorController;

/**
 * Main - Entry point for the MVC Calculator project.
 *
 * Creates ONE shared CalculatorModel and THREE separate views,
 * each paired with its own controller.
 *
 * This demonstrates that a single model can serve multiple views
 * simultaneously, which is a key principle of the MVC pattern.
 *
 * @author Student - based on Y. Baroudi's example
 */
public class Main {

    public static void main(String[] args) {

        // Use system look & feel for a native appearance
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {

            // ── One shared Model ──────────────────────────────────────────────
            CalculatorModel model = new CalculatorModel();

            // ── View 1: Simple ────────────────────────────────────────────────
            SimpleView simpleView = new SimpleView();
            new SimpleCalculatorController(simpleView, model);
            simpleView.setLocation(100, 150);
            simpleView.setVisible(true);

            // ── View 2: Binary ────────────────────────────────────────────────
            BinaryView binaryView = new BinaryView();
            new BinaryCalculatorController(binaryView, model);
            binaryView.setLocation(550, 150);
            binaryView.setVisible(true);

            // ── View 3: Scientific ────────────────────────────────────────────
            ScientificView sciView = new ScientificView();
            new ScientificCalculatorController(sciView, model);
            sciView.setLocation(325, 520);
            sciView.setVisible(true);
        });
    }
}
