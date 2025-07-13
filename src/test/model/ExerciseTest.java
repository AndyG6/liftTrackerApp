package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ExerciseTest {
    private Exercise exercise;

    @BeforeEach
    void setUp() {
        exercise = new Exercise("2025-07-13");
    }

    @Test
    void testConstructorDefaults() {
        assertEquals("", exercise.getExercise());
        assertEquals(0, exercise.getWeight());
        assertEquals(0, exercise.getReps());
        assertEquals("2025-07-13", exercise.getDate()); 
    }

    @Test
    void testAddExercise() {
        String result = exercise.addExercise("Bench Press");
        assertEquals("Bench Press", result);
        assertEquals("Bench Press", exercise.getExercise());
    }

    @Test
    void testAddWeight() {
        assertEquals(50, exercise.addWeight(50));
        assertEquals(90, exercise.addWeight(40));
    }

    @Test
    void testAddReps() {
        assertEquals(8, exercise.addReps(8));
        assertEquals(15, exercise.addReps(7));
    }
}
