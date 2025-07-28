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

    // EFFECTS: runs the LiftApp application and makes a workout loglist with
    // no items
    public LiftApp() throws FileNotFoundException {
        super("LiftApp");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setPreferredSize(new Dimension((int) SCREEN_WIDTH, (int) SCREEN_HEIGHT));
        setLayout(new BorderLayout());
        workouts = new Workouts();
        logExercisePanel = new LogExercises(workouts);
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
        runLift();
    }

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
        homeButton.addActionListener(e -> switchPanel(logExercisePanel));
        historyView.addActionListener(e -> switchPanel(historyViewPanel));
        return sidebar;
    }


    // MODIFIES: this
    // EFFECTS: creates all panels
    private void createAllPanels() {
        // Each panel is its own class that extends JPanel (LogExercise panel created at start)
        // dateViewPanel = new DateView(workouts); // New class
        // exerciseViewPanel = new ExerciseView(workouts); // New class
        historyViewPanel = new HistoryView(workouts); // New class
        // savePanel = new SaveView(); // New class
        // loadPanel = new LoadView(); // New class
    }

    // MODIFIES: mainPanel
    // EFFECTS: Swaps the mainpanel with the parameter panel
    private JPanel switchPanel(JPanel panel) {
        mainPanel.removeAll();
        mainPanel.add(panel);
        mainPanel.revalidate();
        mainPanel.repaint();
        return panel;
    }

    // MODIFIES: this
    // EFFECTS: processes user input
    private void runLift() {
        boolean keepGoing = true;
        String command;

        input = new Scanner(System.in);

        while (keepGoing) {
            displayMenu();
            command = input.nextLine();

            if (command.equals("q")) {
                keepGoing = false;
            } else {
                processCommand(command);
            }
        }

        System.out.println("\nGoodbye!");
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

    private void showSuccess(String message) {
        JOptionPane.showMessageDialog(this, message, "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    private void displayMenu() {
        System.out.println("\nWhat would you like to do?");
        System.out.println("\t1. See exercises"); // Sets and reps sorted by exercise
        System.out.println("\t2. See workouts by date"); // Sets, reps, and exercises sorted by date
        System.out.println("\t3. See workout history"); // Makes new workout with date
        System.out.println("\t4. Log new workout"); // Makes new workout with date
        System.out.println("\t5. Save exercises to file"); // Save exercises to file
        System.out.println("\t6. Loads exercises from file"); // Loads exercises from file
        System.out.println("\tq. Quit");
    }

    // MODIFIES: this
    // EFFECTS: processes user command
    private void processCommand(String command) {
        if (command.equals("4")) {
            System.out.println("What today's date?");
            command = input.nextLine();
            logExercise(command);
        } else if (command.equals("1")) {
            System.out.println("What exercise would you like to see?");
            command = input.nextLine();
            printExercises(command);
        } else if (command.equals("2")) {
            System.out.println("What date would you like to see?");
            command = input.nextLine();
            printWorkouts(command);
        } else if (command.equals("3")) {
            workoutHistory();
        } else if (command.equals("5")) {
            saveWorkouts();
        } else if (command.equals("6")) {
            loadWorkouts();
        } else {
            System.out.println("Selection not valid...");
        }
    }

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
            showSuccess("Loaded from" + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }

    // REQUIRES: the date input be a valid date format (MM/DD/YY)
    // MODIFIES: this
    // EFFECTS: logs the exercise, weight, and reps
    private void logExercise(String date) {
        Exercise newLift = new Exercise(date);
        System.out.println("What exercise did you do?");
        String exercise = input.nextLine();
        newLift.addExercise(exercise);
        // Input weight
        System.out.print("What weight did you do?\n");
        int weightAmount = input.nextInt();
        newLift.addWeight(weightAmount);

        // Input reps
        System.out.print("For how many reps?\n");
        int repsAmount = input.nextInt();
        input.nextLine();
        newLift.addReps(repsAmount);

        // Add the exercise to workout list
        workouts.add(newLift);

        // Print the exercise log
        printExercise(newLift);
    }

    // EFFECTS: Prints the logged exercise and adds it to list of workouts
    private void printExercise(Exercise lift) {
        System.out.println("\n" + lift.getDate() + ": Logged exercise " + lift.getExercise()
                + " at " + lift.getWeight() + "lbs for " + lift.getReps() + " reps");
    }

    // EFFECTS: returns the history of a certain exercise type
    public void printExercises(String exWanted) {
        printQuery(workouts.getExercises(exWanted));
    }

    // EFFECTS: returns the history of workouts by date
    public void printWorkouts(String dateWanted) {
        printQuery(workouts.getWorkouts(dateWanted));
    }

    public void workoutHistory() {
        printQuery(workouts.workoutHistory());
    }

    // EFFECTS: Prints the logged exercise and adds it to list of workouts
    private void printQuery(ArrayList<Exercise> lifts) {
        for (Exercise e : lifts) {
            printExercise(e);
        }
    }

}
