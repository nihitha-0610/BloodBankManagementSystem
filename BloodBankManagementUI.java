import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class BloodBankManagementUI extends JFrame {

    // Donor inputs
    private JTextField donorNameField, donorAgeField, donorBloodGroupField;
    private JButton donorSubmitButton;

    // Patient inputs
    private JTextField patientNameField, patientAgeField, patientBloodGroupField;
    private JButton patientSubmitButton;

    // Blood Availability check inputs
    private JTextField checkBloodGroupField;
    private JButton checkAvailabilityButton;
    private JLabel availabilityResultLabel;

    // Display tables for Donors and Patients
    private DefaultTableModel donorTableModel, patientTableModel;

    // Simulated blood stock (for availability checking)
    private final Map<String, Integer> bloodStock;

    public BloodBankManagementUI() {
        super("Blood Bank Management System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 650);
        setLocationRelativeTo(null);

        bloodStock = new HashMap<>();
        // Initialize some blood stocks (simulate availability)
        bloodStock.put("A+", 10);
        bloodStock.put("A-", 4);
        bloodStock.put("B+", 7);
        bloodStock.put("B-", 3);
        bloodStock.put("O+", 12);
        bloodStock.put("O-", 5);
        bloodStock.put("AB+", 2);
        bloodStock.put("AB-", 1);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.BOTH;

        // Donor panel
        JPanel donorPanel = new JPanel(new GridBagLayout());
        donorPanel.setBorder(BorderFactory.createTitledBorder("Donor Details"));
        donorNameField = new JTextField(15);
        donorAgeField = new JTextField(5);
        donorBloodGroupField = new JTextField(5);
        donorSubmitButton = new JButton("Add Donor");

        addLabeledField(donorPanel, "Name:", donorNameField, 0);
        addLabeledField(donorPanel, "Age:", donorAgeField, 1);
        addLabeledField(donorPanel, "Blood Group:", donorBloodGroupField, 2);
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        donorPanel.add(donorSubmitButton, gbc);

        // Patient panel
        JPanel patientPanel = new JPanel(new GridBagLayout());
        patientPanel.setBorder(BorderFactory.createTitledBorder("Patient Details"));
        patientNameField = new JTextField(15);
        patientAgeField = new JTextField(5);
        patientBloodGroupField = new JTextField(5);
        patientSubmitButton = new JButton("Add Patient");

        addLabeledField(patientPanel, "Name:", patientNameField, 0);
        addLabeledField(patientPanel, "Age:", patientAgeField, 1);
        addLabeledField(patientPanel, "Blood Group:", patientBloodGroupField, 2);
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        patientPanel.add(patientSubmitButton, gbc);
        
        // Availability check panel
        JPanel availabilityPanel = new JPanel(new GridBagLayout());
        availabilityPanel.setBorder(BorderFactory.createTitledBorder("Check Blood Group Availability"));
        checkBloodGroupField = new JTextField(10);
        checkAvailabilityButton = new JButton("Check Availability");
        availabilityResultLabel = new JLabel("Enter a blood group and click Check.");

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 0;
        availabilityPanel.add(new JLabel("Blood Group:"), gbc);
        gbc.gridx = 1;
        availabilityPanel.add(checkBloodGroupField, gbc);
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        availabilityPanel.add(checkAvailabilityButton, gbc);
        gbc.gridy = 2;
        availabilityPanel.add(availabilityResultLabel, gbc);

        // Donor table setup
        donorTableModel = new DefaultTableModel(new Object[]{"Name", "Age", "Blood Group"}, 0);
        JTable donorTable = new JTable(donorTableModel);
        JScrollPane donorTableScroll = new JScrollPane(donorTable);
        donorTableScroll.setPreferredSize(new Dimension(400, 180));
        JPanel donorTablePanel = new JPanel(new BorderLayout());
        donorTablePanel.setBorder(BorderFactory.createTitledBorder("Donors"));
        donorTablePanel.add(donorTableScroll, BorderLayout.CENTER);

        // Patient table setup
        patientTableModel = new DefaultTableModel(new Object[]{"Name", "Age", "Blood Group"}, 0);
        JTable patientTable = new JTable(patientTableModel);
        JScrollPane patientTableScroll = new JScrollPane(patientTable);
        patientTableScroll.setPreferredSize(new Dimension(400, 180));
        JPanel patientTablePanel = new JPanel(new BorderLayout());
        patientTablePanel.setBorder(BorderFactory.createTitledBorder("Patients"));
        patientTablePanel.add(patientTableScroll, BorderLayout.CENTER);

        // Arrange main layout
        gbc.gridwidth = 1;
        gbc.weightx = 0.5; gbc.weighty = 0.0;
        gbc.gridx = 0; gbc.gridy = 0;
        mainPanel.add(donorPanel, gbc);
        gbc.gridx = 1;
        mainPanel.add(patientPanel, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        mainPanel.add(availabilityPanel, gbc);
        gbc.gridx = 1;
        JPanel tablesPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        tablesPanel.add(donorTablePanel);
        tablesPanel.add(patientTablePanel);
        mainPanel.add(tablesPanel, gbc);

        add(mainPanel);

        // Donor add action
        donorSubmitButton.addActionListener(e -> {
            String name = donorNameField.getText().trim();
            String age = donorAgeField.getText().trim();
            String bg = donorBloodGroupField.getText().trim().toUpperCase();

            if (!name.isEmpty() && !age.isEmpty() && !bg.isEmpty()) {
                donorTableModel.addRow(new Object[]{name, age, bg});
                donorNameField.setText("");
                donorAgeField.setText("");
                donorBloodGroupField.setText("");
                // Optionally update stock (for demo only)
                bloodStock.put(bg, bloodStock.getOrDefault(bg, 0) + 1);
            }
        });

        // Patient add action
        patientSubmitButton.addActionListener(e -> {
            String name = patientNameField.getText().trim();
            String age = patientAgeField.getText().trim();
            String bg = patientBloodGroupField.getText().trim().toUpperCase();

            if (!name.isEmpty() && !age.isEmpty() && !bg.isEmpty()) {
                patientTableModel.addRow(new Object[]{name, age, bg});
                patientNameField.setText("");
                patientAgeField.setText("");
                patientBloodGroupField.setText("");
            }
        });

        // Check blood availability action
        checkAvailabilityButton.addActionListener(e -> {
            String bg = checkBloodGroupField.getText().trim().toUpperCase();
            if (bg.isEmpty()) {
                availabilityResultLabel.setText("Please enter a blood group.");
                return;
            }
            Integer units = bloodStock.get(bg);
            if (units != null && units > 0) {
                availabilityResultLabel.setText("Blood group " + bg + " is available (" + units + " units).");
            } else {
                availabilityResultLabel.setText("Blood group " + bg + " is NOT available.");
            }
        });
    }

    private void addLabeledField(JPanel panel, String labelText, JTextField textField, int yPos) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 0;
        gbc.gridy = yPos;
        panel.add(new JLabel(labelText), gbc);

        gbc.gridx = 1;
        panel.add(textField, gbc);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BloodBankManagementUI frame = new BloodBankManagementUI();
            frame.setVisible(true);
        });
    }
}
