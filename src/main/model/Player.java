package model;

import org.json.JSONObject;
import persistence.Writable;

// Represents a player with name, position, matches, goals, assists, and rating
public class Player implements Writable {
    private String name;
    private String position;
    private int matches;
    private int goals;
    private int assists;
    private double rating;

    // REQUIRES: matches > 0, goals >= 0, assists >= 0, 0 <= rating <= 10
    // EFFECTS: constructs a player with given name, posiiton, matches, goals, assists, and rating
    public Player(String name, String position, int matches, int goals, int assists, double rating) {
        this.name = name;
        this.position = position;
        this.matches = matches;
        this.goals = goals;
        this.assists = assists;
        this.rating = rating;
    }

    // REQUIRES: matches > 0
    // MODIFIES: this
    // EFFECTS: increases matches by given matches
    public void addMatches(int matches) {
        this.matches += matches;
    }

    // REQUIRES: goals >= 0
    // MODIFIES: this
    // EFFECTS: increases goals by given goals
    public void addGoals(int goals) {
        this.goals += goals;
    }

    // REQUIRES: assists >= 0
    // MODIFIES: this
    // EFFECTS: increases assists by given assists
    public void addAssists(int assists) {
        this.assists += assists;
    }

    // REQUIRES: 0 <= rating <= 10
    // MODIFIES: this
    // EFFECTS: updates rating by the given rating
    public void updateRating(double rating) {
        this.rating = rating;
    }

    // EFFECTS: returns average number of goals per match played
    public double getGoalsPerMatch() {
        return (double) goals / matches;
    }

    // EFFECTS: returns average number of assists per match played
    public double getAssistsPerMatch() {
        return (double) assists / matches;
    }

    // EFFECTS: returns a string representation of player
    @Override
    public String toString() {
        return "[name: " + name
               + ", position: " + position
               + ", matches: " + matches
               + ", goals: " + goals
               + ", assists: " + assists
               + ", rating: " + rating + "]"; 
    }

    // Referenced from the JsonSerializationDemo
    // https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("position", position);
        json.put("matches", matches);
        json.put("goals", goals);
        json.put("assists", assists);
        json.put("rating", rating);
        return json;
    }

    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public int getMatches() {
        return matches;
    }

    public int getGoals() {
        return goals;
    }

    public int getAssists() {
        return assists;
    }

    public double getRating() {
        return rating;
    }
}
