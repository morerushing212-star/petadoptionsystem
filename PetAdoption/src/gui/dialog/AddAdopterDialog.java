package gui.dialog;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import manager.AdopterManager;

public class AddAdopterDialog extends JDialog {

    private final AdopterManager adopterManager;

    public AddAdopterDialog(AdopterManager adopterManager) {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        setSize(600, 800);
        setTitle("Add adopter");
        setModal(true);
        setLocationRelativeTo(null);

        this.adopterManager = adopterManager;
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

        // create add adopter label
        addAdopterLabel = new JLabel("Add Adopter");
        addAdopterLabel.setForeground(mainColor);
        addAdopterLabel.setFont(new Font("Arial", Font.BOLD, 26));
        addAdopterLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // create content Panel
        contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setLayout(new GridBagLayout());

        // create centered form panel
        centeredFormPanel = new JPanel();
        centeredFormPanel.setLayout(new GridBagLayout());

        Font formFont = new Font("Arial", Font.PLAIN, 16);
        // create enter name label
        enterNameLabel = new JLabel("Enter name:");
        enterNameLabel.setFont(formFont);

        // create name textfield
        nameField = new JTextField();
        nameField.setFont(formFont);

        // create enter age label
        enterAgeLabel = new JLabel("Enter age:");
        enterAgeLabel.setFont(formFont);

        // create age textfield
        ageField = new JTextField();
        ageField.setFont(formFont);

        // create enter contact label
        enterContactLabel = new JLabel("Enter contact:");
        enterContactLabel.setFont(formFont);

        // create contact textfield
        contactField = new JTextField();
        contactField.setFont(formFont);

        // create enter address label
        enterAddressLabel = new JLabel("Enter address:");
        enterAddressLabel.setFont(formFont);

        // create address textfield
        addressField = new JTextField();
        addressField.setFont(formFont);

        // create enter email label
        enterEmailLabel = new JLabel("Enter email:");
        enterEmailLabel.setFont(formFont);

        // create email textfield
        emailField = new JTextField();
        emailField.setFont(formFont);  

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
        // add addAdopterLabel to headerPanel
        headerPanel.add(addAdopterLabel, BorderLayout.CENTER);
        
        // add headerPanel to top of AddAdopterDialog
        add(headerPanel, BorderLayout.NORTH);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // add enterNameLabel to centeredFormPanel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(enterNameLabel, gbc);

        // add nameField to centeredFormPanel
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredFormPanel.add(nameField, gbc);

        // add enterAgeLabel to centeredPanel
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(enterAgeLabel, gbc);

        // add ageField to centeredFormPanel
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredFormPanel.add(ageField, gbc);

        // add enterContactLabel to centeredFormPanel
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(enterContactLabel, gbc);

        // add contactField to centeredFormPanel
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredFormPanel.add(contactField, gbc);

        // add enterAddressLabel to centeredFormPanel
        gbc.gridx = 0; 
        gbc.gridy = 3;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(enterAddressLabel, gbc);
        
        // add addressField to centeredFormPanel
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredFormPanel.add(addressField, gbc);

        // add enterEmailLabel to centeredFormPanel
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 1;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(enterEmailLabel, gbc);

        // add emailField to centeredFormPanel
        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.gridwidth = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(emailField, gbc);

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
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.weightx = 0.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.NORTH;
        contentPanel.add(centeredFormPanel, gbc);

        // add contentPanel to AddAdopterDialog
        add(contentPanel, BorderLayout.CENTER);
    }

    private void addEventListeners() {
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                nameField.setText("");
                ageField.setText("");
                contactField.setText("");
                addressField.setText("");
                emailField.setText("");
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
                String name = nameField.getText().trim();
                String ageText = ageField.getText().trim();
                String contact = contactField.getText().trim();
                String address = addressField.getText().trim();
                String email = emailField.getText().trim();
                if (!validateFields(name, ageText, contact, email)) {
                    return;
                }

                adopterManager.addAdopter(name, ageText, contact, address, email);
                JOptionPane.showMessageDialog(null, "Successfully added adopter");
                dispose();
            }
        });
    }

    //
    // helper gui methods
    //
    private boolean hasEmptyFields() {
        boolean emptyNameField = nameField.getText().isBlank();
        boolean emptyAgeField = ageField.getText().isBlank();
        boolean emptyContactField = contactField.getText().isBlank();
        boolean emptyAddressField = addressField.getText().isBlank();
        boolean emptyEmailField = emailField.getText().isBlank();

        return emptyNameField ||
               emptyAgeField ||
               emptyContactField ||
               emptyAddressField ||
               emptyEmailField;
    }

    private boolean validateFields(String name, String ageText, String contact, String email) {
        if (!adopterManager.validateAdopterName(name)) {
            displayInvalidAdopterNameMessage();
            return false;
        }

        if (!adopterManager.validateAdopterAge(ageText)) {
            JOptionPane.showMessageDialog(null, "Age must be a at least 18");
            return false;
        }

        if (!adopterManager.validateContact(contact)) {
            JOptionPane.showMessageDialog(null, "Contact number format should be 09XXXXXXXXX");
            return false;
        }

        if (!adopterManager.validateEmail(email)) {
            JOptionPane.showMessageDialog(null, "Enter a valid email address");
            return false;
        }
        return true;
    }

    private void displayInvalidAdopterNameMessage() {
        JOptionPane.showMessageDialog(null,
            "Adopter name should have:\n" +
            " - no numbers\n" +
            " - no special characters\n" +
            " - start and end with letters\n" +
            " - between 2 and 20 characters"
        );
    }

    private JPanel headerPanel;
    private JLabel addAdopterLabel;
    private JPanel contentPanel;
    private JPanel centeredFormPanel;
    private JLabel enterNameLabel;
    private JTextField nameField;
    private JLabel enterAgeLabel;
    private JTextField ageField;
    private JLabel enterContactLabel;
    private JTextField contactField;
    private JLabel enterAddressLabel;
    private JTextField addressField;
    private JLabel enterEmailLabel;
    private JTextField emailField;
    private JPanel buttonPanel;
    private JButton clearButton;
    private JButton addButton;
    private JButton cancelButton;
}
