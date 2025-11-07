package calculator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class View extends JFrame {
    private JTextField inputField;
    private JButton evaluateButton;
    private JLabel resultLabel;

    public View() {
        setTitle("Evaluator Expresii");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        inputField = new JTextField();
        evaluateButton = new JButton("Evaluează");
        resultLabel = new JLabel("Rezultat:");

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(2, 1));
        inputPanel.add(inputField);
        inputPanel.add(evaluateButton);

        add(inputPanel, BorderLayout.NORTH);
        add(resultLabel, BorderLayout.CENTER);

        setVisible(true);
    }

    public String getInputExpression() {
        return inputField.getText();
    }

    public void displayResult(double result) {
        resultLabel.setText("Rezultat: " + result);
    }

    public void displayError(String message) {
        resultLabel.setText(message);
    }

    public void addListener(ActionListener listener) {
        evaluateButton.addActionListener(listener);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new View());
    }
}
