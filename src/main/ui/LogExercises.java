package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import model.Exercise;
import model.Workouts;

public class LogExercises extends JPanel {
    protected Workouts workouts;
    private JTextField dateField;
    private JTextField exerciseField;
    private JTextField weightField;
    private JTextField repsField;
    private JButton logButton;
    private JButton clearButton;

    // Constructor takes the workouts object to log exercises to
    public LogExercises(Workouts workouts) {
        this.workouts = workouts;
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        initializeComponents();
        setupLayout();
        addActionListeners();
    }

    private void initializeComponents() {
        // Input fields
        dateField = new JTextField();
        dateField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        dateField.setBorder(createFieldBorder());

        exerciseField = new JTextField();
        exerciseField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        exerciseField.setBorder(createFieldBorder());

        weightField = new JTextField();
        weightField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        weightField.setBorder(createFieldBorder());

        repsField = new JTextField();
        repsField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        repsField.setBorder(createFieldBorder());

        // Buttons
        logButton = new JButton("Log Exercise");
        logButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        logButton.setBackground(new Color(72, 187, 120));
        logButton.setForeground(Color.WHITE);
        logButton.setFocusPainted(false);

        clearButton = new JButton("Clear Fields");
        clearButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        clearButton.setBackground(new Color(237, 137, 54));
        clearButton.setForeground(Color.WHITE);
        clearButton.setFocusPainted(false);
    }

    private void setupLayout() {
        // Title
        JLabel titleLabel = new JLabel("Log New Exercise", JLabel.LEFT);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 0));

        // Input form
        JPanel formPanel = createFormPanel();

        // Main layout
        add(titleLabel, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
    }

    private JPanel createFormPanel() {
        JPanel formPanel = new JPanel(new BorderLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        // Input fields in center
        JPanel fieldsPanel = new JPanel(new GridLayout(4, 2, 10, 15));
        fieldsPanel.setBackground(Color.WHITE);

        fieldsPanel.add(new JLabel("Date (MM-DD-YYYY):"));
        fieldsPanel.add(dateField);
        fieldsPanel.add(new JLabel("Exercise:"));
        fieldsPanel.add(exerciseField);
        fieldsPanel.add(new JLabel("Weight (lbs):"));
        fieldsPanel.add(weightField);
        fieldsPanel.add(new JLabel("Reps:"));
        fieldsPanel.add(repsField);

        // Buttons at bottom
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(30, 0, 0, 0));
        buttonPanel.add(logButton);
        buttonPanel.add(clearButton);

        formPanel.add(fieldsPanel, BorderLayout.CENTER);
        formPanel.add(buttonPanel, BorderLayout.SOUTH);

        return formPanel;
    }

    private void addActionListeners() {
        logButton.addActionListener(e -> logExercise());
        clearButton.addActionListener(e -> clearFields());

        // Enter key in any field triggers log
        ActionListener enterAction = e -> logExercise();
        dateField.addActionListener(enterAction);
        exerciseField.addActionListener(enterAction);
        weightField.addActionListener(enterAction);
        repsField.addActionListener(enterAction);
    }

    private void logExercise() {
        // Get input values
        String date = dateField.getText().trim();
        String exerciseName = exerciseField.getText().trim();
        String weightText = weightField.getText().trim();
        String repsText = repsField.getText().trim();

        int weight = Integer.parseInt(weightText);
        int reps = Integer.parseInt(repsText);

        // Create and add exercise
        Exercise newExercise = new Exercise(date);
        newExercise.addExercise(exerciseName);
        newExercise.addWeight(weight);
        newExercise.addReps(reps);

        workouts.add(newExercise);

        // Show success and update display
        showSuccess(printExercise(newExercise));
        clearFields();
    }
    private void clearFields() {
        dateField.setText("");
        exerciseField.setText("");
        weightField.setText("");
        repsField.setText("");
        dateField.requestFocus(); // Focus back to first field
    }

    private void showSuccess(String message) {
        JOptionPane.showMessageDialog(this, message, "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    // EFFECTS: Prints the logged exercise and adds it to list of workouts
    private String printExercise(Exercise lift) {
        return ("\n" + lift.getDate() + ": Logged exercise " + lift.getExercise()
                + " at " + lift.getWeight() + "lbs for " + lift.getReps() + " reps");
    }

    private javax.swing.border.Border createFieldBorder() {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(10, 10, 8, 10),
                BorderFactory.createLineBorder(Color.LIGHT_GRAY));
    }

}