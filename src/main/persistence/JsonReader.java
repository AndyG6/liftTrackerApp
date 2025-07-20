package persistence;

import model.Workouts;
import model.Exercise;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

// Represents a reader that reads workroom from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads workroom from file and returns it;
    // throws IOException if an error occurs reading data from file
    public Workouts read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseWorkouts(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses workout from JSON object and returns it
    private Workouts parseWorkouts(JSONObject jsonObject) {
        Workouts wo = new Workouts();
        addExercises(wo, jsonObject);
        return wo;
    }

    // MODIFIES: wo
    // EFFECTS: parses exercises from JSON object and adds them to workouts
    private void addExercises(Workouts wo, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("workouts");
        for (Object json : jsonArray) {
            JSONObject nextExercise = (JSONObject) json;
            addExercise(wo, nextExercise);
        }
    }

    // MODIFIES: wr
    // EFFECTS: parses exercise from JSON object and adds it to workroom
    private void addExercise(Workouts wo, JSONObject jsonObject) {
        String date = jsonObject.getString("date");
        String exercise = jsonObject.getString("exercise");
        Integer weight = jsonObject.getInt("weight");
        Integer reps = jsonObject.getInt("reps");
        Exercise e = new Exercise(date);
        e.addExercise(exercise);
        e.addWeight(weight);
        e.addReps(reps);
        wo.add(e);
    }
}
