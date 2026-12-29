import javax.swing.*;
import java.awt.*;

public class EventDriven extends JFrame {

    private static final double INSPECTION_FEE = 700;
    private static final double DISCOUNT_LIMIT = 25000;
    private static final double DISCOUNT_RATE = 0.10;

    private final JTextArea input = new JTextArea(4, 25);
    private final JLabel result = new JLabel("Enter one device per line, e.g. 18000,6000");

    public EventDriven() {
        super("FixPoint Bill Calculator");
        JButton calculate = new JButton("Calculate");

        // Event handler: runs only when the user clicks the button
        calculate.addActionListener(e -> showBill());

        setLayout(new BorderLayout(5, 5));
        add(new JScrollPane(input), BorderLayout.CENTER);
        add(calculate, BorderLayout.EAST);
        add(result, BorderLayout.SOUTH);
        pack();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void showBill() {
        try {
            double subtotal = 0;
            for (String line : input.getText().split("\n")) {
                if (line.isBlank()) continue;
                subtotal += INSPECTION_FEE;
                for (String charge : line.split(",")) {
                    subtotal += Double.parseDouble(charge.trim());
                }
            }
            double discount = subtotal > DISCOUNT_LIMIT ? subtotal * DISCOUNT_RATE : 0;
            result.setText(String.format("Subtotal %.2f | Discount %.2f | Total %.2f",
                    subtotal, discount, subtotal - discount));
        } catch (NumberFormatException ex) {
            result.setText("Please enter numbers only, separated by commas.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EventDriven().setVisible(true));
    }
}