package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;

// Represents a player tracker that keeps a list of players
public class PlayerTracker implements Writable {
    private String name;
    private List<Player> players;

    // EFFECTS: constructs playertracker with a name and empty list of players
    public PlayerTracker(String name) {
        this.name = name;
        players = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: adds the given player to the list of players
    public void addPlayer(Player player) {
        players.add(player);
    }

    // EFFECTS: returns the list of players
    public List<Player> getPlayers() {
        return players;
    }

    // EFFECTS: returns player with the given name
    public Player getPlayer(String name) {
        for (Player p : players) {
            if (p.getName().equals(name)) {
                return p;
            }
        }
        return null;
    }

    // Referenced from the JsonSerializationDemo
    // https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("players", playersToJson());
        return json;
    }

    // EFFECTS: returns players in this playertracker as a JSON array
    private JSONArray playersToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Player p : players) {
            jsonArray.put(p.toJson());
        }

        return jsonArray;
    }

    public String getName() {
        return name;
    }
}
