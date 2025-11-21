package ui;

import java.awt.*;
import java.awt.event.*;
import java.io.FileNotFoundException;
import java.io.IOException;

import javax.swing.*;
import javax.swing.event.*;

import model.Player;
import model.PlayerTracker;
import persistence.JsonReader;
import persistence.JsonWriter;

// Referenced from ListDemo.java from Oracle Java Tutorials
// https://docs.oracle.com/javase/tutorial/displayCode.html?code=https://docs.oracle.com/javase/tutorial/uiswing/examples/components/ListDemoProject/src/components/ListDemo.java

// Soccer Scouting GUI
public class SoccerScoutingGUI extends JPanel implements ListSelectionListener {
    private static final String JSON_STORE = "./data/playertracker.json";

    private JList<Player> playerList;
    private DefaultListModel<Player> listModel;
    private JButton removeButton;
    
    private PlayerTracker tracker;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // EFFECTS: consturcts the GUI panel and initializes an empty PlayerTracker
    public SoccerScoutingGUI() {
        super(new BorderLayout());
        setPreferredSize(new Dimension(800, 500));

        tracker = new PlayerTracker("Player Tracker");
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
 
        // Create the list and put it in a scroll pane.
        listModel = new DefaultListModel<>();
        playerList = new JList<>(listModel);
        playerList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        playerList.addListSelectionListener(this);
        playerList.setVisibleRowCount(5);
        JScrollPane listScrollPane = new JScrollPane(playerList);
        
        if (!listModel.isEmpty()) {
            playerList.setSelectedIndex(0);
        }
 
        // Add buttons
        JButton addButton = new JButton("Add Player");
        JButton updateButton = new JButton("Update Player Stats");
        JButton viewButton = new JButton("View Player Stats");
        JButton saveButton = new JButton("Save");
        JButton loadButton = new JButton("Load");

        removeButton = new JButton("Remove Player");
        removeButton.setEnabled(false);

        addButton.addActionListener(e -> addPlayerAction());
        removeButton.addActionListener(e -> removePlayerAction());
        updateButton.addActionListener(e -> updatePlayerAction());
        viewButton.addActionListener(e -> viewPlayerAction());
        saveButton.addActionListener(e -> saveAction());
        loadButton.addActionListener(e -> loadAction());
 
        // Create a panel that uses BoxLayout
        JPanel buttonPane = new JPanel();
        buttonPane.setLayout(new BoxLayout(buttonPane, BoxLayout.LINE_AXIS));
        buttonPane.add(addButton);
        buttonPane.add(removeButton);
        buttonPane.add(Box.createHorizontalStrut(5));
        buttonPane.add(updateButton);
        buttonPane.add(viewButton);
        buttonPane.add(Box.createHorizontalStrut(5));
        buttonPane.add(new JSeparator(SwingConstants.VERTICAL));
        buttonPane.add(saveButton);
        buttonPane.add(loadButton);
        buttonPane.setBorder(BorderFactory.createEmptyBorder(5,5,5,5));
 
        add(listScrollPane, BorderLayout.CENTER);
        add(buttonPane, BorderLayout.PAGE_END);
    }

    @SuppressWarnings("methodlength")
    // MODIFIES: this
    // EFFECTS: opens dialog to add a player to tracker and list
    private void addPlayerAction() {
        JTextField name = new JTextField();
        JTextField position = new JTextField();
        JSpinner matches = new JSpinner(new SpinnerNumberModel(1, 1, 100000, 1));
        JSpinner goals = new JSpinner(new SpinnerNumberModel(0, 0, 100000, 1));
        JSpinner assists = new JSpinner(new SpinnerNumberModel(0, 0, 100000, 1));
        JSpinner rating = new JSpinner(new SpinnerNumberModel(5.0, 0.0, 10.0, 1.0));

        Object[] inputs = {
            "Name:", name,
            "Position:", position,
            "Matches:", matches,
            "Goals:", goals,
            "Assists:", assists,
            "Rating (0-10):", rating
        };

        // Popup
        int res = JOptionPane.showConfirmDialog(this, inputs, "Add Player", JOptionPane.OK_CANCEL_OPTION);
        if (res != JOptionPane.OK_OPTION) {
            return;
        }

        if (name.getText().isEmpty() || position.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name and Position required.",
                    "Input error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Player player = new Player(name.getText(), position.getText(),
                            (Integer) matches.getValue(), (Integer) goals.getValue(),
                            (Integer) assists.getValue(), (Double) rating.getValue());
        tracker.addPlayer(player);
        listModel.addElement(player);
        playerList.setSelectedValue(player, true);
    }

    // MODIFIES: this
    // EFFECTS: removes selected player from tracker and list
    private void removePlayerAction() {
        int index = playerList.getSelectedIndex();
        if (index == -1) {
            return;
        }

        Player player = listModel.get(index);
        tracker.getPlayers().remove(player);
        listModel.remove(index);

        playerList.clearSelection();
        removeButton.setEnabled(false);
    }

    @SuppressWarnings("methodlength")
    // MODIFIES: this
    // EFFECTS: opens dialog to update stats of the selected player
    private void updatePlayerAction() {
        Player player = playerList.getSelectedValue();
        if (player == null) {
            JOptionPane.showMessageDialog(this, "Select a player to edit!",
                    "No selection", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        JSpinner matches = new JSpinner(new SpinnerNumberModel(1, 1, 100000, 1));
        JSpinner goals = new JSpinner(new SpinnerNumberModel(0, 0, 100000, 1));
        JSpinner assists = new JSpinner(new SpinnerNumberModel(0, 0, 100000, 1));
        JSpinner rating = new JSpinner(new SpinnerNumberModel(5.0, 0.0, 10.0, 1.0));

        Object[] inputs = {
            "Matches:", matches,
            "Goals:", goals,
            "Assists:", assists,
            "Rating (0-10):", rating
        };

        // Popup
        int res = JOptionPane.showConfirmDialog(this, inputs, 
                        "Edit Player - " + player.getName(), JOptionPane.OK_CANCEL_OPTION);
        if (res != JOptionPane.OK_OPTION) {
            return;
        }

        player.addMatches((Integer) matches.getValue());
        player.addGoals((Integer) goals.getValue());
        player.addAssists((Integer) assists.getValue());
        player.updateRating((Double) rating.getValue());
        
        playerList.repaint();
    }

    // EFFECTS: opens dialog to view stats of the selected player
    private void viewPlayerAction() {
        Player player = playerList.getSelectedValue();
        if (player == null) {
            JOptionPane.showMessageDialog(this, "Select a player to view!",
                    "No selection", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Name: ").append(player.getName()).append("\n");
        sb.append("Position: ").append(player.getPosition()).append("\n");
        sb.append("Matches: ").append(player.getMatches()).append("\n");
        sb.append("Goals: ").append(player.getGoals()).append("\n");
        sb.append("Assists: ").append(player.getAssists()).append("\n");
        sb.append("Rating: ").append(player.getRating()).append("\n");
        JOptionPane.showMessageDialog(this, sb.toString(),
                        "Player Stats - " + player.getName(), JOptionPane.INFORMATION_MESSAGE);
    }
    
    // MODIFIES: this
    // EFFECTS: saves the playertracker to file
    private void saveAction() {
        try {
            jsonWriter.open();
            jsonWriter.write(tracker);
            jsonWriter.close();
            JOptionPane.showMessageDialog(this, "Saved " + tracker.getName() + " to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Unable to write to file: " + JSON_STORE, 
                    "Save error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads playertracker from file
    private void loadAction() {
        try {
            tracker = jsonReader.read();
            listModel.clear();
            for (Player p : tracker.getPlayers()) {
                listModel.addElement(p);
            }
            JOptionPane.showMessageDialog(this, "Loaded " + tracker.getName() + " from " + JSON_STORE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Unable to read from file: " + JSON_STORE,
                    "Load error", JOptionPane.ERROR_MESSAGE);
        }
    }

    class FireListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            //This method can be called only if
            //there's a valid selection
            //so go ahead and remove whatever's selected.
            int index = playerList.getSelectedIndex();
            listModel.remove(index);
 
            int size = listModel.getSize();
 
            if (size == 0) { //Nobody's left, disable firing.
                removeButton.setEnabled(false);
 
            } else { //Select an index.
                if (index == listModel.getSize()) {
                    //removed item in last position
                    index--;
                }
 
                playerList.setSelectedIndex(index);
                playerList.ensureIndexIsVisible(index);
            }
        }
    }
 
    //This method is required by ListSelectionListener.
    public void valueChanged(ListSelectionEvent e) {
        if (e.getValueIsAdjusting() == false) {
 
            if (playerList.getSelectedIndex() == -1) {
            //No selection, disable fire button.
                removeButton.setEnabled(false);
 
            } else {
            //Selection, enable the fire button.
                removeButton.setEnabled(true);
            }
        }
    }
 
    // EFFECTS: creates the GUI and shows it
    private static void createAndShowGUI() {
        //Create and set up the window.
        JFrame frame = new JFrame("Soccer Scouting Application");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 
        //Create and set up the content pane.
        JComponent newContentPane = new SoccerScoutingGUI();
        newContentPane.setOpaque(true); //content panes must be opaque
        frame.setContentPane(newContentPane);
 
        //Display the window.
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
 
    // EFFECTS: launches the GUI
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                createAndShowGUI();
            }
        });
    }
}