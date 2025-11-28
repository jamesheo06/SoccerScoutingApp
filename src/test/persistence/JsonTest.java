package persistence;

import model.Player;

import static org.junit.jupiter.api.Assertions.assertEquals;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

// Referenced from the JsonSerializationDemo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationD

@ExcludeFromJacocoGeneratedReport
public class JsonTest {
    protected void checkPlayer(String name, String position, int matches, 
                            int goals, int assists, double rating, Player player) {
        assertEquals(name, player.getName());
        assertEquals(position, player.getPosition());
        assertEquals(matches, player.getMatches());
        assertEquals(goals, player.getGoals());
        assertEquals(assists, player.getAssists());
        assertEquals(rating, player.getRating());
        assertEquals("[name: " + name
                + ", position: " + position
                + ", matches: " + matches
                + ", goals: " + goals
                + ", assists: " + assists
                + ", rating: " + rating + "]", player.toString());
    }
}
