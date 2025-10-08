package model;

public class Player {

    // REQUIRES: matches > 0, goals >= 0, assists >= 0, 0 <= rating <= 10
    // EFFECTS: constructs a player with given name, posiiton, matches, goals, assists, and rating
    public Player(String name, String position, int matches, int goals, int assists, double rating) {
        // stub
    }

    // REQUIRES: matches > 0
    // MODIFIES: this
    // EFFECTS: increases matches by given matches
    public void addMatches(int matches) {

    }

    // REQUIRES: goals > 0
    // MODIFIES: this
    // EFFECTS: increases goals by given goals
    public void addGoals(int goals) {

    }

    // REQUIRES: assists > 0
    // MODIFIES: this
    // EFFECTS: increases assists by given assists
    public void addAssists(int assists) {

    }

    // REQUIRES: 0 <= rating <= 10
    // MODIFIES: this
    // EFFECTS: updates rating by the given rating
    public void updateRating(double rating) {

    }

    // EFFECTS: returns average number of goals per match played
    public int getGoalsPerMatch() {
        return 0; // stub
    }

    // EFFECTS: returns average number of assists per match played
    public int getAssistsPerMatch() {
        return 0; // stub
    }

    // EFFECTS: returns a string representation of player
    @Override
    public String toString() {
        return ""; // stub
    }

    public String getName() {
        return ""; // stub
    }

    public String getPosition() {
        return ""; // stub
    }

    public int getMatches() {
        return 0; // stub
    }

    public int getGoals() {
        return 0; // stub
    }

    public int getAssists() {
        return 0; // stub
    }

    public double getRating() {
        return 0; // stub
    }
}
