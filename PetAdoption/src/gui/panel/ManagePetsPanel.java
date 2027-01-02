package gui.panel;

import javax.swing.*;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.awt.event.*;
import javax.swing.event.ListSelectionEvent;

import model.*;
import manager.*;
import java.util.*;
import gui.dialog.*;

public class ManagePetsPanel extends JPanel {

    private PetManager petManager;
    private AdoptionRecordManager adoptionRecordManager;
    private AdoptionRecordPanel adoptionRecordPanel;
    // naay reference sa adoptionRecordPanel para ma refresh after mag process ug adoption
    
    public ManagePetsPanel(PetManager petManager, AdoptionRecordManager adoptionRecordManager, AdoptionRecordPanel adoptionRecordPanel) {
        setBackground(Color.WHITE);
        setLayout(new BorderLayout());

        this.petManager = petManager;
        this.adoptionRecordManager = adoptionRecordManager;
        this.adoptionRecordPanel = adoptionRecordPanel;

        createComponents();
        setupLayout();
        addEventListeners();
    }

    private void createComponents() {
        // create header panel
        headerPanel = new JPanel();
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setOpaque(false);
        Color mainColor = new Color(15, 82, 186);

        // create manage pet label
        managePetLabel = new JLabel("Manage Pets");
        managePetLabel.setFont(new Font("Arial", Font.BOLD, 26));
        managePetLabel.setForeground(mainColor);
        managePetLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // create pet id label
        Font fieldLabelFont = new Font("Arial", Font.PLAIN, 18);
        petIdLabel = new JLabel("Pet ID:");
        petIdLabel.setFont(fieldLabelFont);

        // create pet id field
        petIdField = new JTextField();
        petIdField.setEditable(false);

        // create name label
        nameLabel = new JLabel("Name:");
        nameLabel.setFont(fieldLabelFont);

        // create name field
        nameField = new JTextField();
        nameField.setEditable(false);

        // create type label
        typeLabel = new JLabel("Type:");
        typeLabel.setFont(fieldLabelFont);

        // create type field
        typeField = new JTextField();
        typeField.setEditable(false);

        // create speicies label
        speciesLabel = new JLabel("Species:");
        speciesLabel.setFont(fieldLabelFont);

        // create species field
        speciesField = new JTextField();
        speciesField.setEditable(false);
        
        // create price label
        priceLabel = new JLabel("Price:");
        priceLabel.setFont(fieldLabelFont);

        // create price field
        priceField = new JTextField();
        priceField.setEditable(false);

        // create age label
        ageLabel = new JLabel("Age:");
        ageLabel.setFont(fieldLabelFont);

        // create age field
        ageField = new JTextField();
        ageField.setEditable(false);

        // buttons
        // create add button
        Font buttonFont = new Font("Arial", Font.PLAIN, 18);
        addButton = new JButton("ADD");
        addButton.setBackground(mainColor);
        addButton.setForeground(Color.WHITE);
        addButton.setFont(buttonFont);

        // create editButton
        editButton = new JButton("EDIT");
        editButton.setBackground(mainColor);
        editButton.setForeground(Color.WHITE);
        editButton.setFont(buttonFont);

        // create remove button
        removeButton = new JButton("REMOVE");
        removeButton.setBackground(new Color(209, 66, 27));
        removeButton.setForeground(Color.WHITE);
        removeButton.setFont(buttonFont);

        // create process adoption button
        processAdoptionButton = new JButton("PROCESS ADOPTION");
        processAdoptionButton.setBackground(mainColor);
        processAdoptionButton.setForeground(Color.WHITE);
        processAdoptionButton.setFont(buttonFont);

        // create pet list label
        petListLabel = new JLabel("Pet List:");
        
        // create pet list table
        String[] columnNames = {
            "Pet ID:", "Pet Name", "Pet Age:", "Species:", "Price:", "Pet Type:"
        };

        tableModel = new DefaultTableModel(null, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        petListTable = new JTable(tableModel);
        petListTable.getTableHeader().setReorderingAllowed(false);
        petListTable.getTableHeader().setResizingAllowed(false);

        // display arraylist to table
        refreshTable();
        
        // create content panel
        contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout());

        // create form panel
        formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());

        // create button panel 
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 40, 15));

        // create table panel
        tablePanel = new JPanel();
        tablePanel.setLayout(new BorderLayout());
        
        // create left and right form panels
        leftFormPanel = new JPanel();
        leftFormPanel.setLayout(new GridBagLayout());

        rightFormPanel = new JPanel();
        rightFormPanel.setLayout(new GridBagLayout());  
    }

    private void setupLayout() {
        // setup the header
        // add managePetLabel to headerPanel
        headerPanel.add(managePetLabel, BorderLayout.CENTER);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        // (setting up form using gridbaglayouts)
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // (setup left form panel)
        // add petIdLabel to leftFormPanel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        leftFormPanel.add(petIdLabel, gbc);

        // add petIdField to leftFormPanel
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        leftFormPanel.add(petIdField, gbc);

        // add nameLabel to leftFormPanel
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        leftFormPanel.add(nameLabel, gbc);

        // add nameField to leftFormPanel
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        leftFormPanel.add(nameField, gbc);

        // add typeLabel to leftFormPanel
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        leftFormPanel.add(typeLabel, gbc);

        // add typeField to leftFormPanel
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        leftFormPanel.add(typeField, gbc);

        // (setup right form panel)
        // add speciesLabel to rigthFormPanel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        rightFormPanel.add(speciesLabel, gbc);

        // add speciesField to rightFormPanel
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        rightFormPanel.add(speciesField, gbc);

        // add priceLabel to rightFormPanel
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        rightFormPanel.add(priceLabel, gbc);

        // add priceField to rightFormPanel
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        rightFormPanel.add(priceField, gbc);

        // add ageLabel to rightFormPanel
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        rightFormPanel.add(ageLabel, gbc);

        // add ageField to rightFormPanel
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        rightFormPanel.add(ageField, gbc);

        // add both leftFormPanel and rightFormPanel to formPanel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        formPanel.add(leftFormPanel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        formPanel.add(rightFormPanel, gbc);

        // (setup buttons)
        // add buttons to buttonPanel
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(processAdoptionButton);

        // (setup pet list table)
        // add petListLabel to top of tablePanel
        tablePanel.add(petListLabel, BorderLayout.NORTH);
        // add petListTable to center of  tablePanel
        tablePanel.add(new JScrollPane(petListTable), BorderLayout.CENTER);

        // assemble smaller panels to contentPanel
        contentPanel.add(formPanel, BorderLayout.NORTH);
        contentPanel.add(buttonPanel, BorderLayout.CENTER);
        contentPanel.add(tablePanel, BorderLayout.SOUTH);

        // add header and content panels to main panel (ManagePetsPanel)
        add(headerPanel, BorderLayout.NORTH);
        add(contentPanel, BorderLayout.CENTER);
    }

    private void addEventListeners() {
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                AddPetDialog addPetDialog = new AddPetDialog(petManager);
                addPetDialog.setVisible(true);
                refreshTable(); // refresh table after adding new pet
            }
        });

        editButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int selectedRow = petListTable.getSelectedRow();

                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(null, "Please select a pet first.");
                    return;
                }

                // get pet detials then pass it to edit dialog
                String petId = petListTable.getValueAt(selectedRow, 0).toString();
                String name = petListTable.getValueAt(selectedRow, 1).toString();
                String ageString = petListTable.getValueAt(selectedRow, 2).toString().split(" ")[0];
                String ageUnit = petListTable.getValueAt(selectedRow, 2).toString().split(" ")[1];
                String species = petListTable.getValueAt(selectedRow, 3).toString();
                String price = petListTable.getValueAt(selectedRow, 4).toString();
                String type = petListTable.getValueAt(selectedRow, 5).toString();


                EditPetDialog editPetDialog = new EditPetDialog(
                    petManager, petId, name, type, species, price, ageString, ageUnit
                );

                editPetDialog.setVisible(true);
                refreshTable();
            }
        });

        removeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int selectedRow = petListTable.getSelectedRow();

                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(null, "Please select a pet first.");
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(
                    null,
                    "Are you sure you want to remove this pet?",
                    "Confirm Removal",
                    JOptionPane.YES_NO_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {

                    String petId = petListTable.getValueAt(selectedRow, 0).toString();

                    boolean removed = petManager.removePet(petId);

                    if (removed) {
                        JOptionPane.showMessageDialog(null, "Pet removed successfully!");

                        refreshTable();

                        petIdField.setText("");
                        nameField.setText("");
                        typeField.setText("");
                        speciesField.setText("");
                        priceField.setText("");
                        ageField.setText("");

                    } else {
                        JOptionPane.showMessageDialog(null, "Failed to remove pet.");
                    }
                }
            }
        });

        processAdoptionButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow  = petListTable.getSelectedRow();

                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(null, "Please choose a pet first.");
                    return;
                }

                // get selected pet data
                String petId = petIdField.getText().trim();
                String name = nameField.getText().trim();
                String age = ageField.getText().trim();
                String species = speciesField.getText().trim();
                double price = Double.parseDouble(priceField.getText().trim());
                String type = typeField.getText().trim();
                
                Pet selectedPet = new Pet(petId, name, age, species, price, type);

                ProcessAdoptionDialog processAdoptionDialog = new ProcessAdoptionDialog(
                    adoptionRecordManager,
                    petManager,
                    selectedPet
                );
                processAdoptionDialog.setVisible(true);
                refreshTable();
                adoptionRecordPanel.refreshAdoptionRecords();
            }
        });

        petListTable.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting() && petListTable.getSelectedRow() != -1) {
                    int selectedRow = petListTable.getSelectedRow();
                    
                    // get values from each column of selected row and strore it in string array
                    int columnCount = petListTable.getColumnCount();
                    String[] rowData = new String[columnCount];
                    for (int i = 0; i < columnCount; i++) {
                        rowData[i] = petListTable.getValueAt(selectedRow, i).toString();
                    }
                    // populate text fields with table's selected row
                    populateTextFields(rowData);
                }
            }
        });
    }

    //
    // gui helper methods
    //
    private void populateTextFields(String[] rowData) {
        petIdField.setText(rowData[0]);
        nameField.setText(rowData[1]);
        ageField.setText(rowData[2]);
        speciesField.setText(rowData[3]);
        priceField.setText(rowData[4]);
        typeField.setText(rowData[5]);
    }

    private void refreshTable() {
        tableModel.setRowCount(0); // clear table

        // load updated arraylist
        ArrayList<Pet> pets = petManager.getPetData();

        for (Pet pet : pets) {
            String petId = pet.getPetId();
            String petName = pet.getName();
            String petAge = pet.getAge();
            String species = pet.getSpecies();
            double price = pet.getPrice();
            String type = pet.getType();

            // add to jtable row
            tableModel.addRow(new Object[] {petId, petName, petAge, species, price, type});
        }
    }

    private JPanel headerPanel;
    private JLabel managePetLabel;
    private JLabel petIdLabel;
    private JTextField petIdField;
    private JLabel nameLabel;
    private JTextField nameField;
    private JLabel typeLabel;
    private JTextField typeField;
    private JLabel speciesLabel;
    private JTextField speciesField;
    private JLabel priceLabel;
    private JTextField priceField;
    private JLabel ageLabel;
    private JTextField ageField;
    private JButton addButton;
    private JButton editButton;
    private JButton removeButton;
    private JLabel petListLabel;
    private JTable petListTable;
    private JPanel contentPanel;
    private JPanel formPanel;
    private JPanel buttonPanel;
    private JPanel tablePanel;
    private JPanel leftFormPanel;
    private JPanel rightFormPanel;
    private DefaultTableModel tableModel;
    private JButton processAdoptionButton;

}