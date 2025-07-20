package model;

import org.json.JSONObject;

import persistence.Writable;

public class Exercise implements Writable {
    private String date;
    private String exercise;
    private int weight;
    private int reps;

    // REQUIRES: exercises string not be null or empty, sets and reps must be ints
    // EFFECTS: exercise be called with its exercise type, sets and reps to 0,
    // exercise to empty
    public Exercise(String date) {
        this.date = date;
        exercise = "";
        weight = 0;
        reps = 0;
    }

    // EFFECTS: Returns the date of the logged exercise
    public String getDate() {
        return date;
    }
    
    // EFFECTS: Returns the exercise type of the logged exercise
    public String getExercise() {
        return exercise;
    }

    // EFFECTS: Returns the weight of the logged exercise
    public int getWeight() {
        return weight;
    }

    // EFFECTS: Returns the reps of the logged exercise
    public int getReps() {
        return reps;
    }

    // MODIFIES: this
    // EFFECTS: sets the name of the exercise and returns the new exercise name
    public String addExercise(String name) {
        exercise = name;
        return exercise;
    }

    // MODIFIES: this
    // EFFECTS: sets the weight of the exercise and returns the new exercise weight
    public int addWeight(int amount) {
        weight += amount;
        return weight;
    }

    // MODIFIES: this
    // EFFECTS: sets the reps of the exercise and returns the new exercise reps
    public int addReps(int amount) {
        reps += amount;
        return reps;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("date", date);
        json.put("exercise", exercise);
        json.put("weight", weight);
        json.put("reps", reps);
        return json;
    }

}
