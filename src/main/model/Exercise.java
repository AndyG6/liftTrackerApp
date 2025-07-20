package model;

import org.json.JSONObject;

import persistence.Writable;

public class Exercise implements Writable {
    private String date;
    private String exercise;
    private int weight;
    private int reps;

    // REQUIRES: exercises string not be null or empty, sets and reps must be ints
    // EFFECTS: exercise be called with its exercise type, sets and reps to 0, exercise to empty
    public Exercise(String date) {
        this.date = date;
        exercise = "";
        weight = 0;
        reps = 0;
    }

    public String getDate() {
        return date;
    }
    
    public String getExercise() {
        return exercise;
    }
    
    public int getWeight() {
        return weight;
    }

    public int getReps() {
        return reps;
    }

    public String addExercise(String name) {
        exercise = name;
        return exercise;
    }

    public int addWeight(int amount) {
        weight += amount;
        return weight;
    }

    public int addReps(int amount) {
        reps += amount;
        return reps;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        // json.put("name", name);
        // json.put("category", category);
        return json;
    }

}
