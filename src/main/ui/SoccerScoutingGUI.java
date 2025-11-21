package ui;

import java.awt.*;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Map;

import javax.swing.*;
import javax.swing.event.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Player;
import model.PlayerTracker;
import persistence.JsonReader;
import persistence.JsonWriter;

// Referenced from ListDemo.java from Oracle Java Tutorials
// https://docs.oracle.com/javase/tutorial/displayCode.html?code=https://docs.oracle.com/javase/tutorial/uiswing/examples/components/ListDemoProject/src/components/ListDemo.java

@ExcludeFromJacocoGeneratedReport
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

        initList();
        initButtonsAndButtonPanel();
    }

    // EFFECTS: initializes list
    private void initList() {
        listModel = new DefaultListModel<>();
        playerList = new JList<>(listModel);
        playerList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        playerList.addListSelectionListener(this);
        playerList.setVisibleRowCount(8);
        playerList.setCellRenderer(new PlayerRenderer());
        JScrollPane listScrollPanel = new JScrollPane(playerList);

        add(listScrollPanel, BorderLayout.CENTER);
    }

    @SuppressWarnings("methodlength")
    // EFFECTS: initializes buttons and button panel
    private void initButtonsAndButtonPanel() {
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
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.LINE_AXIS));
        buttonPanel.add(addButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(Box.createHorizontalStrut(5));
        buttonPanel.add(updateButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(Box.createHorizontalStrut(5));
        buttonPanel.add(new JSeparator(SwingConstants.VERTICAL));
        buttonPanel.add(saveButton);
        buttonPanel.add(loadButton);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(5,5,5,5));
        addTopLeftImage();

        add(buttonPanel, BorderLayout.PAGE_END);
    }

    // EFFECTS: adds soccerball.jpg to top left corner
    private void addTopLeftImage() {
        ImageIcon icon = new ImageIcon("./data/soccerball.jpg");
        // Image scaled = icon.getImage().getScaledInstance(140, 90, Image.SCALE_SMOOTH);
        Image scaled = icon.getImage().getScaledInstance(100, 70, Image.SCALE_SMOOTH);
        icon = new ImageIcon(scaled);

        JLabel imgLabel = new JLabel(icon);
        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.add(imgLabel, BorderLayout.WEST);
        topPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        add(topPanel, BorderLayout.NORTH);
    }

    @ExcludeFromJacocoGeneratedReport
    // Renders player as "Name (position)"
    private static class PlayerRenderer extends DefaultListCellRenderer {
        @Override
        //EFFECTS: returns a Component that displays the given list item
        public Component getListCellRendererComponent(JList<?> list, Object value,
                                        int index, boolean isSelected, boolean cellHasFocus) {
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            if (value instanceof Player) {
                Player player = (Player) value;
                setText(player.getName() + " (" + player.getPosition() + ")");
            }
            return this;
        }
    }

    @SuppressWarnings("methodlength")
    // MODIFIES: this
    // EFFECTS: opens dialog to add a player to tracker and list
    private void addPlayerAction() {
        JTextField name = new JTextField();
        String[] positions = {"Forward", "Midfielder", "Defender", "Goalkeeper"};
        JComboBox<String> position = new JComboBox<>(positions);
        // JTextField position = new JTextField();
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

        if (name.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name and Position required.",
                    "Input error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Player player = new Player(name.getText(), (String) position.getSelectedItem(),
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

        ImageIcon icon = getPositionImage(player.getPosition());
        if (icon != null) {
            Image scaled = icon.getImage().getScaledInstance(160, 240, Image.SCALE_SMOOTH);
            icon = new ImageIcon(scaled);
        }
        JLabel imageLabel = new JLabel(icon);
        
        JOptionPane.showMessageDialog(this,
                new Object[]{imageLabel, sb.toString()},
                "Player Stats - " + player.getName(),
                JOptionPane.INFORMATION_MESSAGE);
    }

    // EFFECTS: returns image based on the position
    private ImageIcon getPositionImage(String position) {
        Map<String, String> positionImages = Map.of(
                "forward", "./data/forward.jpg",
                "midfielder", "./data/midfielder.jpg",
                "defender", "./data/defender.jpg",
                "goalkeeper", "./data/goalkeeper.jpg"
        );
        String path = positionImages.getOrDefault(position.toLowerCase(), "./data/default.jpg");

        java.io.File file = new java.io.File(path);
        if (file.exists()) {
            return new ImageIcon(path);
        } else {
            return null;
        }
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
 
    // EFFECTS: enables/disables remove button based on if player is selected
    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (!e.getValueIsAdjusting()) {
            removeButton.setEnabled(playerList.getSelectedIndex() != -1);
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