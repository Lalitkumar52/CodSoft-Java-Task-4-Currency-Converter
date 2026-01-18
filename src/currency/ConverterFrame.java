package currency;

import javax.swing.*;
import java.awt.*;

public class ConverterFrame extends JFrame {

    private JTextField amountField;
    private JComboBox<String> fromBox, toBox;
    private JLabel resultLabel;

    public ConverterFrame() {
        setTitle("Currency Converter");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        String[] currencies = {"USD", "INR", "EUR", "GBP", "JPY"};

        amountField = new JTextField(10);
        fromBox = new JComboBox<>(currencies);
        toBox = new JComboBox<>(currencies);

        JButton convertBtn = new JButton("Convert");
        resultLabel = new JLabel("Result: ");

        convertBtn.addActionListener(e -> convert());

        JPanel panel = new JPanel();
        panel.add(new JLabel("Amount:"));
        panel.add(amountField);
        panel.add(fromBox);
        panel.add(new JLabel("to"));
        panel.add(toBox);
        panel.add(convertBtn);
        panel.add(resultLabel);

        add(panel);
    }

    private void convert() {
        try {
            double amount = Double.parseDouble(amountField.getText());
            String from = fromBox.getSelectedItem().toString();
            String to = toBox.getSelectedItem().toString();

            double rate = ExchangeService.getRate(from, to);
            double result = amount * rate;

            resultLabel.setText("Result: " + result);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}
