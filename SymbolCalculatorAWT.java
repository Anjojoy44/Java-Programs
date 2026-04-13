import java.awt.*;
import java.awt.event.*;
public class SymbolCalculatorAWT extends Frame implements ActionListener {
    TextField input1, input2;
    Label resultLabel;
    Button addBtn, subBtn, mulBtn, divBtn;
    public SymbolCalculatorAWT() {
        setTitle("Symbol Calculator");
        setSize(400, 250);
        setLayout(new GridLayout(5, 2, 10, 10));
        input1 = new TextField();
        input2 = new TextField();
        resultLabel = new Label("Result: ");
        addBtn = new Button("+");
        subBtn = new Button("-");
        mulBtn = new Button("*");
        divBtn = new Button("/");
        addBtn.addActionListener(this);
        subBtn.addActionListener(this);
        mulBtn.addActionListener(this);
        divBtn.addActionListener(this);
        add(new Label("Enter first number:"));
        add(input1);
        add(new Label("Enter second number:"));
        add(input2);
        add(addBtn);
        add(subBtn);
        add(mulBtn);
        add(divBtn);
        add(resultLabel);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae) {
        try {
            double num1 = Double.parseDouble(input1.getText());
            double num2 = Double.parseDouble(input2.getText());
            double result = 0;
            if (ae.getSource() == addBtn) {
                result = num1 + num2;
            } else if (ae.getSource() == subBtn) {
                result = num1 - num2;
            } else if (ae.getSource() == mulBtn) {
                result = num1 * num2;
            } else if (ae.getSource() == divBtn) {
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    resultLabel.setText("Result: Cannot divide by zero");
                    return;
                }
            }
            resultLabel.setText("Result: " + result);
        } catch (NumberFormatException e) {
            resultLabel.setText("Result: Enter valid numbers!");
        }
    }
    public static void main(String[] args) {
        new SymbolCalculatorAWT();
    }
}
