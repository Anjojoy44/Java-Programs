import java.awt.*;
import java.awt.event.*;
public class MaxOfThreeAWT extends Frame implements ActionListener {
    Label l1, l2, l3, lResult;
    TextField t1, t2, t3;
    Button btn;
    public MaxOfThreeAWT() {
        setTitle("Maximum of Three Numbers");
        setSize(400, 250);
        setLayout(new GridLayout(5, 2, 10, 10));
        l1 = new Label("Enter first number:");
        l2 = new Label("Enter second number:");
        l3 = new Label("Enter third number:");
        lResult = new Label("Maximum: ");
        t1 = new TextField();
        t2 = new TextField();
        t3 = new TextField();
        btn = new Button("Find Maximum");
        btn.addActionListener(this);
        add(l1);
        add(t1);
        add(l2);
        add(t2);
        add(l3);
        add(t3);
        add(btn);
        add(lResult);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae) {
        try {
            double num1 = Double.parseDouble(t1.getText());
            double num2 = Double.parseDouble(t2.getText());
            double num3 = Double.parseDouble(t3.getText());
            double max = num1;
            if(num2 > max) max = num2;
            if(num3 > max) max = num3;
            lResult.setText("Maximum: " + max);
        } catch (NumberFormatException e) {
            lResult.setText("Please enter valid numbers!");
        }
    }
    public static void main(String[] args) {
        new MaxOfThreeAWT();
    }
}
