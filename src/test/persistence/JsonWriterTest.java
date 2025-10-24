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
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

@ExcludeFromJacocoGeneratedReport
public class JsonWriterTest extends JsonTest {

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyPlayerTracker() {
        try {
            PlayerTracker pt = new PlayerTracker("My player tracker");
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyPlayerTracker.json");
            writer.open();
            writer.write(pt);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyPlayerTracker.json");
            pt = reader.read();
            assertEquals("My player tracker", pt.getName());
            List<Player> players = pt.getPlayers();
            assertEquals(0, players.size());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralPlayerTracker() {
        try {
            PlayerTracker pt = new PlayerTracker("My player tracker");
            pt.addPlayer(new Player("Ronaldo", "FWD", 10, 8, 7, 8.5));
            pt.addPlayer(new Player("Messi", "FWD", 30, 28, 16, 9.2));
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralPlayerTracker.json");
            writer.open();
            writer.write(pt);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralPlayerTracker.json");
            pt = reader.read();
            assertEquals("My player tracker", pt.getName());
            List<Player> players = pt.getPlayers();
            assertEquals(2, players.size());
            checkPlayer("Ronaldo", "FWD", 10, 8, 7, 8.5, players.get(0));
            checkPlayer("Messi", "FWD", 30, 28, 16, 9.2, players.get(1));
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}
