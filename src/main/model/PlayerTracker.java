package model;

import java.util.ArrayList;
import java.util.List;

// Represents a player tracker that keeps a list of players
public class PlayerTracker {
    private List<Player> players;

    // EFFECTS: constructs a new empty list of players
    public PlayerTracker() {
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
}
