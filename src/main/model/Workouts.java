package model;

import java.util.ArrayList;

public class Workouts {
    private ArrayList<Exercise> workouts;

    // EFFECTS: Initializes a workout list with no items
    public Workouts() {
        workouts = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: Adds the logged exercise into the current list of workouts
    public void add(Exercise exercise) {
        workouts.add(exercise);
    }

    // EFFECTS: returns the history of a certain exercise type
    public ArrayList<Exercise> getExercises(String exWanted) {
        ArrayList<Exercise> tempList = new ArrayList<Exercise>();
        for (Exercise i : workouts) {
            if (i.getExercise().equals(exWanted)) {
                tempList.add(i);
            }
        }
        return tempList;
    }

    // EFFECTS: returns the history of workouts by date
    public ArrayList<Exercise> getWorkouts(String dateWanted) {
        ArrayList<Exercise> tempList = new ArrayList<Exercise>();
        for (Exercise i : workouts) {
            if (i.getDate().equals(dateWanted)) {
                tempList.add(i);
            }
        }
        return tempList;
    }

    // EFFECTS: returns the history of workouts
    public ArrayList<Exercise> workoutHistory() {
        return workouts;
    }
}
