package gui;

import javax.swing.*;

import manager.PetManager;

import java.awt.*;
import java.awt.event.*;

public class EditPetDialog extends JDialog {
    public EditPetDialog(String petId, String name, String type, String species, String price, String age) {
setLayout(new BorderLayout());
setBackground(Color.WHITE);
setSize(600, 800);
setTitle("Edit pet");
setModal(true);
setLocationRelativeTo(null);

createComponents();
setupLayout();
addEventListeners();

this.petId = petId;

// Display selected pet information
petNameField.setText(name);
petTypeComboBox.setSelectedItem(type);
speciesField.setText(species);
priceField.setText(price);
ageField.setText(age);

originalName = name;
originalType = type;
originalSpecies = species;
originalPrice = price;
originalAge = age;

}

    private void createComponents() {
        // create header panel
        Color mainColor = new Color(15, 82, 186);
        headerPanel = new JPanel();
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(30, 10, 30, 10));

        // create edit pet label
        editPetLabel = new JLabel("Edit Pet");
        editPetLabel.setForeground(mainColor);
        editPetLabel.setFont(new Font("Arial", Font.BOLD, 26));
        editPetLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // create content Panel
        contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setLayout(new GridBagLayout());

        // create centered form panel
        centeredFormPanel = new JPanel();
        centeredFormPanel.setLayout(new GridBagLayout());

        Font formFont = new Font("Arial", Font.PLAIN, 16);
        // (creating add pet form components)
        // create edit pet name label
        editPetNameLabel = new JLabel("Edit pet name:");
        editPetNameLabel.setFont(formFont);

        // create pet name textfield
        petNameField = new JTextField();
        petNameField.setFont(formFont);

        // create edit pet type label
        editPetTypeLabel = new JLabel("Edit pet type:");
        editPetTypeLabel.setFont(formFont);

        // create pet type combo box
        String[] samplePetTypes = {"CAT", "DOG", "WHALE"};
        petTypeComboBox = new JComboBox<>(samplePetTypes);
        petTypeComboBox.setFont(formFont);

        // create edit species label
        editSpeciesLabel = new JLabel("Edit species:");
        editSpeciesLabel.setFont(formFont);

        // create species textfield
        speciesField = new JTextField();
        speciesField.setFont(formFont);

        // create edit price label
        editPriceLabel = new JLabel("Edit price:");
        editPriceLabel.setFont(formFont);

        // create price textfield
        priceField = new JTextField();
        priceField.setFont(formFont);

        // create edit age label
        editAgeLabel = new JLabel("Edit age:");
        editAgeLabel.setFont(formFont);

        // create age number textfield
        ageField = new JTextField();
        ageField.setFont(formFont);

        // create age unit combo box (for month or years)
        String[] units = {"Month", "Year"};
        ageUnitComboBox = new JComboBox<>(units);

        // create buttonPanel
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 30));
        
        // create RESET button
        resetButton = new JButton("RESET");
        resetButton.setFont(formFont);
        resetButton.setBackground(mainColor);
        resetButton.setForeground(Color.WHITE);

        // create CONFIRM button
        confirmButton = new JButton("CONFIRM");
        confirmButton.setFont(formFont);
        confirmButton.setBackground(mainColor);
        confirmButton.setForeground(Color.WHITE);

        // create CANCEL BUTTON
        cancelButton = new JButton("CANCEL");
        cancelButton.setFont(formFont);
        cancelButton.setBackground(new Color(209, 66, 27));
        cancelButton.setForeground(Color.WHITE);
    }

    private void setupLayout() {
        // add editPetLabel to headerPanel
        headerPanel.add(editPetLabel, BorderLayout.CENTER);
        
        // add headerPanel to top of EditPetDialog
        add(headerPanel, BorderLayout.NORTH);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // (add form components to centeredFormPanel)
        // add editPetNameLabel to centeredFormPanel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(editPetNameLabel, gbc);

        // add petNameField to centeredFormPanel
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredFormPanel.add(petNameField, gbc);

        // add editPetTypeLabel to centeredFormPanel
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(editPetTypeLabel, gbc);

        // add petTypeComboBox to centeredFormPanel
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_START;
        centeredFormPanel.add(petTypeComboBox, gbc);

        // add editSpeciesLabel to centeredFormPanel
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(editSpeciesLabel, gbc);

        // add speciesField to centeredFormPanel
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredFormPanel.add(speciesField, gbc);

        // add editPriceLabel to centeredFormPanel
        gbc.gridx = 0; 
        gbc.gridy = 3;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(editPriceLabel, gbc);
        
        // add priceField to centeredFormPanel
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredFormPanel.add(priceField, gbc);

        // add editAgeLabel to centeredFormPanel
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_START;
        centeredFormPanel.add(editAgeLabel, gbc);

        // add ageField to centeredFormPanel
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 1;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(ageField, gbc);

        // add ageUnitComboBox to centeredFormPanel
        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.gridwidth = 1;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_START;
        centeredFormPanel.add(ageUnitComboBox, gbc);

        // add buttons to buttonPanel
        buttonPanel.add(resetButton);
        buttonPanel.add(confirmButton);
        buttonPanel.add(cancelButton);

        // add buttonPanel to centeredFormPanel
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredFormPanel.add(buttonPanel, gbc);

        // add centeredFormPanel to contentPanel
        // reset constraints
        gbc.gridx=  0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.weightx = 0.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.NORTH;
        contentPanel.add(centeredFormPanel, gbc);

        // add contentPanel to AddPetDialog
        add(contentPanel, BorderLayout.CENTER);
    }

    private void addEventListeners() {
        // RESET BUTTON
resetButton.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        petNameField.setText(originalName);
        petTypeComboBox.setSelectedItem(originalType);
        speciesField.setText(originalSpecies);
        priceField.setText(originalPrice);
        ageField.setText(originalAge);
    }
});

// CANCEL BUTTON
cancelButton.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        dispose();
    }
});

// CONFIRM BUTTON
confirmButton.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {

        PetManager manager = new PetManager();

        boolean updated = manager.updatePet(
            petId,
            petNameField.getText(),
            ageField.getText(),
            speciesField.getText(),
            priceField.getText(),
            petTypeComboBox.getSelectedItem().toString()
        );

        if (updated) {
            JOptionPane.showMessageDialog(null, "Pet updated successfully!");
            dispose();
        } else {
            JOptionPane.showMessageDialog(null, "Failed to update pet.");
        }
    }
});
    }

    private JPanel headerPanel;
    private JLabel editPetLabel;
    private JPanel contentPanel;
    private JPanel centeredFormPanel;
    private JLabel editPetNameLabel;
    private JTextField petNameField;
    private JLabel editPetTypeLabel;
    private JComboBox petTypeComboBox;
    private JLabel editSpeciesLabel;
    private JTextField speciesField;
    private JLabel editPriceLabel;
    private JTextField priceField;
    private JLabel editAgeLabel;
    private JTextField ageField;
    private JComboBox ageUnitComboBox;
    private JPanel buttonPanel;
    private JButton resetButton;
    private JButton confirmButton;
    private JButton cancelButton;
    private String originalName;
    private String originalType;
    private String originalSpecies;
    private String originalPrice;
    private String originalAge;
    private String petId;
}
