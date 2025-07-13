package ui;

import java.util.ArrayList;
import java.util.Scanner;

import model.Exercise;

// Workout tracker App
public class LiftApp {
    private ArrayList<String> workouts;
    private Scanner input;

    // EFFECTS: runs the LiftApp application and makes a workout loglist with 
    // no items
    public LiftApp() {
        workouts = new ArrayList<>();
        runLift();
    }

    // MODIFIES: this
    // EFFECTS: processes user input
    private void runLift() {
        boolean keepGoing = true;
        String command = null;
        input = new Scanner(System.in);

        while (keepGoing) {
            displayMenu();
            command = input.nextLine();
            command = command.toLowerCase();

            logExercise(command);
        }

        System.out.println("\nGoodbye!");
    }

    // MODIFIES: this
    // EFFECTS: logs exercise, then reps, then adds them to a list of exercises
    private void logExercise(String exercise) {
        Exercise newLift = new Exercise(exercise);
        System.out.print("What weight did you do?\n");
        int weightAmount = input.nextInt();

        logWeight(newLift,weightAmount);
    }

    private void logWeight(Exercise lift, int weightAmount) {
        lift.addWeight(weightAmount);
        System.out.print("For how many reps?\n");
        int repsAmount = input.nextInt();

        logReps(lift, repsAmount);
    }

    private void logReps(Exercise lift, int repsAmount) {
        lift.addReps(repsAmount);
        printExercise(lift);
    }

    private void printExercise(Exercise lift) {
        workouts.add("Logged exercise " + lift.getExercise() 
        + " at " + lift.getWeight() + "lbs for " + lift.getReps() + " reps");
        System.out.println(workouts);
    }

    private void displayMenu() {
        System.out.println("\nWhat Workout would you like to log?");
    }
}
