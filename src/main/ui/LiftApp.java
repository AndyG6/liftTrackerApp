package ui;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import model.Exercise;
import model.Workouts;
import persistence.JsonReader;
import persistence.JsonWriter;

// Workout tracker App
public class LiftApp {
    private static final String JSON_STORE = "./data/workout.json";
    private Scanner input;
    private Workouts workouts;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // EFFECTS: runs the LiftApp application and makes a workout loglist with
    // no items
    public LiftApp() throws FileNotFoundException{
        workouts = new Workouts();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        runLift();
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
        logExercise(newLift);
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
    private void logExercise(Exercise lift) {
        System.out.println("\n" + lift.getDate() + ": Logged exercise " + lift.getExercise()
                + " at " + lift.getWeight() + "lbs for " + lift.getReps() + " reps");
    }

    // EFFECTS: Prints the logged exercise and adds it to list of workouts
    private void printQuery(ArrayList<Exercise> lifts) {
        for (Exercise e : lifts) {
            logExercise(e);
        }
    }

    
}
