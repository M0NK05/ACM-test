package com.temperatureconverter;

import javax.swing.*;
import java.awt.*;

/**
 * Temperature Converter Application
 * Converts temperatures between Fahrenheit and Celsius
 */
public class TemperatureConverterApp extends JFrame {

    private final JTextField inputField;
    private final JLabel resultLabel;
    private final JButton fahrenheitToCelsiusButton;
    private final JButton celsiusToFahrenheitButton;

    public TemperatureConverterApp() {
        super("Temperature Converter");

        inputField = new JTextField(10);
        resultLabel = new JLabel("Result: ", SwingConstants.CENTER);
        fahrenheitToCelsiusButton = new JButton("°F → °C");
        celsiusToFahrenheitButton = new JButton("°C → °F");

        setupUI();
        setupListeners();

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 200);
        setLocationRelativeTo(null); // Center on screen
        setVisible(true);
    }

    private void setupUI() {
        setLayout(new BorderLayout(10, 10));

        // Input panel
        JPanel inputPanel = new JPanel();
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        inputPanel.add(new JLabel("Enter Temperature: "));
        inputPanel.add(inputField);

        // Button panel
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        buttonPanel.add(fahrenheitToCelsiusButton);
        buttonPanel.add(celsiusToFahrenheitButton);

        // Result panel
        JPanel resultPanel = new JPanel();
        resultPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        resultPanel.add(resultLabel);

        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(resultPanel, BorderLayout.SOUTH);
    }

    private void setupListeners() {
        fahrenheitToCelsiusButton.addActionListener(e ->
            convertTemperature(ConversionType.FAHRENHEIT_TO_CELSIUS));

        celsiusToFahrenheitButton.addActionListener(e ->
            convertTemperature(ConversionType.CELSIUS_TO_FAHRENHEIT));

        // Allow Enter key to trigger conversion
        inputField.addActionListener(e ->
            convertTemperature(ConversionType.FAHRENHEIT_TO_CELSIUS));
    }

    private void convertTemperature(ConversionType conversionType) {
        try {
            String inputText = inputField.getText().trim();

            if (inputText.isEmpty()) {
                resultLabel.setText("Error: Please enter a temperature");
                return;
            }

            double input;
            try {
                input = Double.parseDouble(inputText);
            } catch (NumberFormatException e) {
                resultLabel.setText("Error: Please enter a valid number");
                return;
            }

            double result;
            String resultText;

            switch (conversionType) {
                case FAHRENHEIT_TO_CELSIUS:
                    result = fahrenheitToCelsius(input);
                    resultText = String.format("%.2f°F = %.2f°C", input, result);
                    break;
                case CELSIUS_TO_FAHRENHEIT:
                    result = celsiusToFahrenheit(input);
                    resultText = String.format("%.2f°C = %.2f°F", input, result);
                    break;
                default:
                    resultText = "Error: Unknown conversion type";
            }

            resultLabel.setText("Result: " + resultText);
        } catch (Exception e) {
            resultLabel.setText("Error: " + e.getMessage());
        }
    }

    private double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5.0 / 9.0;
    }

    private double celsiusToFahrenheit(double celsius) {
        return celsius * 9.0 / 5.0 + 32;
    }

    enum ConversionType {
        FAHRENHEIT_TO_CELSIUS,
        CELSIUS_TO_FAHRENHEIT
    }

    public static void main(String[] args) {
        // Set look and feel to system default
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Create and show the GUI on the Event Dispatch Thread
        SwingUtilities.invokeLater(TemperatureConverterApp::new);
    }
}
