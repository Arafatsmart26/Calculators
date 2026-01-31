import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Calculator {
    private JFrame frame;
    private JTextField display;

    private double leftOperand = 0;
    private String operator = null;
    private boolean startNewNumber = true;

    public Calculator() {
        setupLookAndFeel();
        buildUI();
    }

    private void setupLookAndFeel() {
        // Basic dark theme settings (works with default L&F)
        Color bg = Color.decode("#1E1E1E");
        Color panelBg = Color.decode("#222222");
        Color btnBg = Color.decode("#2D2D2D");
        Color funcBg = Color.decode("#3C3F41");
        Color fg = Color.WHITE;

        UIManager.put("Panel.background", panelBg);
        UIManager.put("TextField.background", Color.decode("#111111"));
        UIManager.put("TextField.foreground", fg);
        UIManager.put("TextField.caretForeground", fg);
        UIManager.put("Button.background", btnBg);
        UIManager.put("Button.foreground", fg);
        UIManager.put("Button.font", new Font("Segoe UI", Font.PLAIN, 18));
        UIManager.put("Label.foreground", fg);
        UIManager.put("OptionPane.background", panelBg);
        UIManager.put("Panel.background", panelBg);
    }

    private void buildUI() {
        frame = new JFrame("Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setMinimumSize(new Dimension(320, 420));
        frame.setSize(360, 520);
        frame.setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(8, 8));
        root.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        root.setBackground(UIManager.getColor("Panel.background"));

        display = new JTextField("0");
        display.setEditable(false);
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setFont(new Font("Segoe UI", Font.PLAIN, 36));
        display.setBorder(BorderFactory.createEmptyBorder(15, 12, 15, 12));
        display.setBackground(Color.decode("#111111"));
        display.setForeground(Color.WHITE);

        root.add(display, BorderLayout.NORTH);

        JPanel buttons = new JPanel(new GridLayout(5, 4, 8, 8));
        buttons.setBackground(UIManager.getColor("Panel.background"));

        String[] labels = {
                "C", "DEL", "/", "*",
                "7", "8", "9", "-",
                "4", "5", "6", "+",
                "1", "2", "3", "=",
                "0", "0", ".", "=" // make 0 span two columns by duplicate placement trick
        };

        // We will add buttons with proper actions and adjust layout for 0 spanning
        createButton(buttons, "C", e -> clear());
        createButton(buttons, "DEL", e -> delete());
        createButton(buttons, "/", e -> op("/"));
        createButton(buttons, "*", e -> op("*"));

        createButton(buttons, "7", e -> appendDigit("7"));
        createButton(buttons, "8", e -> appendDigit("8"));
        createButton(buttons, "9", e -> appendDigit("9"));
        createButton(buttons, "-", e -> op("-"));

        createButton(buttons, "4", e -> appendDigit("4"));
        createButton(buttons, "5", e -> appendDigit("5"));
        createButton(buttons, "6", e -> appendDigit("6"));
        createButton(buttons, "+", e -> op("+"));

        createButton(buttons, "1", e -> appendDigit("1"));
        createButton(buttons, "2", e -> appendDigit("2"));
        createButton(buttons, "3", e -> appendDigit("3"));
        JButton eq1 = createButton(buttons, "=", e -> equalsOp());
        eq1.setBackground(Color.decode("#0A84FF"));

        // For the last row, make a special panel so we can make 0 wider
        JPanel lastRow = new JPanel(new GridLayout(1, 4, 8, 8));
        lastRow.setBackground(UIManager.getColor("Panel.background"));

        JButton btn0 = new JButton("0");
        btn0.addActionListener(e -> appendDigit("0"));
        styleButton(btn0);
        // Make font larger
        btn0.setFont(new Font("Segoe UI", Font.PLAIN, 20));

        JButton dot = new JButton(".");
        styleButton(dot);
        dot.addActionListener(e -> appendDot());

        JButton eq2 = new JButton("=");
        styleButton(eq2);
        eq2.setBackground(Color.decode("#0A84FF"));
        eq2.addActionListener(e -> equalsOp());

        lastRow.add(btn0);
        lastRow.add(new JLabel()); // spacer
        lastRow.add(dot);
        lastRow.add(eq2);

        root.add(buttons, BorderLayout.CENTER);
        root.add(lastRow, BorderLayout.SOUTH);

        frame.setContentPane(root);

        // Keyboard actions
        setupKeyBindings(frame.getRootPane());

        frame.setVisible(true);
    }

    private JButton createButton(JPanel parent, String label, ActionListener action) {
        JButton b = new JButton(label);
        styleButton(b);
        b.addActionListener(action);
        parent.add(b);
        return b;
    }

    private void styleButton(JButton b) {
        b.setFocusable(false);
        b.setBackground(Color.decode("#2D2D2D"));
        b.setForeground(Color.WHITE);
        b.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        b.setFont(new Font("Segoe UI", Font.PLAIN, 18));
    }

    private void appendDigit(String d) {
        if (startNewNumber) {
            display.setText(d.equals("0") ? "0" : d);
            startNewNumber = false;
        } else {
            String t = display.getText();
            if (t.equals("0") && !d.equals(".")) t = "";
            display.setText(t + d);
        }
    }

    private void appendDot() {
        if (startNewNumber) {
            display.setText("0.");
            startNewNumber = false;
        } else if (!display.getText().contains(".")) {
            display.setText(display.getText() + ".");
        }
    }

    private void op(String op) {
        try {
            leftOperand = Double.parseDouble(display.getText());
        } catch (NumberFormatException ex) {
            leftOperand = 0;
        }
        operator = op;
        startNewNumber = true;
    }

    private void equalsOp() {
        if (operator == null) return;
        double right;
        try {
            right = Double.parseDouble(display.getText());
        } catch (NumberFormatException ex) {
            right = 0;
        }
        double result = 0;
        switch (operator) {
            case "+": result = leftOperand + right; break;
            case "-": result = leftOperand - right; break;
            case "*": result = leftOperand * right; break;
            case "/":
                if (right == 0) {
                    display.setText("Error");
                    operator = null;
                    startNewNumber = true;
                    return;
                }
                result = leftOperand / right; break;
        }
        display.setText(formatResult(result));
        operator = null;
        startNewNumber = true;
    }

    private String formatResult(double v) {
        if (v == (long) v) return String.format("%d", (long) v);
        return String.format("%s", v);
    }

    private void clear() {
        display.setText("0");
        leftOperand = 0;
        operator = null;
        startNewNumber = true;
    }

    private void delete() {
        String t = display.getText();
        if (t.length() <= 1) {
            display.setText("0");
            startNewNumber = true;
        } else {
            display.setText(t.substring(0, t.length() - 1));
        }
    }

    private void setupKeyBindings(JRootPane root) {
        InputMap im = root.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap am = root.getActionMap();

        for (int i = 0; i <= 9; i++) {
            final String d = String.valueOf(i);
            im.put(KeyStroke.getKeyStroke(d), "digit" + d);
            am.put("digit" + d, new AbstractAction() { public void actionPerformed(ActionEvent e) { appendDigit(d); } });
        }
        im.put(KeyStroke.getKeyStroke('.'), "dot");
        am.put("dot", new AbstractAction() { public void actionPerformed(ActionEvent e) { appendDot(); } });

        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0), "equals");
        am.put("equals", new AbstractAction() { public void actionPerformed(ActionEvent e) { equalsOp(); } });

        im.put(KeyStroke.getKeyStroke('+'), "plus");
        am.put("plus", new AbstractAction() { public void actionPerformed(ActionEvent e) { op("+"); } });
        im.put(KeyStroke.getKeyStroke('-'), "minus");
        am.put("minus", new AbstractAction() { public void actionPerformed(ActionEvent e) { op("-"); } });
        im.put(KeyStroke.getKeyStroke('*'), "times");
        am.put("times", new AbstractAction() { public void actionPerformed(ActionEvent e) { op("*"); } });
        im.put(KeyStroke.getKeyStroke('/'), "divide");
        am.put("divide", new AbstractAction() { public void actionPerformed(ActionEvent e) { op("/"); } });

        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_BACK_SPACE, 0), "del");
        am.put("del", new AbstractAction() { public void actionPerformed(ActionEvent e) { delete(); } });

        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "clear");
        am.put("clear", new AbstractAction() { public void actionPerformed(ActionEvent e) { clear(); } });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Calculator::new);
    }
}