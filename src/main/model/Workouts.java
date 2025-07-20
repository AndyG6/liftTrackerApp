package model;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

public class Workouts implements Writable {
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

    // EFFECTS: returns the history of workouts
    // TODO: IMPLEMENT THE # OF EX IN WORKOUTS
    public int numExercises() {
        return workouts.size();
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        // json.put("name", name);
        // json.put("thingies", thingiesToJson());
        return json;
    }

    // EFFECTS: returns things in this workout list as a JSON array
    private JSONArray workoutsToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Exercise e : workouts) {
            jsonArray.put(e.toJson());
        }

        return jsonArray;
    }
}
