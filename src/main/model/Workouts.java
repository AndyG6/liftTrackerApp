package model;

import java.util.ArrayList;

public class Workouts {
    private ArrayList<Exercise> workouts;
    
    // EFFECTS: Initializes a workout list with no items
    public Workouts() {
        workouts = new ArrayList<>();
    }

    // EFFECTS: Adds the logged exercise into the current list of workouts
    public void add(Exercise exercise) {
        workouts.add(exercise);
    }
    
    // EFFECTS: returns the history of a certain exercise type
    public void getExercises(String exWanted) {
        for (Exercise i: workouts) {
            if (i.getExercise().equals(exWanted)) {
                printExercise(i);
            }
        }
    }

    // EFFECTS: returns the history of workouts by date
    public void getWorkouts(String dateWanted) {
        for (Exercise i: workouts) {
            if (i.getDate().equals(dateWanted)) {
                printExercise(i);
            }
        }
    }

    // EFFECTS: Prints the logged exercise and adds it to list of workouts
    public void printExercise(Exercise lift) {
        System.out.println("\n" + lift.getDate() + ": Logged exercise " + lift.getExercise()
                + " at " + lift.getWeight() + "lbs for " + lift.getReps() + " reps");
    }
    public void workoutHistory() {
        for (Exercise ex : workouts) {
            printExercise(ex);
        }
    }
}
