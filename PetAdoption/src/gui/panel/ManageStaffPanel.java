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

    private UserManager userManager;
    
    public ManageStaffPanel(UserManager userManager) {
        setBackground(Color.WHITE);
        setLayout(new BorderLayout());

        this.userManager = userManager;

        createComponents();
        setupLayout();
        addEventListeners();
    }

    private void createComponents() {
        Color mainColor = new Color(15, 82, 186);
        // create header panel
        headerPanel = new JPanel();
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setOpaque(false);

        // create manage staff label
        manageStaffLabel = new JLabel("Manage Staff");
        manageStaffLabel.setFont(new Font("Arial", Font.BOLD, 26));
        manageStaffLabel.setForeground(mainColor);
        manageStaffLabel.setHorizontalAlignment(SwingConstants.CENTER);

        Font fieldLabelFont = new Font("Arial", Font.PLAIN, 18);

        // create userId label
        idLabel = new JLabel("User ID:");
        idLabel.setFont(fieldLabelFont);

        // create userId textfield
        userIdField = new JTextField();
        userIdField.setEditable(false);

        // create username label
        nameLabel = new JLabel("Name:");
        nameLabel.setFont(fieldLabelFont);

        // create username textfield
        usernameField = new JTextField();
        usernameField.setEditable(false);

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
        staffRequestButton.setBackground(mainColor);
        staffRequestButton.setForeground(Color.WHITE);
        staffRequestButton.setFont(buttonFont);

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

        // create staff list label
        staffListLabel = new JLabel("Staff List:");
        
        // create staff list table
        String[] columnNames = {
            "userId:", "Name:", "Contact:"
        };

        staffTableModel = new DefaultTableModel(null, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        staffListTable = new JTable(staffTableModel);
        staffListTable.getTableHeader().setReorderingAllowed(false);
        staffListTable.getTableHeader().setResizingAllowed(false);

        // display staff to table
        refreshTable();
        
        // create content panel
        contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout());

        // create info panel
        infoPanel = new JPanel();
        infoPanel.setLayout(new GridBagLayout());
        infoPanel.setBorder(BorderFactory.createEmptyBorder(5, 30, 5, 200));

        // create button panel 
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 40, 15));

        // create table panel
        tablePanel = new JPanel();
        tablePanel.setLayout(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 30));
    }

    private void setupLayout() {
        // setup the header
        headerPanel.add(manageStaffLabel, BorderLayout.CENTER);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        // setting up form using gridbaglayouts
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // add idLabel to infoPanel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        infoPanel.add(idLabel, gbc);

        // add userIdField to infoPanel
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        infoPanel.add(userIdField, gbc);

        // add nameLabel to infoPanel
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        infoPanel.add(nameLabel, gbc);

        // add usernameField to infoPanel
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        infoPanel.add(usernameField, gbc);

        // add contactLabel to infoPanel
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        infoPanel.add(contactLabel, gbc);

        // add contactField to infoPanel
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        infoPanel.add(contactField, gbc);

        // add buttons to buttonPanel
        buttonPanel.add(staffRequestButton);
        buttonPanel.add(editButton);
        buttonPanel.add(removeButton);

        // add staff list label and table to tablePanel
        tablePanel.add(staffListLabel, BorderLayout.NORTH);
        tablePanel.add(new JScrollPane(staffListTable), BorderLayout.CENTER);

        // assemble smaller panels to contentPanel
        contentPanel.add(infoPanel, BorderLayout.NORTH);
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
                int selectedRow = staffListTable.getSelectedRow();

                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(null, "Please select a staff first.");
                    return;
                }

                // get staff details then pass it to edit dialog
                String userId = userIdField.getText().trim();
                String username = usernameField.getText().trim();
                String contact = contactField.getText().trim();

                EditStaffDialog editStaffDialog = new EditStaffDialog(userManager, userId, username, contact);
                editStaffDialog.setVisible(true);
                refreshTable(); // refresh table after editing staff
            }
        });

        removeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = staffListTable.getSelectedRow();

                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(null, "Please select a staff first");
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(
                    null,
                    "Are you sure you want to remove this staff?",
                    "Confirm removal?",
                    JOptionPane.YES_NO_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {
                    String userId = userIdField.getText();

                    boolean removed = userManager.removeUser(userId);

                    if (removed) {
                        JOptionPane.showMessageDialog(null, "Staff removed successfully.");

                        refreshTable();

                        userIdField.setText("");
                        usernameField.setText("");
                        contactField.setText("");
                    } else {
                        JOptionPane.showMessageDialog(null, "Failed to remove staff.");
                    }
                }
            }
        });

        staffListTable.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting() && staffListTable.getSelectedRow() != -1) {
                    int selectedRow = staffListTable.getSelectedRow();

                    // show selected row in textfields
                    userIdField.setText(staffListTable.getValueAt(selectedRow, 0).toString());
                    usernameField.setText(staffListTable.getValueAt(selectedRow, 1).toString());
                    contactField.setText(staffListTable.getValueAt(selectedRow, 2).toString());
                }
            }
        });
    }

    //
    // gui helper methods
    //
    private void refreshTable() {
        staffTableModel.setRowCount(0); // clear table

        // get users from userManager
        ArrayList<User> users = userManager.getUsers();

        for (int i = 0; i < users.size(); i++) {
            // only staff, skip admins
            if (users.get(i).getRole() == Role.STAFF) {
                String userId = users.get(i).getId();
                String username = users.get(i).getUsername();
                String contact = users.get(i).getContact();

                // add to jtable row
                staffTableModel.addRow(new Object[] {userId, username, contact});
            }
        }
    }

    private JPanel headerPanel;
    private JLabel manageStaffLabel;
    private JLabel idLabel;
    private JTextField userIdField;
    private JLabel nameLabel;
    private JTextField usernameField;
    private JLabel contactLabel;
    private JTextField contactField;
    private JButton staffRequestButton;
    private JButton editButton;
    private JButton removeButton;
    private JLabel staffListLabel;
    private JTable staffListTable;
    private JPanel contentPanel;
    private JPanel infoPanel;
    private JPanel buttonPanel;
    private JPanel tablePanel;
    private DefaultTableModel staffTableModel;

}