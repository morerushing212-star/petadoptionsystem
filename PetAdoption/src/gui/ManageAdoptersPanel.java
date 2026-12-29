package gui;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.awt.event.*;

public class ManageAdoptersPanel extends JPanel {
    
    public ManageAdoptersPanel() {
        setBackground(Color.WHITE);
        setLayout(new BorderLayout());

        createComponents();
        setupLayout();
        addEventListeners();
    }

    private void createComponents() {
        // create header panel
        headerPanel = new JPanel();
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setOpaque(false);

        // create manage adopter label
        manageAdopterLabel = new JLabel("Manage Adopters");
        manageAdopterLabel.setFont(new Font("Arial", Font.BOLD, 26));
        manageAdopterLabel.setForeground(new Color(15, 82, 186));
        manageAdopterLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // create adopter id label
        Font fieldLabelFont = new Font("Arial", Font.PLAIN, 18);
        adopterIdLabel = new JLabel("Adopter ID:");
        adopterIdLabel.setFont(fieldLabelFont);

        // create adopter id textfield
        adopterIdField = new JTextField();
        adopterIdField.setEditable(false);

        // create name label
        nameLabel = new JLabel("Name:");
        nameLabel.setFont(fieldLabelFont);

        // create name textfield
        nameField = new JTextField();
        nameField.setEditable(false);

        // create age label
        ageLabel = new JLabel("Age:");
        ageLabel.setFont(fieldLabelFont);

        // create age textfield
        ageField = new JTextField();
        ageField.setEditable(false);

        // create contact label
        contactLabel = new JLabel("Contact:");
        contactLabel.setFont(fieldLabelFont);

        // create contact textfield
        contactField = new JTextField();
        contactField.setEditable(false);

        // create address label
        addressLabel = new JLabel("Address:");
        addressLabel.setFont(fieldLabelFont);

        // create address textfield
        addressField = new JTextField();
        addressField.setEditable(false);
        
        // create email label
        emailLabel = new JLabel("Email:");
        emailLabel.setFont(fieldLabelFont);

        // create email textField
        emailField = new JTextField();
        emailField.setEditable(false);

        // (buttons)
        // create add button
        Font buttonFont = new Font("Arial", Font.PLAIN, 18);
        addButton = new JButton("ADD");
        addButton.setBackground(new Color(15, 82, 186));
        addButton.setForeground(Color.WHITE);
        addButton.setFont(buttonFont);

        // create editButton
        editButton = new JButton("EDIT");
        editButton.setBackground(new Color(15, 82, 186));
        editButton.setForeground(Color.WHITE);
        editButton.setFont(buttonFont);

        // create remove button
        removeButton = new JButton("REMOVE");
        removeButton.setBackground(new Color(15, 82, 186));
        removeButton.setForeground(Color.WHITE);
        removeButton.setFont(buttonFont);

        // create adopter list label
        adopterListLabel = new JLabel("Adopter List:");
        
        // create adopter list table
        String[] columnNames = {
            "Adopter ID:", "Name:", "Age:", "Contact:", "Address:", "Email:"
        };

        Object[][] tableData = {
            {"1", "Tyrone", "20", "09123456789", "Dahican", "tyrone@gmail.com"},
            {"2", "Mark", "21", "09123456789", "Dahican", "mark@gmail.com"},
            {"3", "Deniel", "22", "09123456789", "Dahican", "deniel@gmail.com"}
        };

        tableModel = new DefaultTableModel(tableData, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        adopterListTable = new JTable(tableModel);
        adopterListTable.getTableHeader().setReorderingAllowed(false);
        adopterListTable.getTableHeader().setResizingAllowed(false);
        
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
        // add manageAdopterLabel to headerPanel
        headerPanel.add(manageAdopterLabel, BorderLayout.CENTER);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        // setting up form using gridbaglayouts
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // (setup left form panel)
        // add adopterIdLabel to leftFormPanel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        leftFormPanel.add(adopterIdLabel, gbc);

        // add adopeterIdField to leftFormPanel
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        leftFormPanel.add(adopterIdField, gbc);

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

        // add ageLabel to leftFormPanel
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        leftFormPanel.add(ageLabel, gbc);

        // add ageField to leftFormPanel
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        leftFormPanel.add(ageField, gbc);

        // (setup right form panel)
        // add contactLabel to rightFormPanel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        rightFormPanel.add(contactLabel, gbc);

        // add contactField to rightFormPanel
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        rightFormPanel.add(contactField, gbc);

        // add addressLabel to rightFormPanel
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        rightFormPanel.add(addressLabel, gbc);

        // add addressField to rightFormPanel
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        rightFormPanel.add(addressField, gbc);

        // add emailLabel to rightFormPanel
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        rightFormPanel.add(emailLabel, gbc);

        // add emialField to rightFormPanel
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        rightFormPanel.add(emailField, gbc);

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

        // (setup adopter list table)
        // add adopterListLabel to top of tablePanel
        tablePanel.add(adopterListLabel, BorderLayout.NORTH);
        // add adopterListTable to center of tablePanel
        tablePanel.add(new JScrollPane(adopterListTable), BorderLayout.CENTER);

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
                AddAdopterDialog addAdopterDialog = new AddAdopterDialog();
                addAdopterDialog.setVisible(true);
            }
        });

        editButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                EditAdopterDialog editAdopterDialog = new EditAdopterDialog();
                editAdopterDialog.setVisible(true);
            }
        });

        adopterListTable.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting() && adopterListTable.getSelectedRow() != -1) {
                    int selectedRow = adopterListTable.getSelectedRow();

                    // get values from each column of selected row and store in string array
                    int columnCount = adopterListTable.getColumnCount();
                    String[] rowData = new String[columnCount];
                    for (int i = 0; i < columnCount; i++) {
                        rowData[i] = adopterListTable.getValueAt(selectedRow, i).toString();
                    }
                    //populate text fields with table's selected row
                    populateTextFields(rowData);
                }
            }
        });
    }
    
    // 
    // gui helper methods
    //
    private void populateTextFields(String[] rowData) {
        adopterIdField.setText(rowData[0]);
        nameField.setText(rowData[1]);
        ageField.setText(rowData[2]);
        contactField.setText(rowData[3]);
        addressField.setText(rowData[4]);
        emailField.setText(rowData[5]);
    }


    private JPanel headerPanel;
    private JLabel manageAdopterLabel;
    private JLabel adopterIdLabel;
    private JTextField adopterIdField;
    private JLabel nameLabel;
    private JTextField nameField;
    private JLabel contactLabel;
    private JTextField contactField;
    private JLabel addressLabel;
    private JTextField addressField;
    private JLabel emailLabel;
    private JTextField emailField;
    private JLabel ageLabel;
    private JTextField ageField;
    private JButton addButton;
    private JButton editButton;
    private JButton removeButton;
    private JLabel adopterListLabel;
    private JTable adopterListTable;
    private JPanel contentPanel;
    private JPanel formPanel;
    private JPanel buttonPanel;
    private JPanel tablePanel;
    private JPanel leftFormPanel;
    private JPanel rightFormPanel;
    private DefaultTableModel tableModel;

}
