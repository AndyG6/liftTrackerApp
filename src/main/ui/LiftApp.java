package ui;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSplitPane;

import java.awt.*;

import model.Exercise;
import model.Workouts;
import persistence.JsonReader;
import persistence.JsonWriter;

// Workout tracker App
public class LiftApp extends JFrame {
    private static final String JSON_STORE = "./data/workout.json";
    private static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();
    private static final double SCREEN_WIDTH = (SCREEN_SIZE.width * 0.3);
    private static final double SCREEN_HEIGHT = (SCREEN_SIZE.height * 0.45);
    private Scanner input;
    protected Workouts workouts;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private JPanel sidebar;
    private JPanel mainPanel;
    private LogExercises logExercisePanel;
    private HistoryView historyViewPanel;
    private ExerciseView exerciseViewPanel;
    private DateView dateViewPanel;

    // EFFECTS: runs the LiftApp application and makes a workout loglist with
    // no items
    public LiftApp() throws FileNotFoundException {
        super("LiftApp");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setPreferredSize(new Dimension((int) SCREEN_WIDTH, (int) SCREEN_HEIGHT));
        setLayout(new BorderLayout());
        workouts = new Workouts();
        logExercisePanel = new LogExercises(workouts, this);
        createAllPanels();
        sidebar = createSideBar();

        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.add(logExercisePanel, BorderLayout.CENTER);
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, sidebar, mainPanel);
        splitPane.setDividerLocation((int) (SCREEN_WIDTH * 0.3)); // initial divider
        splitPane.setResizeWeight(0.3); // sidebar keeps size 30% of main panel
        add(splitPane, BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
    }

    // MODIFIES: this
    // EFFECTS: Creates the sidebar
    private JPanel createSideBar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new GridLayout(6, 1));
        sidebar.setBackground(Color.LIGHT_GRAY);
        JButton homeButton = createSidebarButton("Home");
        JButton dateView = createSidebarButton("View by Date");
        JButton exerciseView = createSidebarButton("View exercises");
        JButton historyView = createSidebarButton("View history");
        JButton saveButton = createSidebarButton("Save");
        JButton loadButton = createSidebarButton("Load");
        sidebar.add(homeButton);
        sidebar.add(dateView);
        sidebar.add(exerciseView);
        sidebar.add(historyView);
        sidebar.add(saveButton);
        sidebar.add(loadButton);
        saveButton.addActionListener(e -> saveWorkouts());
        loadButton.addActionListener(e -> loadWorkouts());
        exerciseView.addActionListener(e -> switchPanel(exerciseViewPanel));
        homeButton.addActionListener(e -> switchPanel(logExercisePanel));
        historyView.addActionListener(e -> switchPanel(historyViewPanel));
        dateView.addActionListener(e -> switchPanel(dateViewPanel));
        return sidebar;
    }


    // MODIFIES: this
    // EFFECTS: creates all panels
    protected void createAllPanels() {
        // Each panel is its own class that extends JPanel (LogExercise panel alr created at start)
        dateViewPanel = new DateView(workouts); 
        exerciseViewPanel = new ExerciseView(workouts); 
        logExercisePanel = new LogExercises(workouts, this);
        historyViewPanel = new HistoryView(workouts); 
    }

    // MODIFIES: this
    // EFFECTS: Swaps the mainpanel with the parameter panel
    private JPanel switchPanel(JPanel panel) {
        mainPanel.removeAll();
        mainPanel.add(panel);
        mainPanel.revalidate();
        mainPanel.repaint();
        return panel;
    }

    // MODIFIES: this
    // EFFECTS: creates a button which fills the entire area it is designated to be
    // in
    private JButton createSidebarButton(String text) {
        JButton button = new JButton(text);
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, button.getPreferredSize().height));
        button.setFocusPainted(false); // Removes dotted focus border
        button.setBorderPainted(false); // Hides the border outline
        button.setContentAreaFilled(false); // Makes background transparent
        button.setOpaque(false); // Ensures transparency
        button.setAlignmentX(Component.CENTER_ALIGNMENT); // Keeps them centered

        button.setFont(new Font("SansSerif", Font.PLAIN, 16));
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20)); // top, left, bottom, right
        return button;
    }

    // MODIFIES: this
    // EFFECTS: shows a success panel
    private void showSuccess(String message) {
        JOptionPane.showMessageDialog(this, message, "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    // MODIFIES: this
    // EFFECTS: save workout to file
    private void saveWorkouts() {
        try {
            jsonWriter.open();
            jsonWriter.write(workouts);
            jsonWriter.close();
            System.out.println("Saved to " + JSON_STORE);
            showSuccess("Saved to" + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads workouts from file
    private void loadWorkouts() {
        try {
            workouts = jsonReader.read();
            System.out.println("Loaded from " + JSON_STORE);
            createAllPanels();
            showSuccess("Loaded from" + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }
}
