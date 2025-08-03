package ui;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

import model.Exercise;
import model.Workouts;

public class HistoryView extends JPanel {
    protected Workouts workouts;
    private JLabel titleLabel;
    private JScrollPane scrollPane;
    private JPanel graphPanel;

    public HistoryView(Workouts workouts) {
        this.workouts = workouts;
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        setupLayout();
    }

    // MODIFIES: this
    // EFFECTS: Creates a scrollpane
    private JScrollPane createScrollPane() {
        // JEditorPane textPane = new JEditorPane();
        // scrollPane = new JScrollPane(textPane);
        // te.setText(workoutHistory());
        // return scrollPane;
        JEditorPane editorPane = createEditorPane();
        scrollPane = new JScrollPane(editorPane);
        scrollPane.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        return scrollPane;
    }

    // MODIFIES: this
    // EFFECTS: Creates an editor pane
    private JEditorPane createEditorPane() {
        JEditorPane editorPane = new JEditorPane();
        editorPane.setEditable(false);
        editorPane.setText(workoutHistory());
        return editorPane;
    }

    // EFFECTS: returns a string of all workouts
    public String workoutHistory() {
        return printQuery(workouts.workoutHistory());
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
    // EFFECTS: sets up the layout of the history view panel according to BorderLayout
    private void setupLayout() {
        titleLabel = new JLabel("Workout History", JLabel.LEFT);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 0));

        scrollPane = createScrollPane();
        

        graphPanel = createGraph();
        add(titleLabel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(graphPanel, BorderLayout.SOUTH);
    }

    // MODIFIES: this
    // EFFECTS: Creates a graph
    private JPanel createGraph() {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        for (Exercise e : workouts.workoutHistory()) {
            dataset.addValue(e.getWeight(), e.getExercise(), e.getDate());
        }

        JFreeChart chart = ChartFactory.createLineChart(
                "Weight Progress",         // Chart title
                "Date",                    // X-axis label
                "Weight (lbs)",            // Y-axis label
                dataset                    // Dataset
        );

        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new Dimension(500, 300));
        return chartPanel;
    }
}
