package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

import model.Pet;
import manager.PetManager;

/*
mau ni ang mu pop up kapag mu pindot ang user 
sa add button didtoas managePetPanel, parehas rapud
kapag mag add ug adopter jdialog japon
 */

public class AddPetDialog extends JDialog {

    private final PetManager petManager = new PetManager();

    public AddPetDialog() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        setSize(600, 800);
        setTitle("Add pet");
        setModal(true);
        setLocationRelativeTo(null);

        createComponents();
        setupLayout();
        addEventListeners();
    }

    private void createComponents() {
        // create header panel
        Color mainColor = new Color(15, 82, 186);
        headerPanel = new JPanel();
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(30, 10, 30, 10));

        // create add pet label
        addPetLabel = new JLabel("Add Pet");
        addPetLabel.setForeground(mainColor);
        addPetLabel.setFont(new Font("Arial", Font.BOLD, 26));
        addPetLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // create content Panel
        contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setLayout(new GridBagLayout());

        // create centered form panel
        centeredFormPanel = new JPanel();
        centeredFormPanel.setLayout(new GridBagLayout());

        Font formFont = new Font("Arial", Font.PLAIN, 16);
        // (creating add pet form components)
        // create enter pet name label
        enterPetNameLabel = new JLabel("Enter pet name:");
        enterPetNameLabel.setFont(formFont);

        // create pet name textfield
        petNameField = new JTextField();
        petNameField.setFont(formFont);

        // create choose pet type label
        choosePetTypeLabel = new JLabel("Choose pet type:");
        choosePetTypeLabel.setFont(formFont);

        // create pet type combo box
        String[] samplePetTypes = {
            "Cat", 
            "Dog", 
            "Rabbit",
            "Hamster",
            "Guinea Pig",
            "Bird",
            "Fish",
            "Turtle"    
        };
        petTypeComboBox = new JComboBox<>(samplePetTypes);
        petTypeComboBox.setFont(formFont);

        // create enter species label
        enterSpeciesLabel = new JLabel("Enter species:");
        enterSpeciesLabel.setFont(formFont);

        // create species textfield
        speciesField = new JTextField();
        speciesField.setFont(formFont);

        // create enter price label
        enterPriceLabel = new JLabel("Enter price:");
        enterPriceLabel.setFont(formFont);

        // create price textfield
        priceField = new JTextField();
        priceField.setFont(formFont);

        // create enter age label
        enterAgeLabel = new JLabel("Enter age:");
        enterAgeLabel.setFont(formFont);

        // create age number textfield
        ageField = new JTextField();
        ageField.setFont(formFont);

        // create age unit combo box (for month or years)
        String[] units = {"Month", "Year"};
        ageUnitComboBox = new JComboBox<>(units);

        // create buttonPanel
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 30));

        // create CLEAR button
        clearButton = new JButton("CLEAR");
        clearButton.setFont(formFont);
        clearButton.setBackground(mainColor);
        clearButton.setForeground(Color.WHITE);

        // create ADD button
        addButton = new JButton("ADD");
        addButton.setFont(formFont);
        addButton.setBackground(mainColor);
        addButton.setForeground(Color.WHITE);

        // create CANCEL BUTTON
        cancelButton = new JButton("CANCEL");
        cancelButton.setFont(formFont);
        cancelButton.setBackground(new Color(209, 66, 27));
        cancelButton.setForeground(Color.WHITE);
    }

    private void setupLayout() {
        // add addPetLabel to headerPanel
        headerPanel.add(addPetLabel, BorderLayout.CENTER);
        
        // add headerPanel to top of AddPetDialog
        add(headerPanel, BorderLayout.NORTH);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // (add form components to centeredFormPanel)
        // add enterPetNameLabel to centeredFormPanel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(enterPetNameLabel, gbc);

        // add petNameField to centeredFormPanel
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredFormPanel.add(petNameField, gbc);

        // add choosePetTypeLabel to centeredFormPanel
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(choosePetTypeLabel, gbc);

        // add petTypeComboBox to centeredFormPanel
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_START;
        centeredFormPanel.add(petTypeComboBox, gbc);

        // add enterSpeciesLabel to centeredFormPanel
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(enterSpeciesLabel, gbc);

        // add speciesField to centeredFormPanel
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredFormPanel.add(speciesField, gbc);

        // add enterPriceLabel to centeredFormPanel
        gbc.gridx = 0; 
        gbc.gridy = 3;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(enterPriceLabel, gbc);
        
        // add priceField to centeredFormPanel
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredFormPanel.add(priceField, gbc);

        // add enterAgeLabel to centeredFormPanel
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_START;
        centeredFormPanel.add(enterAgeLabel, gbc);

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
        buttonPanel.add(clearButton);
        buttonPanel.add(addButton);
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
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                petNameField.setText("");
                petTypeComboBox.setSelectedIndex(-1);
                speciesField.setText("");
                priceField.setText("");
                ageField.setText("");
                ageUnitComboBox.setSelectedIndex(-1);
            }
        });

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (hasEmptyFields()) {
                    JOptionPane.showMessageDialog(null, "Do not leave empty fields");
                    return;
                }

                // validate string inputs
                String petName = petNameField.getText();
                String petAgeString = ageField.getText();
                String priceString = priceField.getText();

                if (!petManager.validatePetName(petName)) {
                    displayInvalidPetNameMessage();
                    return;
                }

                if (!petManager.validatePetAge(petAgeString)) {
                    JOptionPane.showMessageDialog(null, "Age must be a positive whole number");
                    return;
                }

                if (!petManager.validatePetPrice(priceString)) {
                    JOptionPane.showMessageDialog(null, "Price must not be negative or exceed 100000");
                    return;
                }

                
                String ageUnit = "";
                // singular o plural na month or year
                if (Integer.parseInt(petAgeString) > 1) {
                    ageUnit = ageUnitComboBox.getSelectedItem().toString() + "s";
                } else {
                    ageUnit = ageUnitComboBox.getSelectedItem().toString();
                }

                String species = speciesField.getText();
                String petType = petTypeComboBox.getSelectedItem().toString();
                String finalAge = petAgeString + " "  + ageUnit;

                petManager.addPet(petName, finalAge, species, priceString, petType);
                JOptionPane.showMessageDialog(null, "Successfully added pet");
                dispose();
            }
        });
    }

    //
    // helper gui methods
    //
    private void displayInvalidPetNameMessage() {
        JOptionPane.showMessageDialog(null, 
            "Pet name should have:\n" +
            " - no numbers\n" +
            " - no special characters\n" +
            " - start and end with letters\n" +
            " - between 2 and 20 characters"
        );
    }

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

    private JPanel headerPanel;
    private JLabel addPetLabel;
    private JPanel contentPanel;
    private JPanel centeredFormPanel;
    private JLabel enterPetNameLabel;
    private JTextField petNameField;
    private JLabel choosePetTypeLabel;
    private JComboBox petTypeComboBox;
    private JLabel enterSpeciesLabel;
    private JTextField speciesField;
    private JLabel enterPriceLabel;
    private JTextField priceField;
    private JLabel enterAgeLabel;
    private JTextField ageField;
    private JComboBox ageUnitComboBox;
    private JPanel buttonPanel;
    private JButton clearButton;
    private JButton addButton;
    private JButton cancelButton;
}
