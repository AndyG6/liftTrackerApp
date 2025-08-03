package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import model.Exercise;
import model.Workouts;

public class DateView extends JPanel {
    protected Workouts workouts;
    private JLabel titleLabel;
    private JTextField dateField;
    private JScrollPane scrollPane;
    private JEditorPane editorPane;

    public DateView(Workouts workouts) {
        this.workouts = workouts;
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        setupLayout();
    }

    // MODIFIES: this
    // EFFECTS: Creates a scrollpane
    private JScrollPane createScrollPane() {
        JEditorPane editorPane = createEditorPane();
        scrollPane = new JScrollPane(editorPane);
        scrollPane.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        return scrollPane;
    }

    // MODIFIES: this
    // EFFECTS: creates an editor pane
    private JEditorPane createEditorPane() {
        editorPane = new JEditorPane();
        editorPane.setEditable(false);
        return editorPane;
    }

    // EFFECTS: returns the workout history by date
    public String workoutHistory(String dateWanted) {
        return printQuery(workouts.getWorkouts(dateWanted));
    }

    // EFFECTS: Prints the logged exercise and adds it to list of workouts
    private String printQuery(ArrayList<Exercise> lifts) {
        String exerciseList = "";
        for (Exercise e : lifts) {
            exerciseList = exerciseList +  e.getDate() + ": Logged exercise " + e.getExercise()
                + " at " + e.getWeight() + "lbs for " + e.getReps() + " reps" + "\n";
        }
        return exerciseList;
    }

    // MODIFIES: this
    // EFFECTS: sets up the layout according to BorderLayout
    private void setupLayout() {
        titleLabel = new JLabel("View by Date", JLabel.LEFT);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 0));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("View date:"));
        dateField = new JTextField(15); 
        searchPanel.add(dateField);
        ActionListener enterAction = e -> editorPane.setText(workoutHistory(dateField.getText().trim()));
        dateField.addActionListener(enterAction);

        JPanel northPanel = new JPanel(new BorderLayout());
        northPanel.add(titleLabel, BorderLayout.NORTH);
        northPanel.add(searchPanel, BorderLayout.SOUTH);
        northPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        scrollPane = createScrollPane();

        add(northPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }
}
