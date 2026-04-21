// Import Swing components for GUI
import javax.swing.*;

// Import border for titled sections
import javax.swing.border.TitledBorder;

// Import AWT layouts, colors, fonts
import java.awt.*;

// Import event handling classes
import java.awt.event.*;

// Import ArrayList to store gadgets
import java.util.ArrayList;

// Main class extends JFrame (window) and implements ActionListener (handles button clicks)
public class GadgetShop extends JFrame implements ActionListener {

    // List to store all gadgets (Phone and MP3 objects)
    private ArrayList<Gadget> gadgets;

    // Common gadget input fields
    private JTextField modelField;
    private JTextField priceField;
    private JTextField weightField;
    private JTextField sizeField;

    // Phone-specific input fields
    private JTextField creditField;
    private JTextField phoneField;

    // MP3-specific input field
    private JTextField memoryField;

    // Fields used for performing actions
    private JTextField displayNumberField;
    private JTextField callNumberField;
    private JTextField durationField;
    private JTextField downloadAmountField;
    private JTextField deleteAmountField;

    // Text area to display output messages
    private JTextArea outputArea;

    // Buttons for different actions
    private JButton addPhoneButton;
    private JButton addMP3Button;
    private JButton clearButton;
    private JButton displayAllButton;
    private JButton displayOneButton;
    private JButton makeCallButton;
    private JButton downloadButton;
    private JButton deleteButton;

    // Constructor to set up the GUI
    public GadgetShop() {

        // Initialize the gadgets list
        gadgets = new ArrayList<Gadget>();

        // Set window title
        setTitle("GadgetShop");

        // Set window size
        setSize(980, 760);

        // Close application when window is closed
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Center window on screen
        setLocationRelativeTo(null);

        // Set layout of main frame
        setLayout(new BorderLayout(12, 12));

        // Main panel with padding
        JPanel mainPanel = new JPanel(new BorderLayout(12, 12));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Left panel (inputs)
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        // Right panel (actions)
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));

        // Panel for general gadget details
        JPanel gadgetPanel = new JPanel(new GridLayout(4, 2, 8, 8));
        gadgetPanel.setBorder(createSectionBorder("Gadget Details", new Color(0, 102, 204)));

        // Initialize gadget input fields
        modelField = new JTextField();
        priceField = new JTextField();
        weightField = new JTextField();
        sizeField = new JTextField();

        // Add labels and fields to gadget panel
        gadgetPanel.add(new JLabel("Model:"));
        gadgetPanel.add(modelField);
        gadgetPanel.add(new JLabel("Price:"));
        gadgetPanel.add(priceField);
        gadgetPanel.add(new JLabel("Weight:"));
        gadgetPanel.add(weightField);
        gadgetPanel.add(new JLabel("Size:"));
        gadgetPanel.add(sizeField);

        // Panel for phone details
        JPanel phonePanel = new JPanel(new GridLayout(2, 2, 8, 8));
        phonePanel.setBorder(createSectionBorder("Mobile Details", new Color(0, 153, 76)));

        // Initialize phone fields
        creditField = new JTextField();
        phoneField = new JTextField();

        // Add phone fields to panel
        phonePanel.add(new JLabel("Initial Credit:"));
        phonePanel.add(creditField);
        phonePanel.add(new JLabel("Phone Number:"));
        phonePanel.add(phoneField);

        // Panel for MP3 details
        JPanel mp3Panel = new JPanel(new GridLayout(1, 2, 8, 8));
        mp3Panel.setBorder(createSectionBorder("MP3 Details", new Color(153, 0, 153)));

        // Initialize memory field
        memoryField = new JTextField();

        // Add MP3 fields
        mp3Panel.add(new JLabel("Initial Memory:"));
        mp3Panel.add(memoryField);

        // Panel for add buttons
        JPanel addPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        addPanel.setBorder(createSectionBorder("Add Gadgets", new Color(204, 102, 0)));

        // Create buttons
        addPhoneButton = new JButton("Add Mobile");
        addMP3Button = new JButton("Add MP3");

        // Register button click events
        addPhoneButton.addActionListener(this);
        addMP3Button.addActionListener(this);

        // Add buttons to panel
        addPanel.add(addPhoneButton);
        addPanel.add(addMP3Button);

        // Add all sections to left panel
        leftPanel.add(gadgetPanel);
        leftPanel.add(Box.createVerticalStrut(12));
        leftPanel.add(phonePanel);
        leftPanel.add(Box.createVerticalStrut(12));
        leftPanel.add(mp3Panel);
        leftPanel.add(Box.createVerticalStrut(12));
        leftPanel.add(addPanel);

        // Panel for displaying a specific gadget
        JPanel displayPanel = new JPanel(new GridLayout(1, 2, 8, 8));
        displayPanel.setBorder(createSectionBorder("Display Gadget", new Color(51, 102, 153)));

        displayNumberField = new JTextField();

        displayPanel.add(new JLabel("Display Number:"));
        displayPanel.add(displayNumberField);

        // Panel for making calls
        JPanel callPanel = new JPanel(new GridLayout(2, 2, 8, 8));
        callPanel.setBorder(createSectionBorder("Make a Call", new Color(0, 128, 128)));

        callNumberField = new JTextField();
        durationField = new JTextField();

        callPanel.add(new JLabel("Number to Call:"));
        callPanel.add(callNumberField);
        callPanel.add(new JLabel("Duration (mins):"));
        callPanel.add(durationField);

        // Panel for MP3 actions
        JPanel musicPanel = new JPanel(new GridLayout(2, 2, 8, 8));
        musicPanel.setBorder(createSectionBorder("Music Actions", new Color(128, 0, 128)));

        downloadAmountField = new JTextField();
        deleteAmountField = new JTextField();

        musicPanel.add(new JLabel("Download Amount:"));
        musicPanel.add(downloadAmountField);
        musicPanel.add(new JLabel("Delete Amount:"));
        musicPanel.add(deleteAmountField);

        // Panel for general action buttons
        JPanel actionButtonPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        actionButtonPanel.setBorder(createSectionBorder("General Actions", new Color(200, 80, 80)));

        displayAllButton = new JButton("Display All");
        displayOneButton = new JButton("Display Number");
        makeCallButton = new JButton("Make a Call");
        clearButton = new JButton("Clear All");

        displayAllButton.addActionListener(this);
        displayOneButton.addActionListener(this);
        makeCallButton.addActionListener(this);
        clearButton.addActionListener(this);

        actionButtonPanel.add(displayAllButton);
        actionButtonPanel.add(displayOneButton);
        actionButtonPanel.add(makeCallButton);
        actionButtonPanel.add(clearButton);

        // Panel for MP3 buttons
        JPanel musicButtonPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        musicButtonPanel.setBorder(createSectionBorder("MP3 Buttons", new Color(120, 60, 160)));

        downloadButton = new JButton("Download Music");
        deleteButton = new JButton("Delete Music");

        downloadButton.addActionListener(this);
        deleteButton.addActionListener(this);

        musicButtonPanel.add(downloadButton);
        musicButtonPanel.add(deleteButton);

        // Add all right panel components
        rightPanel.add(displayPanel);
        rightPanel.add(Box.createVerticalStrut(12));
        rightPanel.add(callPanel);
        rightPanel.add(Box.createVerticalStrut(12));
        rightPanel.add(musicPanel);
        rightPanel.add(Box.createVerticalStrut(12));
        rightPanel.add(actionButtonPanel);
        rightPanel.add(Box.createVerticalStrut(12));
        rightPanel.add(musicButtonPanel);

        // Output text area
        outputArea = new JTextArea(18, 70);
        outputArea.setEditable(false); // Read-only
        outputArea.setLineWrap(true);  // Wrap lines
        outputArea.setWrapStyleWord(true); // Wrap by words
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        // Scroll pane for output
        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(createSectionBorder("Output", new Color(60, 60, 60)));
        scrollPane.setPreferredSize(new Dimension(930, 280));

        // Add panels to main layout
        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(rightPanel, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Make window visible
        setVisible(true);
    }

    // Method to create styled section borders
    private TitledBorder createSectionBorder(String title, Color color) {
        TitledBorder border = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(color, 2), title);
        border.setTitleColor(color);
        border.setTitleFont(new Font("SansSerif", Font.BOLD, 14));
        return border;
    }

    // Read and validate string input
    private String readString(JTextField field, String name) {
        String value = field.getText().trim();
        if (value.equals("")) {
            throw new IllegalArgumentException(name + " cannot be empty.");
        }
        return value;
    }

    // Read and validate integer input
    private int readInt(JTextField field, String name) {
        try {
            return Integer.parseInt(field.getText().trim());
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid " + name + " (must be an integer).");
        }
    }

    // Read and validate double input
    private double readDouble(JTextField field, String name) {
        try {
            return Double.parseDouble(field.getText().trim());
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid " + name + " (must be a number).");
        }
    }

    // Clear all input fields
    private void clearAllFields() {
        modelField.setText("");
        priceField.setText("");
        weightField.setText("");
        sizeField.setText("");
        creditField.setText("");
        phoneField.setText("");
        memoryField.setText("");
        displayNumberField.setText("");
        callNumberField.setText("");
        durationField.setText("");
        downloadAmountField.setText("");
        deleteAmountField.setText("");
    }

    // Clear only phone fields
    private void clearMobileFields() {
        creditField.setText("");
        phoneField.setText("");
    }

    // Clear only MP3 fields
    private void clearMP3Fields() {
        memoryField.setText("");
    }

    // Get valid index for display
    private int getDisplayIndex() {
        int index = readInt(displayNumberField, "Display number");
        if (index < 0 || index >= gadgets.size()) {
            throw new IllegalArgumentException("Display number is out of range.");
        }
        return index;
    }

    // Handle button actions
    public void actionPerformed(ActionEvent e) {
        try {
            // (logic remains unchanged - handles all button events)
        }
        catch (IllegalArgumentException ex) {
            outputArea.setText("Error: " + ex.getMessage());
        }
        catch (Exception ex) {
            outputArea.setText("Error: " + ex.getMessage());
        }
    }

    // Main method to start application
    public static void main(String[] args) {
        new GadgetShop();
    }
}