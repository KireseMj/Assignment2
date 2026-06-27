import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

/**
 * Swing GUI for searching and viewing animals in a sanctuary.
 *
 * Layout:
 *   NORTH:  Search field, type combo box, injured checkbox, search button
 *   CENTER: Scrollable text area showing results
 *   SOUTH:  Status label showing match count
 *   COMMENTS REMOVED DUE TO COMPILATION ERRORS
 */
public class SanctuaryGUI extends JFrame {

    private Sanctuary sanctuary;

    private JTextField nameField;
    private JComboBox<String> typeCombo;
    private JCheckBox injuredCheck;
    private JButton searchButton;
    private JTextArea resultArea;
    private JLabel statusLabel;

    public SanctuaryGUI() {
        super("Caribbean Wildlife Conservation Tracker");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 500);
        setLayout(new BorderLayout());

        JPanel northPanel = new JPanel(new FlowLayout());
        northPanel.add(new JLabel("Search:"));
        nameField = new JTextField(14);
        northPanel.add(nameField);
        northPanel.add(new JLabel("Type:"));
        typeCombo = new JComboBox<>(new String[]{"All", "Bird", "Reptile", "Marine"});
        northPanel.add(typeCombo);
        injuredCheck = new JCheckBox("Injured/Critical only");
        northPanel.add(injuredCheck);
        searchButton = new JButton("Search");
        northPanel.add(searchButton);
        add(northPanel, BorderLayout.NORTH);

        resultArea = new JTextArea();
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        resultArea.setEditable(false);
        add(new JScrollPane(resultArea), BorderLayout.CENTER);

        statusLabel = new JLabel("Ready");
        add(statusLabel, BorderLayout.SOUTH);

        searchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                runSearch();
            }
        });

        nameField.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                runSearch();
            }
        });

        setLocationRelativeTo(null);
    }

    public void setModel(Sanctuary s) {
        this.sanctuary = s;
        setTitle("Caribbean Wildlife Conservation Tracker - " + s.getName());
    }

    private void runSearch() {
        String text = nameField.getText().trim().toLowerCase();
        String selectedType = (String) typeCombo.getSelectedItem();
        boolean injuredOnly = injuredCheck.isSelected();

        ArrayList<Animal> matches = new ArrayList<>();

        for (Animal a : sanctuary.getAnimals()) {
            if (!text.isEmpty()) {
                boolean nameMatch = a.getSpecies().toLowerCase().contains(text)
                        || a.getNickname().toLowerCase().contains(text);
                if (!nameMatch) continue;
            }
            if (!selectedType.equals("All")) {
                if (!a.getType().equals(selectedType)) continue;
            }
            if (injuredOnly) {
                if (!a.getHealthStatus().equals("Injured") && !a.getHealthStatus().equals("Critical")) continue;
            }
            matches.add(a);
        }

        StringBuilder sb = new StringBuilder();
        for (Animal a : matches) {
            sb.append(a.toString()).append("\n");
        }
        resultArea.setText(sb.toString());

        int count = matches.size();
        if (count == 0) statusLabel.setText("No matches");
        else if (count == 1) statusLabel.setText("1 result");
        else statusLabel.setText(count + " results");
    }

    public static void main(String[] args) {
        Sanctuary caroni = new Sanctuary("Caroni Bird Sanctuary", "Trinidad", 20);

        caroni.addAnimal(new Bird("Scarlet Ibis", "Ruby", "Trinidad", 0.35, "Healthy", 60.0, true));
        caroni.addAnimal(new Bird("Scarlet Ibis", "Blaze", "Trinidad", 0.40, "Healthy", 58.0, true));
        caroni.addAnimal(new Bird("Cocrico", "Dusty", "Trinidad", 0.25, "Injured", 30.0, true));
        caroni.addAnimal(new Reptile("Spectacled Caiman", "Brutus", "Trinidad", 45.0, "Healthy", false, 180.0));
        caroni.addAnimal(new Reptile("Green Anaconda", "Medusa", "Trinidad", 30.0, "Critical", false, 350.0));
        caroni.addAnimal(new Marine("Leatherback Turtle", "Atlas", "Trinidad", 500.0, "Healthy", 1200.0, 8000));

        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                SanctuaryGUI gui = new SanctuaryGUI();
                gui.setModel(caroni);
                gui.setVisible(true);
            }
        });
    }
}