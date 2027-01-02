package gui.dialog;

import javax.swing.*;

import manager.PetManager;
import model.PetType;

import java.awt.*;
import java.awt.event.*;

public class EditPetDialog extends JDialog {

    private PetManager petManager;

    public EditPetDialog(PetManager petManager, String petId, String name, String type, String species, String price, String ageString, String ageUnit) {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        setSize(600, 800);
        setTitle("Edit pet");
        setModal(true);
        setLocationRelativeTo(null);

        createComponents();
        setupLayout();
        addEventListeners();

        this.petManager = petManager;
        this.petId = petId;

        // Display selected pet's data
        petNameField.setText(name);
        petTypeComboBox.setSelectedItem(type);
        speciesField.setText(species);
        priceField.setText(price);
        ageField.setText(ageString);
        ageUnitComboBox.setSelectedItem(ageUnit);

        // store original data
        originalName = name;
        originalType = type;
        originalSpecies = species;
        originalPrice = price;
        originalAge = ageString;
        if (ageUnit.endsWith("s")) {
            ageUnit = ageUnit.replace("s", "");
            originalAgeUnit = ageUnit;
        } else {
            originalAgeUnit = ageUnit;
        }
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
        // create pet type combo box (gets values from PetType enum)
        PetType[] types = PetType.values();
        String[] typeText = new String[types.length];
        for (int i = 0; i < types.length; i++) {
            typeText[i] = types[i].getLabel();
        }
        petTypeComboBox = new JComboBox<>(typeText);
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
            ageUnitComboBox.setSelectedItem(originalAgeUnit);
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
                if (hasEmptyFields()) {
                    JOptionPane.showMessageDialog(null, "Do not leave empty fields");
                    return;
                }

                // validate fields
                String petName = petNameField.getText().trim();
                String ageText = ageField.getText().trim();
                String priceText = priceField.getText().trim();
                if (!validateFields(petName, ageText, priceText)) {
                    return;
                }

                String ageUnit = "";
                // singular o plural na month or year
                if ((Integer.parseInt(ageText) > 1)) {
                    ageUnit = ageUnitComboBox.getSelectedItem().toString() + "s";
                } else {
                    ageUnit = ageUnitComboBox.getSelectedItem().toString();
                }
                String age = ageText + " " + ageUnit;

                boolean updated = petManager.updatePet(
                    petId,
                    petName,
                    age,
                    speciesField.getText(),
                    priceText,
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

    //
    // helper gui methods
    //

    private boolean hasEmptyFields() {
        boolean emptyPetNameField = petNameField.getText().isBlank();
        boolean emptySpeciesField = speciesField.getText().isBlank();
        boolean emptyPriceField = priceField.getText().isBlank();
        boolean emptyAgeField = ageField.getText().isBlank();
        boolean noPetTypeSelected = petTypeComboBox.getSelectedIndex() == -1;
        boolean noAgeUnitSelected = ageUnitComboBox.getSelectedIndex() == -1;

        return emptyPetNameField ||
        emptySpeciesField ||
        emptyPriceField ||
        emptyAgeField ||
        noPetTypeSelected ||
        noAgeUnitSelected;

    }

    private boolean validateFields(String petName, String ageString, String priceString) {
        if (!petManager.validatePetName(petName)) {
            displayInvalidPetNameMessage();
            return false;
        }

        if (!petManager.validatePetAge(ageString)) {
            JOptionPane.showMessageDialog(null, "Age must be a positive whole number");
            return false;
        }

        if (!petManager.validatePetPrice(priceString)) {
            JOptionPane.showMessageDialog(null, "Price must not be negative or exceed 100000");
            return false;
        }
        return true;
    }

    private void displayInvalidPetNameMessage() {
        JOptionPane.showMessageDialog(null, 
            "Pet name should have:\n" +
            " - no numbers\n" +
            " - no special characters\n" +
            " - start and end with letters\n" +
            " - between 2 and 20 characters"
        );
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
    private String originalAgeUnit;
    private String petId;
}