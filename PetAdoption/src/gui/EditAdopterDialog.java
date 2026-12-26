package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class EditAdopterDialog extends JDialog {
    public EditAdopterDialog() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        setSize(600, 800);
        setTitle("Add adopter");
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

        // create edit adopter label
        addAdopterLabel = new JLabel("Edit Adopter");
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
        editNameLabel = new JLabel("Enter name:");
        editNameLabel.setFont(formFont);

        // create name textfield
        nameField = new JTextField();
        nameField.setFont(formFont);

        // create edit age label
        editAgeLabel = new JLabel("Edit age:");
        editAgeLabel.setFont(formFont);

        // create age textfield
        ageField = new JTextField();
        ageField.setFont(formFont);

        // create edit contact label
        editContactLabel = new JLabel("Edit contact:");
        editContactLabel.setFont(formFont);

        // create contact textfield
        contactField = new JTextField();
        contactField.setFont(formFont);

        // create edit address label
        editAddressLabel = new JLabel("Edit address:");
        editAddressLabel.setFont(formFont);

        // create address textfield
        addressField = new JTextField();
        addressField.setFont(formFont);

        // create edit email label
        editEmailLabel = new JLabel("Edit email:");
        editEmailLabel.setFont(formFont);

        // create email textfield
        emailField = new JTextField();
        emailField.setFont(formFont);  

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
        // add addAdopterLabel to headerPanel
        headerPanel.add(addAdopterLabel, BorderLayout.CENTER);
        
        // add headerPanel to top of AddAdopterDialog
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

        // add nameField to centeredFormPanel
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredFormPanel.add(nameField, gbc);

        // add editAgeLabel to centeredPanel
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(editAgeLabel, gbc);

        // add ageField to centeredFormPanel
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredFormPanel.add(ageField, gbc);

        // add editContactLabel to centeredFormPanel
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(editContactLabel, gbc);

        // add contactField to centeredFormPanel
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredFormPanel.add(contactField, gbc);

        // add editAddressLabel to centeredFormPanel
        gbc.gridx = 0; 
        gbc.gridy = 3;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(editAddressLabel, gbc);
        
        // add addressField to centeredFormPanel
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredFormPanel.add(addressField, gbc);

        // add editEmailLabel to centeredFormPanel
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 1;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(editEmailLabel, gbc);

        // add emailField to centeredFormPanel
        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.gridwidth = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(emailField, gbc);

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

        // add contentPanel to AddAdopterDialog
        add(contentPanel, BorderLayout.CENTER);
    }

    private void addEventListeners() {
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();     
            }
        });
    }

    private JPanel headerPanel;
    private JLabel addAdopterLabel;
    private JPanel contentPanel;
    private JPanel centeredFormPanel;
    private JLabel editNameLabel;
    private JTextField nameField;
    private JLabel editAgeLabel;
    private JTextField ageField;
    private JLabel editContactLabel;
    private JTextField contactField;
    private JLabel editAddressLabel;
    private JTextField addressField;
    private JLabel editEmailLabel;
    private JTextField emailField;
    private JPanel buttonPanel;
    private JButton resetButton;
    private JButton confirmButton;
    private JButton cancelButton;
}
