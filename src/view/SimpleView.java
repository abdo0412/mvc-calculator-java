package view;

/**
 * SimpleView - View 1 (Simple).
 *
 * Displays a calculator that works with decimal numbers.
 * Supports: +, -, *, /
 * The View only handles display logic — it delegates all user interactions
 * to the controller via ActionListeners.
 *
 * @author Student - based on Y. Baroudi's example
 */

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

public class SimpleView extends JFrame {

    private JTextField firstNumber  = new JTextField(10);
    private JTextField secondNumber = new JTextField(10);
    private JTextField result        = new JTextField(10);

    private JButton addButton      = new JButton("+  Add");
    private JButton subtractButton = new JButton("−  Subtract");
    private JButton multiplyButton = new JButton("×  Multiply");
    private JButton divideButton   = new JButton("÷  Divide");
    private JButton clearButton    = new JButton("Clear");

    public SimpleView() {
        setTitle("Simple Calculator — MVC");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(420, 320);
        setLocationRelativeTo(null);
        setResizable(false);

        // ── Main panel ──
        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBorder(new EmptyBorder(15, 15, 15, 15));
        main.setBackground(new Color(245, 245, 250));

        // ── Title ──
        JLabel title = new JLabel("Simple Calculator", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(new Color(50, 80, 160));
        main.add(title, BorderLayout.NORTH);

        // ── Input panel ──
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 8, 8));
        inputPanel.setOpaque(false);
        result.setEditable(false);
        result.setBackground(new Color(230, 240, 255));
        result.setFont(new Font("Monospaced", Font.BOLD, 14));

        inputPanel.add(label("Number 1 :"));
        inputPanel.add(firstNumber);
        inputPanel.add(label("Number 2 :"));
        inputPanel.add(secondNumber);
        inputPanel.add(label("Result :"));
        inputPanel.add(result);
        main.add(inputPanel, BorderLayout.CENTER);

        // ── Button panel ──
        JPanel btnPanel = new JPanel(new GridLayout(1, 5, 6, 0));
        btnPanel.setOpaque(false);
        styleButton(addButton,      new Color(70, 130, 180));
        styleButton(subtractButton, new Color(70, 130, 180));
        styleButton(multiplyButton, new Color(70, 130, 180));
        styleButton(divideButton,   new Color(70, 130, 180));
        styleButton(clearButton,    new Color(180, 80, 80));

        btnPanel.add(addButton);
        btnPanel.add(subtractButton);
        btnPanel.add(multiplyButton);
        btnPanel.add(divideButton);
        btnPanel.add(clearButton);
        main.add(btnPanel, BorderLayout.SOUTH);

        add(main);
    }

    // ─── Helpers ──────────────────────────────────────────────────────────────

    private JLabel label(String text) {
        JLabel l = new JLabel(text, SwingConstants.RIGHT);
        l.setFont(new Font("Arial", Font.PLAIN, 13));
        return l;
    }

    private void styleButton(JButton btn, Color bg) {
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 11));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    // ─── Getters & setters used by the Controller ─────────────────────────────

    public double getFirstNumber() throws NumberFormatException {
        return Double.parseDouble(firstNumber.getText().trim());
    }

    public double getSecondNumber() throws NumberFormatException {
        return Double.parseDouble(secondNumber.getText().trim());
    }

    public void setResult(double value) {
        // Show as integer if no decimal part
        if (value == Math.floor(value) && !Double.isInfinite(value))
            result.setText(String.valueOf((long) value));
        else
            result.setText(String.format("%.6f", value).replaceAll("0+$", ""));
    }

    public void clearFields() {
        firstNumber.setText("");
        secondNumber.setText("");
        result.setText("");
    }

    public void displayError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    // ─── Listener registration (called by Controller) ─────────────────────────

    public void addAddListener(ActionListener l)      { addButton.addActionListener(l); }
    public void addSubtractListener(ActionListener l) { subtractButton.addActionListener(l); }
    public void addMultiplyListener(ActionListener l) { multiplyButton.addActionListener(l); }
    public void addDivideListener(ActionListener l)   { divideButton.addActionListener(l); }
    public void addClearListener(ActionListener l)    { clearButton.addActionListener(l); }
}
