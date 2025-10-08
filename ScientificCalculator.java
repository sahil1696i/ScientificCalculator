import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;

public class ScientificCalculator extends JFrame implements ActionListener {
    private JTextField display;
    private double value1, value2;
    private String operator;
    private boolean startNewInput = true;
    private DecimalFormat df = new DecimalFormat("#.########");

    // Buttons for digits and basic operations
    private JButton[] digitButtons = new JButton[10];
    private JButton addButton, subtractButton, multiplyButton, divideButton, equalsButton, clearButton;
    private JButton decimalButton;

    // Scientific function buttons
    private JButton sinButton, cosButton, tanButton, logButton, sqrtButton, powerButton;
    private JButton piButton, eButton;

    public ScientificCalculator() {
        setTitle("Scientific Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Display
        display = new JTextField("0");
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 20));
        display.setHorizontalAlignment(JTextField.RIGHT);
        add(display, BorderLayout.NORTH);

        // Panel for buttons
        JPanel buttonPanel = new JPanel(new GridLayout(6, 5, 5, 5));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Scientific buttons (first row)
        sinButton = createButton("sin", buttonPanel);
        cosButton = createButton("cos", buttonPanel);
        tanButton = createButton("tan", buttonPanel);
        logButton = createButton("log", buttonPanel);
        sqrtButton = createButton("√", buttonPanel);

        // Second row: Power, PI, e, and some spacing
        powerButton = createButton("x^y", buttonPanel);
        piButton = createButton("π", buttonPanel);
        eButton = createButton("e", buttonPanel);
        JButton clearAllButton = createButton("C", buttonPanel); // Clear All
        JButton backspaceButton = createButton("←", buttonPanel); // Backspace

        // Third row: Digits and operations
        for (int i = 7; i <= 9; i++) {
            digitButtons[i] = createButton(String.valueOf(i), buttonPanel);
        }
        divideButton = createButton("/", buttonPanel);
        JButton modButton = createButton("%", buttonPanel); // Modulo

        // Fourth row
        for (int i = 4; i <= 6; i++) {
            digitButtons[i] = createButton(String.valueOf(i), buttonPanel);
        }
        multiplyButton = createButton("*", buttonPanel);
        subtractButton = createButton("-", buttonPanel);

        // Fifth row
        for (int i = 1; i <= 3; i++) {
            digitButtons[i] = createButton(String.valueOf(i), buttonPanel);
        }
        addButton = createButton("+", buttonPanel);
        equalsButton = createButton("=", buttonPanel);

        // Sixth row
        digitButtons[0] = createButton("0", buttonPanel);
        decimalButton = createButton(".", buttonPanel);
        clearButton = createButton("CE", buttonPanel); // Clear Entry
        JButton negButton = createButton("+/-", buttonPanel); // Negate
        JButton factButton = createButton("n!", buttonPanel); // Factorial (simplified)

        // Adjust sizes for better layout
        equalsButton.setFont(new Font("Arial", Font.BOLD, 18));
        addButton.setFont(new Font("Arial", Font.BOLD, 18));
        subtractButton.setFont(new Font("Arial", Font.BOLD, 18));
        multiplyButton.setFont(new Font("Arial", Font.BOLD, 18));
        divideButton.setFont(new Font("Arial", Font.BOLD, 18));

        add(buttonPanel, BorderLayout.CENTER);

        pack();
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JButton createButton(String label, JPanel panel) {
        JButton button = new JButton(label);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.addActionListener(this);
        panel.add(button);
        return button;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if (command.matches("\\d")) { // Digit button
            if (startNewInput) {
                display.setText(command);
                startNewInput = false;
            } else {
                display.setText(display.getText() + command);
            }
        } else if (command.equals(".")) { // Decimal point
            if (startNewInput) {
                display.setText("0.");
                startNewInput = false;
            } else if (!display.getText().contains(".")) {
                display.setText(display.getText() + ".");
            }
        } else if (command.equals("+/-")) { // Negate
            double num = Double.parseDouble(display.getText());
            display.setText(df.format(-num));
            startNewInput = false;
        } else if (command.equals("C")) { // Clear All
            display.setText("0");
            value1 = 0;
            value2 = 0;
            operator = null;
            startNewInput = true;
        } else if (command.equals("CE")) { // Clear Entry
            display.setText("0");
            startNewInput = true;
        } else if (command.equals("←")) { // Backspace
            String text = display.getText();
            if (text.length() > 1) {
                display.setText(text.substring(0, text.length() - 1));
            } else {
                display.setText("0");
            }
            startNewInput = false;
        } else if (command.equals("+") || command.equals("-") || command.equals("*") || command.equals("/") || command.equals("%")) {
            value1 = Double.parseDouble(display.getText());
            operator = command;
            startNewInput = true;
        } else if (command.equals("=")) {
            if (operator != null) {
                value2 = Double.parseDouble(display.getText());
                double result = calculate(value1, value2, operator);
                display.setText(df.format(result));
                operator = null;
                startNewInput = true;
            }
        } else if (command.equals("sin")) {
            double num = Double.parseDouble(display.getText()) * Math.PI / 180; // Assume degrees input
            display.setText(df.format(Math.sin(num)));
            startNewInput = true;
        } else if (command.equals("cos")) {
            double num = Double.parseDouble(display.getText()) * Math.PI / 180;
            display.setText(df.format(Math.cos(num)));
            startNewInput = true;
        } else if (command.equals("tan")) {
            double num = Double.parseDouble(display.getText()) * Math.PI / 180;
            display.setText(df.format(Math.tan(num)));
            startNewInput = true;
        } else if (command.equals("log")) {
            double num = Double.parseDouble(display.getText());
            if (num > 0) {
                display.setText(df.format(Math.log10(num)));
            } else {
                display.setText("Error");
            }
            startNewInput = true;
        } else if (command.equals("√")) {
            double num = Double.parseDouble(display.getText());
            if (num >= 0) {
                display.setText(df.format(Math.sqrt(num)));
            } else {
                display.setText("Error");
            }
            startNewInput = true;
        } else if (command.equals("x^y")) {
            value1 = Double.parseDouble(display.getText());
            operator = "^";
            startNewInput = true;
        } else if (command.equals("π")) {
            display.setText(df.format(Math.PI));
            startNewInput = true;
        } else if (command.equals("e")) {
            display.setText(df.format(Math.E));
            startNewInput = true;
        } else if (command.equals("n!")) {
            double num = Double.parseDouble(display.getText());
            if (num == (int) num && num >= 0 && num <= 20) { // Limited to avoid overflow
                long fact = 1;
                for (int i = 2; (int) num >= i; i++) {
                    fact *= i;
                }
                display.setText(String.valueOf(fact));
            } else {
                display.setText("Error");
            }
            startNewInput = true;
        }
    }

    private double calculate(double v1, double v2, String op) {
        switch (op) {
            case "+": return v1 + v2;
            case "-": return v1 - v2;
            case "*": return v1 * v2;
            case "/":
                if (v2 == 0) {
                    display.setText("Error");
                    return 0;
                }
                return v1 / v2;
            case "%": return v1 % v2;
            case "^": return Math.pow(v1, v2);
            default: return 0;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ScientificCalculator());
    }
}