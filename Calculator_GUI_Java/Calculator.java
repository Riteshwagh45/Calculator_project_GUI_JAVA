import java.awt.*;
import javax.swing.*;

public class Calculator {

    static String operator = "";
    static double num1 = 0;

    public static void main(String[] args) {

        JFrame frame = new JFrame("Calculator");
        frame.setSize(300, 400);
        frame.setLayout(new BorderLayout());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       // frame.setResizable(false);
        frame.setLocationRelativeTo(null);

        // Display
        JTextField t1 = new JTextField();
        t1.setFont(new Font("Arial", Font.BOLD, 22));
        t1.setHorizontalAlignment(JTextField.RIGHT);
        t1.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        frame.add(t1, BorderLayout.NORTH);

        // Panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        frame.add(panel, BorderLayout.CENTER);

        Font btnFont = new Font("Arial", Font.BOLD, 16);

        String[] buttons = {
            "7","8","9","/",
            "4","5","6","*",
            "1","2","3","-",
            "0","C","=","+"
        };

        for(String text : buttons){
            JButton btn = new JButton(text);
            btn.setFont(btnFont);

            btn.addActionListener(e -> {

                try {

                    // Numbers
                    if(text.matches("[0-9]")){
                        t1.setText(t1.getText() + text);
                    }

                    // Operators
                    else if(text.matches("[+\\-*/]")){
                        if(t1.getText().isEmpty()) return;

                        num1 = Double.parseDouble(t1.getText());
                        operator = text;
                        t1.setText(t1.getText() + text);
                    }

                    // Equals
                    else if(text.equals("=")){

                        String expression = t1.getText();

                        if(expression.isEmpty() || operator.equals("")) return;

                        String[] parts = expression.split("[+\\-*/]");

                        if(parts.length < 2) return;

                        double num2 = Double.parseDouble(parts[1]);
                        double result = 0;

                        switch(operator){
                            case "+": result = num1 + num2; break;
                            case "-": result = num1 - num2; break;
                            case "*": result = num1 * num2; break;
                            case "/":
                                if(num2 == 0){
                                    t1.setText("Error: /0");
                                    return;
                                }
                                result = num1 / num2;
                                break;
                        }

                        t1.setText(String.valueOf(result));
                        operator = "";
                    }

                    // Clear
                    else if(text.equals("C")){
                        t1.setText("");
                        num1 = 0;
                        operator = "";
                    }

                } catch(Exception ex){
                    t1.setText("Error");
                }

            });

            panel.add(btn);
        }

        frame.setVisible(true);
    }
}