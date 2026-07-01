package view;

/**
 * ScientificView - View 3 (Scientific).
 *
 * Extends the simple calculator with scientific functions:
 * sin, cos, tan, sqrt, power (x^y), log10.
 * Scientific functions operate on Number 1 only (unary operations),
 * while basic operations use both numbers.
 *
 * @author Student - based on Y. Baroudi's example
 */

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

public class ScientificView extends JFrame {

    private JTextField firstNumber  = new JTextField(10);
    private JTextField secondNumber = new JTextField(10);
    private JTextField result        = new JTextField(10);

    // Basic operations
    private JButton addButton      = new JButton("+");
    private JButton subtractButton = new JButton("−");
    private JButton multiplyButton = new JButton("×");
    private JButton divideButton   = new JButton("÷");
    private JButton powerButton    = new JButton("x^y");

    // Scientific (unary — apply to Number 1)
    private JButton sinButton      = new JButton("sin");
    private JButton cosButton      = new JButton("cos");
    private JButton tanButton      = new JButton("tan");
    private JButton sqrtButton     = new JButton("√");
    private JButton logButton      = new JButton("log₁₀");

    private JButton clearButton    = new JButton("Clear");

    public ScientificView() {
        setTitle("Scientific Calculator — MVC");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(520, 400);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBorder(new EmptyBorder(15, 15, 15, 15));
        main.setBackground(new Color(250, 245, 255));

        JLabel title = new JLabel("Scientific Calculator", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(new Color(100, 40, 160));
        main.add(title, BorderLayout.NORTH);

        // ── Inputs ──
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 8, 8));
        inputPanel.setOpaque(false);
        result.setEditable(false);
        result.setBackground(new Color(240, 230, 255));
        result.setFont(new Font("Monospaced", Font.BOLD, 14));

        JLabel note = new JLabel("  * sin/cos/tan/√/log use Number 1 only");
        note.setFont(new Font("Arial", Font.ITALIC, 11));
        note.setForeground(Color.GRAY);

        inputPanel.add(label("Number 1 :"));
        inputPanel.add(firstNumber);
        inputPanel.add(label("Number 2 :"));
        inputPanel.add(secondNumber);
        inputPanel.add(label("Result :"));
        inputPanel.add(result);

        JPanel centerPanel = new JPanel(new BorderLayout(0, 8));
        centerPanel.setOpaque(false);
        centerPanel.add(inputPanel, BorderLayout.CENTER);
        centerPanel.add(note, BorderLayout.SOUTH);
        main.add(centerPanel, BorderLayout.CENTER);

        // ── Buttons ──
        JPanel btnArea = new JPanel(new GridLayout(2, 6, 6, 6));
        btnArea.setOpaque(false);

        Color basicColor  = new Color(100, 40, 160);
        Color sciColor    = new Color(180, 100, 20);
        Color clearColor  = new Color(180, 60, 60);

        styleButton(addButton,      basicColor);
        styleButton(subtractButton, basicColor);
        styleButton(multiplyButton, basicColor);
        styleButton(divideButton,   basicColor);
        styleButton(powerButton,    basicColor);
        styleButton(clearButton,    clearColor);

        styleButton(sinButton,  sciColor);
        styleButton(cosButton,  sciColor);
        styleButton(tanButton,  sciColor);
        styleButton(sqrtButton, sciColor);
        styleButton(logButton,  sciColor);

        // Row 1: basic ops
        btnArea.add(addButton);
        btnArea.add(subtractButton);
        btnArea.add(multiplyButton);
        btnArea.add(divideButton);
        btnArea.add(powerButton);
        btnArea.add(clearButton);

        // Row 2: scientific ops
        btnArea.add(sinButton);
        btnArea.add(cosButton);
        btnArea.add(tanButton);
        btnArea.add(sqrtButton);
        btnArea.add(logButton);
        btnArea.add(new JLabel()); // spacer

        main.add(btnArea, BorderLayout.SOUTH);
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
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    // ─── Getters / Setters ────────────────────────────────────────────────────

    public double getFirstNumber() throws NumberFormatException {
        return Double.parseDouble(firstNumber.getText().trim());
    }

    public double getSecondNumber() throws NumberFormatException {
        return Double.parseDouble(secondNumber.getText().trim());
    }

    public void setResult(double value) {
        if (value == Math.floor(value) && !Double.isInfinite(value))
            result.setText(String.valueOf((long) value));
        else
            result.setText(String.format("%.8f", value).replaceAll("0+$", "").replaceAll("\\.$", ".0"));
    }

    public void clearFields() {
        firstNumber.setText("");
        secondNumber.setText("");
        result.setText("");
    }

    public void displayError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    // ─── Listener registration ─────────────────────────────────────────────────

    public void addAddListener(ActionListener l)      { addButton.addActionListener(l); }
    public void addSubtractListener(ActionListener l) { subtractButton.addActionListener(l); }
    public void addMultiplyListener(ActionListener l) { multiplyButton.addActionListener(l); }
    public void addDivideListener(ActionListener l)   { divideButton.addActionListener(l); }
    public void addPowerListener(ActionListener l)    { powerButton.addActionListener(l); }
    public void addSinListener(ActionListener l)      { sinButton.addActionListener(l); }
    public void addCosListener(ActionListener l)      { cosButton.addActionListener(l); }
    public void addTanListener(ActionListener l)      { tanButton.addActionListener(l); }
    public void addSqrtListener(ActionListener l)     { sqrtButton.addActionListener(l); }
    public void addLogListener(ActionListener l)      { logButton.addActionListener(l); }
    public void addClearListener(ActionListener l)    { clearButton.addActionListener(l); }
}
