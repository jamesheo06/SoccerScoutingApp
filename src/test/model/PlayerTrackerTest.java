package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PlayerTrackerTest {
    private PlayerTracker testPlayerTracker;
    private Player testPlayer1;
    private Player testPlayer2;
    
    @BeforeEach
    void runBefore() {
        testPlayerTracker = new PlayerTracker("James");
        testPlayer1 = new Player("Son", "FWD", 8, 6, 3, 8.2);
        testPlayer2 = new Player("Messi", "FWD", 20, 20, 18, 8.7);
    }

    @Test
    void testConstructor() {
        assertEquals(0, testPlayerTracker.getPlayers().size());
    }

    @Test
    void testAddPlayer() {
        testPlayerTracker.addPlayer(testPlayer1);
        assertEquals(1, testPlayerTracker.getPlayers().size());
        assertEquals(testPlayer1, testPlayerTracker.getPlayers().get(0));
        testPlayerTracker.addPlayer(testPlayer2);
        assertEquals(2, testPlayerTracker.getPlayers().size());
        assertEquals(testPlayer1, testPlayerTracker.getPlayers().get(0));
        assertEquals(testPlayer2, testPlayerTracker.getPlayers().get(1));
    }

    @Test
    void testGetPlayer() {
        testPlayerTracker.addPlayer(testPlayer1);
        testPlayerTracker.addPlayer(testPlayer2);
        assertEquals(testPlayer1, testPlayerTracker.getPlayer("Son"));
        assertEquals(testPlayer2, testPlayerTracker.getPlayer("Messi"));
        assertEquals(null, testPlayerTracker.getPlayer("Mess"));
        assertEquals(null, testPlayerTracker.getPlayer("messi"));
        assertEquals(null, testPlayerTracker.getPlayer("Messii"));
        assertEquals(null, testPlayerTracker.getPlayer("Ohtani"));
    }
}
