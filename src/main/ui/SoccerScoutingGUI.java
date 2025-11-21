package ui;

import java.awt.*;
import java.awt.event.*;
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

    private JList<Player> list;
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
 
        // Create the list and put it in a scroll pane.
        listModel = new DefaultListModel<>();
        list = new JList<>(listModel);
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.addListSelectionListener(this);
        list.setVisibleRowCount(5);
        JScrollPane listScrollPane = new JScrollPane(list);
        
        if (!listModel.isEmpty()) {
            list.setSelectedIndex(0);
        }
 
        // Add buttons
        JButton addButton = new JButton("Add Player");
        JButton editButton = new JButton("Update Player Stats");
        JButton viewButton = new JButton("View Player Stats");
        JButton saveButton = new JButton("Save");
        JButton loadButton = new JButton("Load");

        removeButton = new JButton("Remove Player");
        removeButton.setActionCommand("Remove Player");
        removeButton.addActionListener(new FireListener());

        addButton.addActionListener(e -> addPlayerAction());
        editButton.addActionListener(e -> editPlayerAction());
        viewButton.addActionListener(e -> viewPlayerAction());
        saveButton.addActionListener(e -> saveAction());
        loadButton.addActionListener(e -> loadAction());
 
        // Create a panel that uses BoxLayout
        JPanel buttonPane = new JPanel();
        buttonPane.setLayout(new BoxLayout(buttonPane, BoxLayout.LINE_AXIS));
        buttonPane.add(addButton);
        buttonPane.add(removeButton);
        buttonPane.add(Box.createHorizontalStrut(5));
        buttonPane.add(editButton);
        buttonPane.add(viewButton);
        buttonPane.add(Box.createHorizontalStrut(5));
        buttonPane.add(new JSeparator(SwingConstants.VERTICAL));
        buttonPane.add(saveButton);
        buttonPane.add(loadButton);
        buttonPane.setBorder(BorderFactory.createEmptyBorder(5,5,5,5));
 
        add(listScrollPane, BorderLayout.CENTER);
        add(buttonPane, BorderLayout.PAGE_END);
    }
 
    private void addPlayerAction() {

    }

    private void editPlayerAction() {
        
    }

    private void viewPlayerAction() {
        
    }
    
    private void saveAction() {
        
    }

    private void loadAction() {
        
    }

    class FireListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            //This method can be called only if
            //there's a valid selection
            //so go ahead and remove whatever's selected.
            int index = list.getSelectedIndex();
            listModel.remove(index);
 
            int size = listModel.getSize();
 
            if (size == 0) { //Nobody's left, disable firing.
                removeButton.setEnabled(false);
 
            } else { //Select an index.
                if (index == listModel.getSize()) {
                    //removed item in last position
                    index--;
                }
 
                list.setSelectedIndex(index);
                list.ensureIndexIsVisible(index);
            }
        }
    }
 
    //This listener is shared by the text field and the hire button.
    class HireListener implements ActionListener, DocumentListener {
        private boolean alreadyEnabled = false;
        private JButton button;
 
        public HireListener(JButton button) {
            this.button = button;
        }
 
        //Required by ActionListener.
        public void actionPerformed(ActionEvent e) {
 
            int index = list.getSelectedIndex(); //get selected index
            if (index == -1) { //no selection, so insert at beginning
                index = 0;
            } else {           //add after the selected item
                index++;
            }
 
            //Select the new item and make it visible.
            list.setSelectedIndex(index);
            list.ensureIndexIsVisible(index);
        }
 
        //This method tests for string equality. You could certainly
        //get more sophisticated about the algorithm.  For example,
        //you might want to ignore white space and capitalization.
        protected boolean alreadyInList(String name) {
            return listModel.contains(name);
        }
 
        //Required by DocumentListener.
        public void insertUpdate(DocumentEvent e) {
            enableButton();
        }
 
        //Required by DocumentListener.
        public void removeUpdate(DocumentEvent e) {
            handleEmptyTextField(e);
        }
 
        //Required by DocumentListener.
        public void changedUpdate(DocumentEvent e) {
            if (!handleEmptyTextField(e)) {
                enableButton();
            }
        }
 
        private void enableButton() {
            if (!alreadyEnabled) {
                button.setEnabled(true);
            }
        }
 
        private boolean handleEmptyTextField(DocumentEvent e) {
            if (e.getDocument().getLength() <= 0) {
                button.setEnabled(false);
                alreadyEnabled = false;
                return true;
            }
            return false;
        }
    }
 
    //This method is required by ListSelectionListener.
    public void valueChanged(ListSelectionEvent e) {
        if (e.getValueIsAdjusting() == false) {
 
            if (list.getSelectedIndex() == -1) {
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
        frame.setVisible(true);
    }
 
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                createAndShowGUI();
            }
        });
    }
}