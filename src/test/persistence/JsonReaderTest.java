package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;
import model.Player;
import model.PlayerTracker;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

// Referenced from the JsonSerializationDemo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationD

@ExcludeFromJacocoGeneratedReport
public class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            PlayerTracker pt = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyPlayerTracker() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyPlayerTracker.json");
        try {
            PlayerTracker pt = reader.read();
            assertEquals("My player tracker", pt.getName());
            List<Player> players = pt.getPlayers();
            assertEquals(0, players.size());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralPlayerTracker() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralPlayerTracker.json");
        try {
            PlayerTracker pt = reader.read();
            assertEquals("My player tracker", pt.getName());
            List<Player> players = pt.getPlayers();
            assertEquals(2, players.size());
            checkPlayer("Son", "FWD", 10, 8, 7, 8.5, players.get(0));
            checkPlayer("Messi", "FWD", 30, 28, 16, 9.2, players.get(1));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}
