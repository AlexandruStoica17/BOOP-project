package calculator;

import java.util.Stack;

public class Model {
    public static double evaluateExpression(String expression) {
        expression = expression.replaceAll("\\s", "");

        if (!expression.matches("[\\d\\+\\-\\*/\\.\\(\\)sc]+")) {
            throw new IllegalArgumentException("Expresie matematică invalidă!");
        }

        expression = expression.replaceAll("sin", "s");
        expression = expression.replaceAll("cos", "c");

        char[] tokens = expression.toCharArray();

        Stack<Double> values = new Stack<>();
        Stack<Character> operators = new Stack<>();

        for (int i = 0; i < tokens.length; i++) {
            if (tokens[i] == ' ')
                continue;

            if (tokens[i] >= '0' && tokens[i] <= '9') {
                StringBuilder sb = new StringBuilder();
                while (i < tokens.length && ((tokens[i] >= '0' && tokens[i] <= '9') || tokens[i] == '.'))
                    sb.append(tokens[i++]);
                values.push(Double.parseDouble(sb.toString()));
                i--; // Revenim un pas înapoi, deoarece am citit prea multe caractere în interiorul numărului
            } else if (tokens[i] == '+' || tokens[i] == '-' || tokens[i] == '*' || tokens[i] == '/' || tokens[i] == 's' || tokens[i] == 'c') {
                // Verificăm dacă stiva de operatori este goală înainte de a apela peek()
                if (!operators.empty()) {
                    while (!operators.empty() && hasPrecedence(tokens[i], operators.peek()))
                        values.push(applyOperation(operators.pop(), values.pop(), values.pop()));
                }
                operators.push(tokens[i]);
            }
        }

        while (!operators.empty())
            values.push(applyOperation(operators.pop(), values.pop(), values.pop()));

        return values.pop();
    }

    private static boolean hasPrecedence(char op1, char op2) {
        if (op2 == '(' || op2 == ')')
            return false;
        return (op2 != '*' && op2 != '/') || (op1 == '*' || op1 == '/');
    }

    private static double applyOperation(char operator, double b, double a) {
        switch (operator) {
            case '+':
                return a + b;
            case '-':
                return a - b;
            case '*':
                return a * b;
            case '/':
                if (b == 0)
                    throw new ArithmeticException("Diviziune prin zero!");
                return a / b;
            case 's': // Sinus
                return Math.sin(Math.toRadians(b)); // Convertim din grade în radiani
            case 'c': // Cosinus
                return Math.cos(Math.toRadians(b)); // Convertim din grade în radiani
        }
        return 0;
    }
}
