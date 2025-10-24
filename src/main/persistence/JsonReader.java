package persistence;

import java.io.IOException;

import org.json.JSONObject;

import model.Player;
import model.PlayerTracker;

// Referenced from the JsonSerializationDemo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

// Represents a reader that reads playertracker from JSON data stored in file
public class JsonReader {

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {

    }

    // EFFECTS: reads playertracker from file and returns it;
    // throws IOException if an error occurs reading data from file
    public PlayerTracker read() throws IOException {
        return null;
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        return source;
    }

    // EFFECTS: parses playertracker from JSON object and returns it
    private PlayerTracker parsePlayerTracker(JSONObject jsonObject) {
        return null;
    }

    // MODIFIES: pt
    // EFFECTS: parses players from JSON object and adds them to playertracker
    private void addPlayers(PlayerTracker pt, JSONObject jsonObject) {

    }

    // MODIFIES: pt
    // EFFECTS: parses player from JSON object and adds it to playertracker
    private void addPlayer(PlayerTracker pt, JSONObject jsonObject) {

    }
}
