import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculator {
    public static void main(String[] args) {
        //Window
        JFrame frame = new JFrame("计算器");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 400);

        //TextField
        JTextField displayField = new JTextField();
        displayField.setEditable(false);
        displayField.setHorizontalAlignment(JTextField.RIGHT);
        displayField.setFont(new Font("Arial", Font.PLAIN, 24));
        displayField.setPreferredSize(new Dimension(300, 60));
        frame.setLayout(new BorderLayout());
        frame.add(displayField, BorderLayout.NORTH);

        //Button
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4));
        String[] buttonLabels = {
            "7", "8", "9", "➗",
            "4", "5", "6", "✖",
            "1", "2", "3", "➖",
            ".", "0", "=", "➕"
        };
        
        for (String label : buttonLabels) {
            JButton button = new JButton(label);
            button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    handleButtonClick(label, displayField);
                }
            });
            panel.add(button);
        }
        frame.add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
    }
    //calculator
    private static String currentNumber = "";
    private static double firstOperand = 0;
    private static String operator = "";
    private static boolean startSecondNumber = false;

    private static void handleButtonClick(String label, JTextField displayField) {
        // number
        if (label.matches("[0-9]")) {
            if (startSecondNumber) {
                currentNumber = label;
                startSecondNumber = false;
            } else {
                currentNumber += label;
            }
            displayField.setText(currentNumber);
        }
        //.
        else if (label.equals(".")) {
            if (!currentNumber.contains(".")) {
                currentNumber += (currentNumber.isEmpty() ? "0" : "") + ".";
                displayField.setText(currentNumber);
            }
        }
        //+ - * /
        else if (label.equals("➕") || label.equals("➖") || label.equals("✖") || label.equals("➗")) {
            if (!currentNumber.isEmpty()) {
                firstOperand = Double.parseDouble(currentNumber);
                operator = label;
                startSecondNumber = true;
                currentNumber = "";
            }
        }
        // =
        else if (label.equals("=")) {
            if (!currentNumber.isEmpty() && !operator.isEmpty()) {
                double secondOperand = Double.parseDouble(currentNumber);
                double result = calculate(firstOperand, secondOperand, operator);
                displayField.setText(String.valueOf(result));
                currentNumber = String.valueOf(result);
                operator = "";
                startSecondNumber = true;
            }
        }
    }
    private static double calculate(double a, double b, String op) {
        switch (op) {
            case "➕":
                return a + b;
            case "➖":
                return a - b;
            case "✖":
                return a * b;
            case "➗":
                if (b == 0) {
                    JOptionPane.showMessageDialog(null, "wrong", "wrong",
                            JOptionPane.ERROR_MESSAGE);
                    return 0;
                }
                return a / b;
            default:
                return b;
        }
    }
}