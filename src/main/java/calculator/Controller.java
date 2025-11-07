package calculator;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Controller {
    private View view;

    public Controller(View view) {
        this.view = view;
        this.view.addListener(new EvaluateListener());
    }

    class EvaluateListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String expression = view.getInputExpression();
            try {
                double result = Model.evaluateExpression(expression);
                view.displayResult(result);
            } catch (ArithmeticException ex) {
                view.displayError("Eroare: " + ex.getMessage());
            } catch (IllegalArgumentException ex) {
                view.displayError("Expresie invalidă!");
            }
        }
    }
}
