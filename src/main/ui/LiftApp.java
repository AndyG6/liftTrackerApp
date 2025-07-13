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
            System.out.println("What Workout would you like to log?");
            command = input.nextLine();
            if (command == "") {
                input.nextLine();
            }

            logExercise(command);
        }

        System.out.println("\nGoodbye!");
    }

    // MODIFIES: this
    // EFFECTS: logs the exercise, weight, and reps
    private void logExercise(String exercise) {
        Exercise newLift = new Exercise(exercise);

        // Input weight
        System.out.print("What weight did you do?\n");
        int weightAmount = input.nextInt();
        newLift.addWeight(weightAmount);

        // Input reps
        System.out.print("For how many reps?\n");
        int repsAmount = input.nextInt();
        newLift.addReps(repsAmount);

        // Print the exercise log
        printExercise(newLift);
    }

    private void printExercise(Exercise lift) {
        workouts.add("Logged exercise " + lift.getExercise()
                + " at " + lift.getWeight() + "lbs for " + lift.getReps() + " reps");
        System.out.println(workouts);
    }

}
