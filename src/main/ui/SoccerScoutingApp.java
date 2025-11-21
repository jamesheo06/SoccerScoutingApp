package ui;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import model.Player;
import model.PlayerTracker;
import persistence.JsonReader;
import persistence.JsonWriter;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

// Soccer scouting application
@ExcludeFromJacocoGeneratedReport
public class SoccerScoutingApp {
    private static final String JSON_STORE = "./data/playertracker.json";
    private PlayerTracker tracker;
    private Scanner input;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;


    // EFFECTS: constructs playertracker and runs the soccer scouting application
    public SoccerScoutingApp() throws FileNotFoundException {
        tracker = new PlayerTracker("Player tracker");
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        runApp();
    }

    // MODIFIES: this
    // EFFECTS: processes user input
    private void runApp() {
        boolean keepGoing = true;
        String command = null;
        input = new Scanner(System.in);
        input.useDelimiter("\r?\n|\r");

        System.out.println("Welcome to Soccer Scouting System!");

        while (keepGoing) {
            displayMenu();
            command = input.next();
            command = command.toLowerCase();
            input.nextLine();

            if (command.equals("7")) {
                keepGoing = false;
            } else {
                processCommand(command);
            }
        }

        System.out.println("\nBYEEE!");
    }

    // EFFECTS: displays menu of options to user
    private void displayMenu() {
        System.out.println("\nSelect an option:");
        System.out.println("\t1 -> Add player");
        System.out.println("\t2 -> View all players");
        System.out.println("\t3 -> View player stats");
        System.out.println("\t4 -> Update player stats");
        System.out.println("\t5 -> Save player tracker to file");
        System.out.println("\t6 -> Load player tracker from file");
        System.out.println("\t7 -> Quit");
    }

    // MODIFIES: this
    // EFFECTS: processes user command
    private void processCommand(String command) {
        if (command.equals("1")) {
            doAddPlayer();
        } else if (command.equals("2")) {
            doViewPlayers();
        } else if (command.equals("3")) {
            doViewPlayerStats();
        } else if (command.equals("4")) {
            doUpdatePlayerStats();
        } else if (command.equals("5")) {
            savePlayerTracker();
        } else if (command.equals("6")) {
            loadPlayerTracker();
        } else {
            System.out.println("Invalid input.");
        }
    }

    // MODIFIES: this
    // EFFECTS: adds a player to tracker
    private void doAddPlayer() {
        System.out.print("\nEnter player name: ");
        String name = input.nextLine();
        System.out.print("Enter position: ");
        String position = input.nextLine();
        System.out.print("Enter matches: ");
        int matches = input.nextInt();
        System.out.print("Enter goals: ");
        int goals = input.nextInt();
        System.out.print("Enter assists: ");
        int assists = input.nextInt();
        System.out.print("Enter rating: ");
        double rating = input.nextDouble();

        Player player = new Player(name, position, matches, goals, assists, rating);
        tracker.addPlayer(player);
        System.out.println("Player added successfully!");
    }

    // EFFECTS: displays all players in the tracker
    private void doViewPlayers() {
        if (tracker.getPlayers().isEmpty()) {
            System.out.println("\nNo players in the system.");
        } else {
            System.out.println("\nPlayers in the system: ");
            for (Player p : tracker.getPlayers()) {
                System.out.println("- " + p.getName());
            }
        }
    }

    // EFFECTS: displays stats of the given player
    private void doViewPlayerStats() {
        if (tracker.getPlayers().isEmpty()) {
            System.out.println("\nNo players to view stats.");
        } else {
            System.out.print("\nEnter player name: ");
            String name = input.nextLine();

            if (null == tracker.getPlayer(name)) {
                System.out.println("No player with given name.");
            } else {
                System.out.println("Stats: " + tracker.getPlayer(name));
            }
        }
    }

    @SuppressWarnings("methodlength")
    // MODIFIES: this
    // EFFECTS: updates stats of the given player
    private void doUpdatePlayerStats() {
        if (tracker.getPlayers().isEmpty()) {
            System.out.println("\nNo players to update stats.");
        } else {
            System.out.print("\nEnter player name: ");
            String name = input.nextLine();

            if (null == tracker.getPlayer(name)) {
                System.out.println("No player with given name.");
            } else {
                Player updatedPlayer = tracker.getPlayer(name);
                System.out.print("Add matches: ");
                int matches = input.nextInt();
                System.out.print("Add goals: ");
                int goals = input.nextInt();
                System.out.print("Add assists: ");
                int assists = input.nextInt();
                System.out.print("Update rating: ");
                double rating = input.nextDouble();

                updatedPlayer.addMatches(matches);
                updatedPlayer.addGoals(goals);
                updatedPlayer.addAssists(assists);
                updatedPlayer.updateRating(rating);
                System.out.println(updatedPlayer.getName() + " successfully updated!");
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: saves the playertracker to file
    private void savePlayerTracker() {
        try {
            jsonWriter.open();
            jsonWriter.write(tracker);
            jsonWriter.close();
            System.out.println("Saved " + tracker.getName() + " to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads playertracker from file
    private void loadPlayerTracker() {
        try {
            tracker = jsonReader.read();
            System.out.println("Loaded " + tracker.getName() + " from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }
}