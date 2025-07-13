package ui;

import java.util.ArrayList;
import java.util.Scanner;
import model.Exercise;

// Workout tracker App
public class LiftApp {
    private ArrayList<Exercise> workouts;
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
        String command;

        input = new Scanner(System.in);

        while (keepGoing) {
            displayMenu();
            command = input.nextLine();

            if (command.equals("5")) {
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
        System.out.println("\t5. Quit");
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
            getExercises(command);
            } else if (command.equals("2")) {
            System.out.println("What date would you like to see?");
            command = input.nextLine();  
            getWorkouts(command);
            } else if (command.equals("3")) {
            workoutHistory();
        } else {
            System.out.println("Selection not valid...");
        }
    }

    // EFFECTS: returns the history of a certain exercise type
    private void getExercises(String exWanted) {
        for (Exercise i: workouts) {
            if (i.getExercise().equals(exWanted)) {
                printExercise(i);
            }
        }
    }

    // EFFECTS: returns the history of workouts by date
    private void getWorkouts(String dateWanted) {
        for (Exercise i: workouts) {
            if (i.getDate().equals(dateWanted)) {
                printExercise(i);
            }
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
    private void workoutHistory() {
        for (Exercise ex : workouts) {
            printExercise(ex);
        }
    }
}
