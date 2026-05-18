package calculator;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;

public class Calculator extends JFrame {
    private final JTextField inputA = new JTextField(5);
    private final JTextField inputB = new JTextField(5);
    private final JLabel resultLabel = new JLabel("Ergebnis: ");
    private final JComboBox<String> operationSelector = new JComboBox<>();
    private final Map<String, Operation> operations = new HashMap<>();

    public Calculator() {
        setTitle("HSBI Rechner");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Operationen hinzufügen
        addOperation("-", new Sub());
        addOperation("*", (a, b) -> a * b);
        addOperation("/", (a, b) -> b != 0 ? a / b : 0);
        addOperation("+", Integer::sum);

        add(inputA);
        add(operationSelector);
        add(inputB);
        JButton btn = new JButton("=");
        btn.addActionListener(e -> calculate());
        add(btn);
        add(resultLabel);

        pack();
        setVisible(true);
    }

    private void addOperation(String s, Operation op) {
        operations.put(s, op);
        operationSelector.addItem(s);
    }

    private void calculate() {
        try {
            int a = Integer.parseInt(inputA.getText());
            int b = Integer.parseInt(inputB.getText());
            String sel = (String) operationSelector.getSelectedItem();
            resultLabel.setText("Ergebnis: " + operations.get(sel).execute(a, b));
        } catch (Exception e) { resultLabel.setText("Fehler!"); }
    }

    public static void main(String[] args) { new Calculator(); }
}