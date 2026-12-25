package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RegisterDialog extends JDialog {

    //global gui components
    private JTextField createUsernameField;
    private JPasswordField createPasswordField;
    private JPasswordField confirmPasswordField;
    private JToggleButton createPasswordToggleButton;
    private JToggleButton confirmPasswordToggleButton;

    public RegisterDialog (JFrame parent, String title, boolean modal) {
        setBackground(Color.WHITE);
        setTitle(title);    
        setSize(600, 800);
        setModal(modal);
        setLocationRelativeTo(parent);
        Color mainColor = new Color(15, 82, 186);

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(mainColor);
        headerPanel.setPreferredSize(new Dimension(0, 80)); 

        JLabel registerLabel = new JLabel("Register");
        registerLabel.setFont(new Font("Arial", Font.BOLD, 24));
        registerLabel.setForeground(Color.WHITE);
        registerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(registerLabel);

        add(headerPanel, BorderLayout.NORTH);

        // 
        // register form content and centered container panel
        //
        Font formFont = new Font("Arial", Font.PLAIN, 18);
        
        JPanel registerContentPanel = new JPanel();
        registerContentPanel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        JPanel centeredRegisterFormPanel = new JPanel();
        centeredRegisterFormPanel.setLayout(new GridBagLayout());
        gbc.weightx = 0.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.NORTH;
        registerContentPanel.add(centeredRegisterFormPanel, gbc);

        //
        // create and add register form labels and fields
        //
        gbc.insets = new Insets(50, 10, 10, 10); // add top padding

        JLabel createUsernameLabel = new JLabel("Create username:");
        createUsernameLabel.setFont(formFont);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_START;
        centeredRegisterFormPanel.add(createUsernameLabel, gbc);

        gbc.insets = new Insets(10, 10, 10, 10); // reset padding

        createUsernameField = new JTextField(25);
        createUsernameField.setFont(formFont);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.fill  = GridBagConstraints.HORIZONTAL;
        centeredRegisterFormPanel.add(createUsernameField, gbc);

        JLabel createPasswordLabel = new JLabel("Create password:");
        createPasswordLabel.setFont(formFont);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_START;
        centeredRegisterFormPanel.add(createPasswordLabel, gbc);

        createPasswordField = new JPasswordField(15);
        createPasswordField.setFont(formFont);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;
        centeredRegisterFormPanel.add(createPasswordField, gbc);

        createPasswordToggleButton = new JToggleButton("Show");
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        centeredRegisterFormPanel.add(createPasswordToggleButton, gbc);

        JLabel confirmPasswordLabel = new JLabel("Confirm password:");
        confirmPasswordLabel.setFont(formFont);
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.gridheight = 1;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_START;
        centeredRegisterFormPanel.add(confirmPasswordLabel, gbc);

        // add one all below

        confirmPasswordField = new JPasswordField(15);
        confirmPasswordField.setFont(formFont);
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;
        centeredRegisterFormPanel.add(confirmPasswordField, gbc);

        confirmPasswordToggleButton = new JToggleButton("Show");
        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        centeredRegisterFormPanel.add(confirmPasswordToggleButton, gbc);

        JLabel contactLabel = new JLabel("Contact:");
        contactLabel.setFont(formFont);
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_START;
        centeredRegisterFormPanel.add(contactLabel, gbc);

        JTextField contactField = new JTextField();
        contactField.setFont(formFont);
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredRegisterFormPanel.add(contactField, gbc);

        JButton registerButton = new JButton("Register");
        registerButton.setFont(formFont);
        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 2;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredRegisterFormPanel.add(registerButton, gbc);

        JLabel haveAnAccountLabel = new JLabel("Have an account?");
        haveAnAccountLabel.setFont(formFont);
        gbc.insets = new Insets(100, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 9;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.EAST;
        centeredRegisterFormPanel.add(haveAnAccountLabel, gbc);

        JButton loginNowButton = new JButton("Login Now");
        loginNowButton.setFont(formFont);
        gbc.insets = new Insets(100, 10, 10, 10);
        gbc.gridx = 1;
        gbc.gridy = 9;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.WEST;
        centeredRegisterFormPanel.add(loginNowButton, gbc);

        add(registerContentPanel, BorderLayout.CENTER);

        //
        // add listeners
        //  
        loginNowButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        createPasswordToggleButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (createPasswordToggleButton.isSelected()) {
                    showCreatePasswordField();
                } else {
                    hideCreatePasswordField();
                }
            }
        });

        confirmPasswordToggleButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (confirmPasswordToggleButton.isSelected()) {
                    showConfirmPasswordField();
                } else {
                    hideConfirmPasswordField();
                }
            }
        });

        JButton backButton = new JButton("Back");
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        
    }

    //
    // gui helper methods
    //
    private void showCreatePasswordField() {
        createPasswordField.setEchoChar((char) 0);
        createPasswordToggleButton.setText("Hide");
    }

    private void hideCreatePasswordField() {
        createPasswordField.setEchoChar('•');
        createPasswordToggleButton.setText("Show");
    }

    private void showConfirmPasswordField() {
        confirmPasswordField.setEchoChar((char) 0);
        confirmPasswordToggleButton.setText("Hide");
    }

    private void hideConfirmPasswordField() {
        confirmPasswordField.setEchoChar('•');
        confirmPasswordToggleButton.setText("Show");
    }

    //
    // business logic methods
    //
    private boolean hasEmptyFields() {
        return false;
    }

 
}