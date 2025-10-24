package ui;

import java.util.Scanner;

import model.Player;
import model.PlayerTracker;

// Soccer scouting application
public class SoccerScoutingApp {
    private PlayerTracker tracker;
    private Scanner input;

    // EFFECTS: runs the soccer scouting application
    public SoccerScoutingApp() {
        runApp();
    }

    // MODIFIES: this
    // EFFECTS: processes user input
    private void runApp() {
        boolean keepGoing = true;
        String command = null;

        tracker = new PlayerTracker("James");
        input = new Scanner(System.in);
        input.useDelimiter("\r?\n|\r");

        System.out.println("Welcome to Soccer Scouting System!");

        while (keepGoing) {
            displayMenu();
            command = input.next();
            command = command.toLowerCase();
            input.nextLine();

            if (command.equals("5")) {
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
        System.out.println("\t5 -> Quit");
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
}