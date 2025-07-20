package persistence;

import model.Exercise;
import model.Workouts;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentFile() throws IOException {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        assertThrows(IOException.class, () -> reader.read());
    }

    @Test
    void testReaderEmptyWorkout() throws IOException {
        JsonReader reader = new JsonReader("./data/testReaderEmptyWorkout.json");
        Workouts wo = reader.read();
        assertEquals(0, wo.numExercises());
    }

    @Test
    void testReaderGeneralWorkout() throws IOException {
        JsonReader reader = new JsonReader("./data/testReaderGeneralWorkout.json");
        Workouts wo = reader.read();
        List<Exercise> exercises = wo.workoutHistory();
        assertEquals(2, wo.numExercises());
        checkExercise("07-19-2025", "Bench Press", 225, 5, exercises.get(0));
        checkExercise("07-20-2025", "Shoulder Press", 185, 4, exercises.get(1));
    }
}