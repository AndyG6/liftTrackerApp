package persistence;

import model.Exercise;
import model.Workouts;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonWriterTest extends JsonTest {

    @Test
    void testWriterInvalidFile() {
        Workouts wo = new Workouts();
        JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
        writer.open();
        fail("IOException was expected");
    }

    @Test
    void testWriterEmptyWorkout() {
        Workouts wo = new Workouts();
        JsonWriter writer = new JsonWriter("./data/testWriterEmptyWorkout.json");
        writer.open();
        writer.write(wo);
        writer.close();

        JsonReader reader = new JsonReader("./data/testWriterEmptyWorkout.json");
        wo = reader.read();
        assertEquals(0, wo.numExercises());
    }

    @Test
    void testWriterGeneralWorkout() {
        Workouts wo = new Workouts();
        wo.add(new Exercise("07-01-2025"));
        wo.add(new Exercise("07-02-2025"));
        ArrayList<Exercise> exercises = wo.workoutHistory();
        exercises.get(0).addExercise("Bicep Curls");
        exercises.get(0).addWeight(135);
        exercises.get(0).addReps(4);
        exercises.get(1).addExercise("Squat");
        exercises.get(1).addWeight(275);
        exercises.get(1).addReps(6);
        JsonWriter writer = new JsonWriter("./data/testWriterGeneralWorkout.json");
        writer.open();
        writer.write(wo);
        writer.close();
        JsonReader reader = new JsonReader("./data/testWriterGeneralWorkout.json");
        wo = reader.read();
        assertEquals(2, exercises.size());
        checkExercise("07-01-2025","Bicep Curls", 135, 4, exercises.get(0));
        checkExercise("07-01-2025","Squat", 275, 6, exercises.get(1));
    }
}