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
        EventLog.getInstance().logEvent(new Event("Added player: " + player.getName()));
        players.add(player);
    }

    // MODIFIES: this
    // EFFECTS: removes the given player from the list of players
    public void removePlayer(Player player) {
        EventLog.getInstance().logEvent(new Event("Removed player: " + player.getName()));
        players.remove(player);
    }

    // REQUIRES: matches > 0; goals >= 0; assists >= 0; 0 <= rating <= 10
    // MODIFIES: player
    // EFFECTS: updates the given player's statistics by adding given matches, goals, assists,
    //          and setting the rating to the given rating
    public void updatePlayer(Player player, int matches, int goals, int assists, double rating) {
        EventLog.getInstance().logEvent(new Event("Updated player: " + player));
        player.addMatches(matches);
        player.addGoals(goals);
        player.addAssists(assists);
        player.updateRating(rating);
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
