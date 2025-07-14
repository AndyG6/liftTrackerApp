package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class WorkoutsTest {
    private Workouts workouts;
    private Exercise e1;
    private Exercise e2;
    private Exercise e3;

    @BeforeEach
    public void setUp() {
        workouts = new Workouts();
        e1 = new Exercise("2024-07-13");
        e2 = new Exercise("2024-07-13");
        e3 = new Exercise("2024-07-14");
    }

    // @BeforeEach
    // public void setExercise(Exercise exercise) {
    //     workouts.add(exercise);
    // }

    @Test
    public void testConstructor() {
        assertTrue(workouts.workoutHistory().isEmpty());
    }

    @Test
    public void testAddExercise() {
        workouts.add(e1);
        assertEquals(1, workouts.workoutHistory().size());
        assertEquals(e1, workouts.workoutHistory().get(0));
    }

    @Test
    public void testGetExercisesByName() {
        e1.addExercise("Bench Press");
        e2.addExercise("Shoulder Press");
        e3.addExercise("Bench Press");
        workouts.add(e1);
        workouts.add(e2);
        workouts.add(e3);

        List<Exercise> benchList = workouts.getExercises("Bench Press");
        assertEquals(2, benchList.size());
        assertTrue(benchList.contains(e1));
        assertTrue(benchList.contains(e3));
    }

    @Test
    public void testGetWorkoutsByDate() {
        workouts.add(e1);
        workouts.add(e2);
        workouts.add(e3);

        List<Exercise> dayOneList = workouts.getWorkouts("2024-07-13");
        assertEquals(2, dayOneList.size());
        assertTrue(dayOneList.contains(e1));
        assertTrue(dayOneList.contains(e2));
    }

    @Test
    public void testWorkoutHistory() {
        workouts.add(e1);
        workouts.add(e2);
        assertEquals(2, workouts.workoutHistory().size());
        assertEquals(e1, workouts.workoutHistory().get(0));
        assertEquals(e2, workouts.workoutHistory().get(1));
    }
}
