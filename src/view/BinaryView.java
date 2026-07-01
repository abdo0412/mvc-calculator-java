package view;

/**
 * BinaryView - View 2 (Binary).
 *
 * Accepts binary number input (e.g. 1010, 0011).
 * Displays the result in binary.
 * Internally converts to/from decimal via the controller.
 *
 * @author Student - based on Y. Baroudi's example
 */

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

public class BinaryView extends JFrame {

    private JTextField firstNumber  = new JTextField(12);
    private JTextField secondNumber = new JTextField(12);
    private JTextField result        = new JTextField(12);

    private JButton addButton      = new JButton("+  Add");
    private JButton subtractButton = new JButton("−  Subtract");
    private JButton multiplyButton = new JButton("×  Multiply");
    private JButton divideButton   = new JButton("÷  Divide");
    private JButton clearButton    = new JButton("Clear");

    // Shows the decimal equivalent below each binary field
    private JLabel decLabel1 = new JLabel("(decimal: )", SwingConstants.LEFT);
    private JLabel decLabel2 = new JLabel("(decimal: )", SwingConstants.LEFT);
    private JLabel decResult = new JLabel("(decimal: )", SwingConstants.LEFT);

    public BinaryView() {
        setTitle("Binary Calculator — MVC");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(480, 360);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBorder(new EmptyBorder(15, 15, 15, 15));
        main.setBackground(new Color(245, 250, 245));

        JLabel title = new JLabel("Binary Calculator", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(new Color(30, 120, 60));
        main.add(title, BorderLayout.NORTH);

        // ── Input grid ──
        JPanel inputPanel = new JPanel(new GridLayout(6, 2, 8, 4));
        inputPanel.setOpaque(false);

        result.setEditable(false);
        result.setBackground(new Color(220, 245, 220));
        result.setFont(new Font("Monospaced", Font.BOLD, 14));

        Font smallFont = new Font("Arial", Font.ITALIC, 11);
        decLabel1.setFont(smallFont); decLabel1.setForeground(Color.GRAY);
        decLabel2.setFont(smallFont); decLabel2.setForeground(Color.GRAY);
        decResult.setFont(smallFont); decResult.setForeground(Color.GRAY);

        // Live decimal hints on keystroke
        firstNumber.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) { updateHint(firstNumber, decLabel1); }
        });
        secondNumber.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) { updateHint(secondNumber, decLabel2); }
        });

        inputPanel.add(label("Binary Number 1 :"));
        inputPanel.add(firstNumber);
        inputPanel.add(new JLabel(""));
        inputPanel.add(decLabel1);
        inputPanel.add(label("Binary Number 2 :"));
        inputPanel.add(secondNumber);
        inputPanel.add(new JLabel(""));
        inputPanel.add(decLabel2);
        inputPanel.add(label("Binary Result :"));
        inputPanel.add(result);
        inputPanel.add(new JLabel(""));
        inputPanel.add(decResult);

        main.add(inputPanel, BorderLayout.CENTER);

        // ── Button panel ──
        JPanel btnPanel = new JPanel(new GridLayout(1, 5, 6, 0));
        btnPanel.setOpaque(false);
        styleButton(addButton,      new Color(34, 139, 34));
        styleButton(subtractButton, new Color(34, 139, 34));
        styleButton(multiplyButton, new Color(34, 139, 34));
        styleButton(divideButton,   new Color(34, 139, 34));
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

    private void updateHint(JTextField field, JLabel hint) {
        try {
            long val = Long.parseLong(field.getText().trim(), 2);
            hint.setText("(decimal: " + val + ")");
        } catch (NumberFormatException ex) {
            hint.setText("(invalid binary)");
        }
    }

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

    // ─── Getters / Setters used by Controller ─────────────────────────────────

    /** Returns the binary string typed in field 1 */
    public String getBinaryFirst()  { return firstNumber.getText().trim(); }
    /** Returns the binary string typed in field 2 */
    public String getBinarySecond() { return secondNumber.getText().trim(); }

    /** Sets the result field and the decimal hint */
    public void setResult(double value) {
        long longVal = Math.round(value);
        result.setText(Long.toBinaryString(longVal));
        decResult.setText("(decimal: " + longVal + ")");
    }

    public void clearFields() {
        firstNumber.setText("");
        secondNumber.setText("");
        result.setText("");
        decLabel1.setText("(decimal: )");
        decLabel2.setText("(decimal: )");
        decResult.setText("(decimal: )");
    }

    public void displayError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    // ─── Listener registration ─────────────────────────────────────────────────

    public void addAddListener(ActionListener l)      { addButton.addActionListener(l); }
    public void addSubtractListener(ActionListener l) { subtractButton.addActionListener(l); }
    public void addMultiplyListener(ActionListener l) { multiplyButton.addActionListener(l); }
    public void addDivideListener(ActionListener l)   { divideButton.addActionListener(l); }
    public void addClearListener(ActionListener l)    { clearButton.addActionListener(l); }
}
