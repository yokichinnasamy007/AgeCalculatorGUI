import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class AgeCalculatorGUI extends JFrame {

    private JTextField dayField, monthField, yearField;
    private JButton calcButton;
    private JLabel resultLabel;
    private DefaultListModel<String> recordListModel;
    private JList<String> recordList;

    // Stores past records as strings
    private java.util.List<String> pastRecords = new ArrayList<>();

    public AgeCalculatorGUI() {
        setTitle("Age Calculator");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen
        setLayout(new BorderLayout());

        // Input panel for birthdate
        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.add(new JLabel("Day:"));
        dayField = new JTextField(2);
        inputPanel.add(dayField);

        inputPanel.add(new JLabel("Month:"));
        monthField = new JTextField(2);
        inputPanel.add(monthField);

        inputPanel.add(new JLabel("Year:"));
        yearField = new JTextField(4);
        inputPanel.add(yearField);

        calcButton = new JButton("Calculate Age");
        inputPanel.add(calcButton);

        add(inputPanel, BorderLayout.NORTH);

        // Result label
        resultLabel = new JLabel("Enter birthdate and click 'Calculate Age'");
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(resultLabel, BorderLayout.CENTER);

        // List to show past records
        recordListModel = new DefaultListModel<>();
        recordList = new JList<>(recordListModel);
        JScrollPane scrollPane = new JScrollPane(recordList);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Past Records"));
        scrollPane.setPreferredSize(new Dimension(380, 150));
        add(scrollPane, BorderLayout.SOUTH);

        // Button action
        calcButton.addActionListener(e -> calculateAge());

    }

    private void calculateAge() {
        try {
            int day = Integer.parseInt(dayField.getText().trim());
            int month = Integer.parseInt(monthField.getText().trim());
            int year = Integer.parseInt(yearField.getText().trim());

            LocalDate birthDate = LocalDate.of(year, month, day);
            LocalDate currentDate = LocalDate.now();

            if (birthDate.isAfter(currentDate)) {
                resultLabel.setText("Birthdate can't be in the future!");
                return;
            }

            Period age = Period.between(birthDate, currentDate);

            String ageStr = String.format("Age: %d years, %d months, %d days",
                    age.getYears(), age.getMonths(), age.getDays());

            resultLabel.setText(ageStr);

            // Save record
            String record = birthDate.format(DateTimeFormatter.ISO_DATE) + " -> " + ageStr;
            pastRecords.add(record);
            recordListModel.addElement(record);

            // Clear input fields
            dayField.setText("");
            monthField.setText("");
            yearField.setText("");

        } catch (Exception ex) {
            resultLabel.setText("Invalid input! Please enter valid numbers.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new AgeCalculatorGUI().setVisible(true);
        });
    }
}
