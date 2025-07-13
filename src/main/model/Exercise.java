package model;

public class Exercise {
    // private static int nextWorkoutId = 1;
    // private int id;
    private String exercise;
    private int weight;
    private int reps;

    // REQUIRES: exercises string not be null or empty, sets and reps must be ints
    // EFFECTS: exercise be called with its exercise type, sets and reps to 0
    public Exercise(String exerciseName) {
        exercise = exerciseName;
        weight = 0;
        reps = 0;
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

    public int addWeight(int amount) {
        weight += amount;
        return weight;
    }

    public int addReps(int amount) {
        reps += amount;
        return reps;
    }
}
