package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.JSONArray;
import org.json.JSONObject;

import model.Player;
import model.PlayerTracker;

// Referenced from the JsonSerializationDemo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

// Represents a reader that reads playertracker from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads playertracker from file and returns it;
    // throws IOException if an error occurs reading data from file
    public PlayerTracker read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parsePlayerTracker(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses playertracker from JSON object and returns it
    private PlayerTracker parsePlayerTracker(JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        PlayerTracker pt = new PlayerTracker(name);
        addPlayers(pt, jsonObject);
        return pt;
    }

    // MODIFIES: pt
    // EFFECTS: parses players from JSON object and adds them to playertracker
    private void addPlayers(PlayerTracker pt, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("players");
        for (Object json : jsonArray) {
            JSONObject nextPlayer = (JSONObject) json;
            addPlayer(pt, nextPlayer);
        }
    }

    // MODIFIES: pt
    // EFFECTS: parses player from JSON object and adds it to playertracker
    private void addPlayer(PlayerTracker pt, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        String position = jsonObject.getString("position");
        int matches = jsonObject.getInt("matches");
        int goals = jsonObject.getInt("goals");
        int assists = jsonObject.getInt("assists");
        double rating = jsonObject.getDouble("rating");
        Player player = new Player(name, position, matches, goals, assists, rating);
        pt.addPlayer(player);
    }
}
