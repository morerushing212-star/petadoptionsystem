package gui.panel;

import javax.swing.*;
import javax.swing.event.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

import model.*;
import manager.*;
import java.util.*;
import gui.dialog.*;


public class ManageStaffPanel extends JPanel {

    private final UserManager userManager = new UserManager();
    
    public ManageStaffPanel() {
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

        // create manage staff label
        manageStaffLabel = new JLabel("Manage Staff");
        manageStaffLabel.setFont(new Font("Arial", Font.BOLD, 26));
        manageStaffLabel.setForeground(new Color(15, 82, 186));
        manageStaffLabel.setHorizontalAlignment(SwingConstants.CENTER);

        Font fieldLabelFont = new Font("Arial", Font.PLAIN, 18);

        // create name label
        nameLabel = new JLabel("Name:");
        nameLabel.setFont(fieldLabelFont);

        // create name textfield
        nameField = new JTextField();
        nameField.setEditable(false);

        // create contact label
        contactLabel = new JLabel("Contact:");
        contactLabel.setFont(fieldLabelFont);

        // create contact textfield
        contactField = new JTextField();
        contactField.setEditable(false);

        // (buttons)
        // create staff request button
        Font buttonFont = new Font("Arial", Font.PLAIN, 18);
        staffRequestButton = new JButton("Staff Request");
        staffRequestButton.setBackground(new Color(15, 82, 186));
        staffRequestButton.setForeground(Color.WHITE);
        staffRequestButton.setFont(buttonFont);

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

        // create staff list label
        staffListLabel = new JLabel("Staff List:");
        
        // create staff list table
        String[] columnNames = {
            "Name:", "Contact:"
        };

        tableModel = new DefaultTableModel(null, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        staffListTable = new JTable(tableModel);
        staffListTable.getTableHeader().setReorderingAllowed(false);
        staffListTable.getTableHeader().setResizingAllowed(false);

        // display staff to table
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
    }

    private void setupLayout() {
        // setup the header
        headerPanel.add(manageStaffLabel, BorderLayout.CENTER);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        // setting up form using gridbaglayouts
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // add nameLabel to formPanel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        formPanel.add(nameLabel, gbc);

        // add nameField to formPanel
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(nameField, gbc);

        // add contactLabel to formPanel
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        formPanel.add(contactLabel, gbc);

        // add contactField to formPanel
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(contactField, gbc);

        // add buttons to buttonPanel
        buttonPanel.add(staffRequestButton);
        buttonPanel.add(editButton);
        buttonPanel.add(removeButton);

        // add staff list label and table to tablePanel
        tablePanel.add(staffListLabel, BorderLayout.NORTH);
        tablePanel.add(new JScrollPane(staffListTable), BorderLayout.CENTER);

        // assemble smaller panels to contentPanel
        contentPanel.add(formPanel, BorderLayout.NORTH);
        contentPanel.add(buttonPanel, BorderLayout.CENTER);
        contentPanel.add(tablePanel, BorderLayout.SOUTH);

        // add header and content panels to main panel
        add(headerPanel, BorderLayout.NORTH);
        add(contentPanel, BorderLayout.CENTER);
    }

     private void addEventListeners() {
        staffRequestButton.addActionListener(new ActionListener() {   // 👈 your new block
            @Override
            public void actionPerformed(ActionEvent e) {
                StaffRequestDialog staffRequestDialog = new StaffRequestDialog(userManager);
                staffRequestDialog.setVisible(true);
                refreshTable(); // show newly approved staff
            }
        });

        editButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                EditAdopterDialog editAdopterDialog = new EditAdopterDialog();
                editAdopterDialog.setVisible(true);
                refreshTable(); // refresh table after editing
            }
        });

        staffListTable.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting() && staffListTable.getSelectedRow() != -1) {
                    int selectedRow = staffListTable.getSelectedRow();

                    // show selected row in textfields
                    nameField.setText(staffListTable.getValueAt(selectedRow, 0).toString());
                    contactField.setText(staffListTable.getValueAt(selectedRow, 1).toString());
                }
            }
        });
    }

    //
    // gui helper methods
    //
    private void refreshTable() {
        tableModel.setRowCount(0); // clear table

        // get users from userManager
        ArrayList<User> users = userManager.getUsers();

        for (int i = 0; i < users.size(); i++) {
            // only staff, skip admins
            if (users.get(i).getRole() == Role.STAFF) {
                String name = users.get(i).getUsername();
                String contact = users.get(i).getContact();

                // add to jtable row
                tableModel.addRow(new Object[] {name, contact});
            }
        }
    }

    private JPanel headerPanel;
    private JLabel manageStaffLabel;
    private JLabel nameLabel;
    private JTextField nameField;
    private JLabel contactLabel;
    private JTextField contactField;
    private JButton staffRequestButton;
    private JButton editButton;
    private JButton removeButton;
    private JLabel staffListLabel;
    private JTable staffListTable;
    private JPanel contentPanel;
    private JPanel formPanel;
    private JPanel buttonPanel;
    private JPanel tablePanel;
    private DefaultTableModel tableModel;

}