package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PlayerTest {
    private Player testPlayer;
    
    @BeforeEach
    void runBefore() {
        testPlayer = new Player("Son", "FWD", 8, 6, 3, 8.2);
    }

    @Test
    void testConstructor() {
        assertEquals("Son", testPlayer.getName());
        assertEquals("FWD", testPlayer.getPosition());
        assertEquals(8, testPlayer.getMatches());
        assertEquals(6, testPlayer.getGoals());
        assertEquals(3, testPlayer.getAssists());
        assertEquals(8.2, testPlayer.getRating());
    }

    @Test
    void testAddMatches() {
        testPlayer.addMatches(1);
        assertEquals(9, testPlayer.getMatches());
        testPlayer.addMatches(5);
        assertEquals(14, testPlayer.getMatches());
    }

    @Test
    void testAddGoals() {
        testPlayer.addGoals(0);
        assertEquals(6, testPlayer.getGoals());
        testPlayer.addGoals(1);
        assertEquals(7, testPlayer.getGoals());
        testPlayer.addGoals(5);
        assertEquals(12, testPlayer.getGoals());
    }

    @Test
    void testAddAssists() {
        testPlayer.addAssists(0);
        assertEquals(3, testPlayer.getAssists());
        testPlayer.addAssists(1);
        assertEquals(4, testPlayer.getAssists());
        testPlayer.addAssists(5);
        assertEquals(9, testPlayer.getAssists());
    }

    @Test
    void testUpdateRating() {
        testPlayer.updateRating(0);
        assertEquals(0, testPlayer.getRating());
        testPlayer.updateRating(6.8);
        assertEquals(6.8, testPlayer.getRating());
        testPlayer.updateRating(10);
        assertEquals(10, testPlayer.getRating());
    }

    @Test
    void testGetGoalsPerMatch() {
        assertEquals(0.75, testPlayer.getGoalsPerMatch());
    }

    @Test
    void testGetAssistsPerMatch() {
        assertEquals(0.375, testPlayer.getAssistsPerMatch());
    }

    @Test
    void testToString() {
        assertTrue(testPlayer.toString().contains(
                        "[name: Son, position: FWD, matches: 8, goals: 6, assists: 3, rating: 8.2]"));
    }
}