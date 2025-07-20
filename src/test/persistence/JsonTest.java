package persistence;

import model.Exercise;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JsonTest {
    protected void checkExercise(String date, String exerciseName, Integer weight, Integer reps, Exercise exercise) {
        assertEquals(date, exercise.getDate());
        assertEquals(exercise, exercise.getExercise());
        assertEquals(weight, exercise.getWeight());
        assertEquals(reps, exercise.getReps());
    }
}
