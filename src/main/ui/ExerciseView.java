package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

import model.Exercise;
import model.Workouts;

public class ExerciseView extends JPanel {
    protected Workouts workouts;
    private JScrollPane scrollPane;
    private JTextField exerciseField;
    private JPanel graphPanel;
    private JEditorPane editorPane;

    public ExerciseView(Workouts workouts) {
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
    // EFFECTS: Creates an editor pane
    private JEditorPane createEditorPane() {
        editorPane = new JEditorPane();
        editorPane.setEditable(false);
        return editorPane;
    }

    // EFFECTS: prints workout history according to exercise
    public String workoutHistory(String exWanted) {
        return printQuery(workouts.getExercises(exWanted));
    }

    // EFFECTS: Prints the logged exercise and adds it to list of workouts
    private String printQuery(ArrayList<Exercise> lifts) {
        String exerciseList = "";
        for (Exercise e : lifts) {
            exerciseList = exerciseList + e.getDate() + ": Logged exercise " + e.getExercise()
                    + " at " + e.getWeight() + "lbs for " + e.getReps() + " reps" + "\n";
        }
        return exerciseList;
    }

    // MODIFIES: this
    // EFFECTS: Sets up exerciseView panel according to BorderLayout
    private void setupLayout() {
        // Combinging title label and jtextfield into one (NORTH)Panel
        JLabel titleLabel = new JLabel("View exercises", JLabel.LEFT);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 0));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("View exercise:"));
        exerciseField = new JTextField(15);
        searchPanel.add(exerciseField);
        ActionListener enterAction = e -> {
            editorPane.setText(workoutHistory(exerciseField.getText().trim()));
            updateGraphPanel();
        };
        exerciseField.addActionListener(enterAction);

        JPanel northPanel = new JPanel(new BorderLayout());
        northPanel.add(titleLabel, BorderLayout.NORTH);
        northPanel.add(searchPanel, BorderLayout.SOUTH);
        northPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        scrollPane = createScrollPane();

        graphPanel = createGraph();

        add(northPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(graphPanel, BorderLayout.SOUTH);
    }

    // MODIFIES: this
    // EFFECTS: Creates a graph
    private JPanel createGraph() {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        for (Exercise e : workouts.getExercises(exerciseField.getText().trim())) {
            dataset.addValue(e.getWeight(), e.getExercise(), e.getDate());
        }

        JFreeChart chart = ChartFactory.createLineChart(
                "Weight Progress", // Chart title
                "Date", // X-axis label
                "Weight (lbs)", // Y-axis label
                dataset // Dataset
        );

        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new Dimension(400, 240));
        return chartPanel;
    }

    // MODIFIES: this
    // EFFECTS: removes the old graph panel, updates the new graph
    private void updateGraphPanel() {
        remove(graphPanel);

        graphPanel = createGraph(); 
        add(graphPanel, BorderLayout.SOUTH);
        revalidate();
        repaint();
    }
}
