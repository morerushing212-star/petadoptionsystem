package gui.dialog;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import manager.*;

public class EditStaffDialog extends JDialog {
    
    private UserManager userManager;

    public EditStaffDialog(UserManager userManager, String userId, String username, String contact) {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        setSize(600, 800);
        setTitle("Edit staff");
        setModal(true);
        setLocationRelativeTo(null);

        createComponents();
        setupLayout();
        addEventListeners();

        this.userManager = userManager;
        this.userId = userId;

        // dispay selected staff's data
        usernameField.setText(username);
        contactField.setText(contact);

        // store original data
        originalUsername = username;
        originalContact = contact;
    }

    public void createComponents() {
        // create header panel
        Color mainColor = new Color(15, 82, 186);
        headerPanel = new JPanel();
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(30, 10, 30, 10));

        // create edit staff label
        editStaffLabel = new JLabel("Edit Staff");
        editStaffLabel.setForeground(mainColor);
        editStaffLabel.setFont(new Font("Arial", Font.BOLD, 26));
        editStaffLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // create content panel
        contentPanel = new JPanel();
        contentPanel.setLayout(new GridBagLayout());

        // create centered form panel
        centeredFormPanel = new JPanel();
        centeredFormPanel.setLayout(new GridBagLayout());

        Font formFont = new Font("Arail", Font.PLAIN, 16);
        // create edit username label
        editNameLabel = new JLabel("Edit username:");
        editNameLabel.setFont(formFont);

        // create username textfield
        usernameField = new JTextField();
        usernameField.setFont(formFont);

        // create edit contact label
        editContactLabel = new JLabel("Edit contact:");
        editContactLabel.setFont(formFont);

        // create contact textfield
        contactField = new JTextField();
        contactField.setFont(formFont);

        // create buttons panel
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 30));

        // create reset button
        resetButton = new JButton("RESET");
        resetButton.setFont(formFont);
        resetButton.setBackground(mainColor);
        resetButton.setForeground(Color.WHITE);

        // create confirm button
        confirmButton = new JButton("CONFIRM");
        confirmButton.setFont(formFont);
        confirmButton.setBackground(mainColor);
        confirmButton.setForeground(Color.WHITE);

        // create cancel button
        cancelButton = new JButton("CANCEL");
        cancelButton.setFont(formFont);
        cancelButton.setBackground(new Color(209, 66, 27));
        cancelButton.setForeground(Color.WHITE);
    }

    public void setupLayout() {
        // add editStaffLabel to headerPanel
        headerPanel.add(editStaffLabel, BorderLayout.CENTER);

        // add headerPanel to EditStaffDialog
        add(headerPanel, BorderLayout.NORTH);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // add editNameLabel to centeredFormPanel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(editNameLabel, gbc);

        // add usernameField to centeredFormPanel
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredFormPanel.add(usernameField, gbc);

        // add editContactLabel to centeredFormPanel
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(editContactLabel, gbc);

        // add contactField to centeredFormPanel
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredFormPanel.add(contactField, gbc);

        // add buttons to buttonPanel
        buttonPanel.add(resetButton);
        buttonPanel.add(confirmButton);
        buttonPanel.add(cancelButton);

        // add buttonPanel to centeredFormPanel
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredFormPanel.add(buttonPanel, gbc);

        // add centeredFormPanel to contentPanel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.NORTH;
        contentPanel.add(centeredFormPanel, gbc);

        // add contentPanel to EditStaffDialog
        add(contentPanel, BorderLayout.CENTER);
    }

    public void addEventListeners() {
        resetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                usernameField.setText(originalUsername);
                contactField.setText(originalContact);
            }
        });

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        confirmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (hasEmptyFields()) {
                    JOptionPane.showMessageDialog(null, "Do not leave empty fields.");
                    return;
                }

                String newUsername = usernameField.getText().trim();
                String newContact = contactField.getText().trim();

                if (!validateFields(newUsername, newContact)) {
                    return;
                }

                boolean updated = userManager.updateUser(userId, newUsername, newContact);

                if (updated) {
                    JOptionPane.showMessageDialog(null, "Staff updated successfully.");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(null, "Failed to update staff.");
                }
            }
        });
    }

    //
    // gui helper methods
    //

    private boolean hasEmptyFields() {
        boolean emptyUsernameField = usernameField.getText().isBlank();
        boolean emptyContactField = contactField.getText().isBlank();

        return emptyUsernameField || emptyContactField;
    }

    private boolean validateFields(String username, String contact) {
        if (!userManager.validateUsername(username)) {
            displayInvalidUsernameMessage();
            return false;
        }
        
        if (!username.equals(originalUsername) && userManager.isUsernameTaken(username)) {
            JOptionPane.showMessageDialog(null, "This username is already taken.");
            return false;
        }

        if (!userManager.validateContact(contact)) {
            JOptionPane.showMessageDialog(null, "Contact number format should be 09XXXXXXXXX.");
            return false;
        }

        return true;
    }

    private void displayInvalidUsernameMessage() {
        JOptionPane.showMessageDialog(null,
            "Your username should:\n" +
            " - start with a letter\n" +
            " - have no special characters\n" +
            " - have spaces only in the middle\n" +
            " - be between 3 and 20 characters long"
        );
    }

    private JPanel headerPanel;
    private JLabel editStaffLabel;
    private JPanel contentPanel;
    private JPanel centeredFormPanel;
    private JLabel editNameLabel;
    private JTextField usernameField;
    private JLabel editContactLabel;
    private JTextField contactField;
    private JPanel buttonPanel;
    private JButton resetButton;
    private JButton confirmButton;
    private JButton cancelButton;
    private String originalUsername;
    private String originalContact;
    private String userId;
}
