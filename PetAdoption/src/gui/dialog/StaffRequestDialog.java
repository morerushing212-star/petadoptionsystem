package gui.dialog;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.*;
import java.util.ArrayList;
import manager.UserManager;
import model.StaffRequest;

public class StaffRequestDialog extends JDialog {
    
        private final UserManager userManager;

    public StaffRequestDialog(UserManager userManager) {
        this.userManager = userManager;

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        setSize(600, 800);
        setTitle("Staff Registration Requests");
        setModal(true);
        setLocationRelativeTo(null);

        createComponents();
        setupLayout();
        addActionListeners();
        refreshTable(); // display requests to table
    }


    public void createComponents() {
        // create header panel
        Color mainColor = new Color(15, 82, 186);
        headerPanel = new JPanel();
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(30, 10, 30, 10));

        // create staff request label
        staffRequestLabel = new JLabel("Staff Requests");
        staffRequestLabel.setFont(new Font("Arial", Font.BOLD, 26));
        staffRequestLabel.setHorizontalAlignment(SwingConstants.CENTER);
        staffRequestLabel.setForeground(mainColor);

        // create content panel
        contentPanel = new JPanel();
        contentPanel.setLayout(new GridBagLayout());

        // create centered form panel
        centeredFormPanel = new JPanel();
        centeredFormPanel.setLayout(new GridBagLayout());

        Font formFont = new Font("Arial", Font.PLAIN, 16);
        // create username label
        usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(formFont);

        // create username display field
        usernameField = new JTextField(25);
        usernameField.setFont(formFont);
        usernameField.setEditable(false);

        // create contact label
        contactLabel = new JLabel("Contact:");
        contactLabel.setFont(formFont);

        // create contact display field
        contactField = new JTextField(25);
        contactField.setFont(formFont);
        contactField.setEditable(false);

        // create buttons panel
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 10));

        // create buttons
        // create approve button
        approveButton = new JButton("Approve");
        approveButton.setFont(formFont);
        approveButton.setBackground(mainColor);
        approveButton.setForeground(Color.WHITE);

        // create reject button
        rejectButton = new JButton("Reject");
        rejectButton.setFont(formFont);
        rejectButton.setBackground(mainColor);
        rejectButton.setForeground(Color.WHITE);

        // create table panel
        tablePanel = new JPanel();
        tablePanel.setLayout(new BorderLayout());

        // create pending registration request label
        pendingRegistrationRequestLabel = new JLabel("Pending Registration Request");
        pendingRegistrationRequestLabel.setFont(new Font("Arial", Font.PLAIN, 12));

        // create pending registration request table
        String[] columnNames = {"Username:", "Contact:"};
        tableModel = new DefaultTableModel(null, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        pendingRegistrationRequestTable = new JTable(tableModel);
        pendingRegistrationRequestTable.getTableHeader().setReorderingAllowed(false);
        pendingRegistrationRequestTable.getTableHeader().setResizingAllowed(false);

    }

    public void setupLayout() {
        // add staffRequestsLabel to headerPanel
        headerPanel.add(staffRequestLabel, BorderLayout.CENTER);

        // add headerPanel to top of StaffRequestDialog
        add(headerPanel, BorderLayout.NORTH);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // add usernameLabel to centeredFormPanel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(usernameLabel, gbc);

        // add usernameField to centeredFormPanel
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredFormPanel.add(usernameField, gbc);

        // add contactLabel to centeredFormPanel
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(contactLabel, gbc);

        // add contactField to centeredFormPanel
        gbc.gridx = 1; 
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredFormPanel.add(contactField, gbc);

        // add buttons to button panel
        buttonPanel.add(approveButton);
        buttonPanel.add(rejectButton);

        // add pendingRegistrationRequestLabel to tablePanel
        tablePanel.add(pendingRegistrationRequestLabel, BorderLayout.NORTH);
        // add pendingRegistrationRequestTable to tablePanel
        tablePanel.add(new JScrollPane(pendingRegistrationRequestTable), BorderLayout.CENTER);

        // add buttonPanel to centeredFormPanel
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.weighty = 0.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredFormPanel.add(buttonPanel, gbc);

        // add centeredFormPanel to contentPanel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        gbc.weighty = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.NORTH;
        contentPanel.add(centeredFormPanel, gbc);

        // add tablePanel to contentPanel
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        contentPanel.add(tablePanel, gbc);

        // add contentPanel to StaffRequestDialog
        add(contentPanel, BorderLayout.CENTER);
    }

       public void addActionListeners() {
        // show selected row in textfields
        pendingRegistrationRequestTable.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                int selectedRow = pendingRegistrationRequestTable.getSelectedRow();

                if (selectedRow != -1) {
                    usernameField.setText(tableModel.getValueAt(selectedRow, 0).toString());
                    contactField.setText(tableModel.getValueAt(selectedRow, 1).toString());
                }
            }
        });

        approveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = pendingRegistrationRequestTable.getSelectedRow();

                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(null, "Please select a request first.");
                    return;
                }

                if (userManager.approveRequest(selectedRow)) {
                    JOptionPane.showMessageDialog(null, "Request approved");
                    refreshTable();
                } else {
                    JOptionPane.showMessageDialog(null, "Failed to approve request.");
                }
            }
        });

        rejectButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = pendingRegistrationRequestTable.getSelectedRow();

                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(null, "Please select a request first.");
                    return;
                }

                if (userManager.rejectRequest(selectedRow)) {
                    JOptionPane.showMessageDialog(null, "Request rejected");
                    refreshTable();
                } else {
                    JOptionPane.showMessageDialog(null, "Failed to reject request.");
                }
            }
        });
    }

    //
    // gui helper methods
    //
    private void refreshTable() {
        tableModel.setRowCount(0); // clear table
        usernameField.setText("");
        contactField.setText("");

        ArrayList<StaffRequest> requests = userManager.getStaffRequests();

        for (int i = 0; i < requests.size(); i++) {
            String username = requests.get(i).getUsername();
            String contact = requests.get(i).getContact();
            tableModel.addRow(new Object[] {username, contact});
        }
    }

    private JPanel headerPanel;
    private JLabel staffRequestLabel;
    private JPanel contentPanel;
    private JPanel centeredFormPanel;
    private JLabel usernameLabel;
    private JTextField usernameField;
    private JLabel contactLabel;
    private JTextField contactField;
    private JPanel buttonPanel;
    private JButton approveButton;
    private JButton rejectButton;
    private JPanel tablePanel;
    private JLabel pendingRegistrationRequestLabel;
    private JTable pendingRegistrationRequestTable;
    private DefaultTableModel tableModel;

}