import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TemperatureConverter extends JFrame {

    private JTextField inputField;
    private JComboBox<String> unitBox;
    private JLabel celsiusOutput, fahrenheitOutput, kelvinOutput, statusOutput;
    private DefaultTableModel tableModel;

    public TemperatureConverter() {
        setTitle("Temperature Assistant");
        setSize(760, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(new Color(245, 247, 250));

        JLabel heading = new JLabel("Temperature Assistant");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 28));
        heading.setBounds(230, 20, 350, 40);
        add(heading);

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(null);
        inputPanel.setBackground(Color.WHITE);
        inputPanel.setBounds(35, 85, 310, 380);
        inputPanel.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        add(inputPanel);

        JLabel inputTitle = new JLabel("Enter Details");
        inputTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        inputTitle.setBounds(90, 20, 160, 30);
        inputPanel.add(inputTitle);

        JLabel tempLabel = new JLabel("Temperature Value");
        tempLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        tempLabel.setBounds(30, 80, 180, 25);
        inputPanel.add(tempLabel);

        inputField = new JTextField();
        inputField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        inputField.setBounds(30, 110, 245, 35);
        inputPanel.add(inputField);

        JLabel unitLabel = new JLabel("Given Unit");
        unitLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        unitLabel.setBounds(30, 165, 180, 25);
        inputPanel.add(unitLabel);

        unitBox = new JComboBox<>(new String[]{"Celsius", "Fahrenheit", "Kelvin"});
        unitBox.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        unitBox.setBounds(30, 195, 245, 35);
        inputPanel.add(unitBox);

        JButton convertButton = new JButton("Convert Temperature");
        convertButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        convertButton.setBounds(30, 260, 245, 38);
        inputPanel.add(convertButton);

        JButton clearButton = new JButton("Clear");
        clearButton.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        clearButton.setBounds(30, 310, 245, 35);
        inputPanel.add(clearButton);

        JPanel outputPanel = new JPanel();
        outputPanel.setLayout(null);
        outputPanel.setBackground(Color.WHITE);
        outputPanel.setBounds(375, 85, 335, 210);
        outputPanel.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        add(outputPanel);

        JLabel outputTitle = new JLabel("Converted Values");
        outputTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        outputTitle.setBounds(85, 15, 200, 30);
        outputPanel.add(outputTitle);

        celsiusOutput = createOutputLabel("Celsius: --", 35, 65);
        fahrenheitOutput = createOutputLabel("Fahrenheit: --", 35, 105);
        kelvinOutput = createOutputLabel("Kelvin: --", 35, 145);

        outputPanel.add(celsiusOutput);
        outputPanel.add(fahrenheitOutput);
        outputPanel.add(kelvinOutput);

        JPanel statusPanel = new JPanel();
        statusPanel.setLayout(null);
        statusPanel.setBackground(Color.WHITE);
        statusPanel.setBounds(375, 315, 335, 150);
        statusPanel.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        add(statusPanel);

        JLabel statusTitle = new JLabel("Temperature Status");
        statusTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        statusTitle.setBounds(70, 20, 230, 30);
        statusPanel.add(statusTitle);

        statusOutput = new JLabel("Status will appear here", SwingConstants.CENTER);
        statusOutput.setFont(new Font("Segoe UI", Font.BOLD, 17));
        statusOutput.setBounds(25, 75, 280, 35);
        statusPanel.add(statusOutput);

        tableModel = new DefaultTableModel(
                new String[]{"Input", "Unit", "Celsius", "Fahrenheit", "Kelvin"}, 0
        );

        JTable historyTable = new JTable(tableModel);
        historyTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        historyTable.setRowHeight(24);

        JScrollPane scrollPane = new JScrollPane(historyTable);
        scrollPane.setBounds(35, 480, 675, 40);
        add(scrollPane);

        convertButton.addActionListener(e -> convertTemperature());
        clearButton.addActionListener(e -> clearFields());

        setVisible(true);
    }

    private JLabel createOutputLabel(String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 17));
        label.setBounds(x, y, 270, 30);
        return label;
    }

    private void convertTemperature() {
        try {
            String inputText = inputField.getText().trim();

            if (inputText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a temperature value.");
                return;
            }

            double inputTemp = Double.parseDouble(inputText);
            String unit = unitBox.getSelectedItem().toString();

            double celsius, fahrenheit, kelvin;

            if (unit.equals("Celsius")) {
                celsius = inputTemp;
                fahrenheit = (celsius * 9 / 5) + 32;
                kelvin = celsius + 273.15;
            } else if (unit.equals("Fahrenheit")) {
                fahrenheit = inputTemp;
                celsius = (fahrenheit - 32) * 5 / 9;
                kelvin = celsius + 273.15;
            } else {
                if (inputTemp < 0) {
                    JOptionPane.showMessageDialog(this, "Kelvin cannot be below 0.");
                    return;
                }
                kelvin = inputTemp;
                celsius = kelvin - 273.15;
                fahrenheit = (celsius * 9 / 5) + 32;
            }

            if (kelvin < 0) {
                JOptionPane.showMessageDialog(this, "Temperature cannot be below absolute zero.");
                return;
            }

            celsiusOutput.setText("Celsius: " + String.format("%.2f °C", celsius));
            fahrenheitOutput.setText("Fahrenheit: " + String.format("%.2f °F", fahrenheit));
            kelvinOutput.setText("Kelvin: " + String.format("%.2f K", kelvin));

            statusOutput.setText(getTemperatureStatus(celsius));

            tableModel.addRow(new Object[]{
                    String.format("%.2f", inputTemp),
                    unit,
                    String.format("%.2f", celsius),
                    String.format("%.2f", fahrenheit),
                    String.format("%.2f", kelvin)
            });

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter numbers only. Example: 36.5");
        }
    }

    private String getTemperatureStatus(double celsius) {
        if (celsius <= 0) {
            return "Freezing Condition";
        } else if (celsius <= 15) {
            return "Cold Temperature";
        } else if (celsius <= 30) {
            return "Normal Temperature";
        } else if (celsius <= 45) {
            return "Hot Temperature";
        } else {
            return "Extreme Heat";
        }
    }

    private void clearFields() {
        inputField.setText("");
        unitBox.setSelectedIndex(0);
        celsiusOutput.setText("Celsius: --");
        fahrenheitOutput.setText("Fahrenheit: --");
        kelvinOutput.setText("Kelvin: --");
        statusOutput.setText("Status will appear here");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TemperatureConverter::new);
    }
}