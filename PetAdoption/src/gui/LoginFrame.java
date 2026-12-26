package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {

    public LoginFrame() {
        setTitle("Login Form");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 800);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        
        createComponents();
        setupLayout();
        addEventListeners();
    }

    private void createComponents() {
        // create login header panel
        headerPanel = new JPanel(new BorderLayout());
        Color mainColor = new Color(15, 82, 186);
        headerPanel.setBackground(mainColor);
        headerPanel.setPreferredSize(new Dimension(0, 80));

        // create login label for header
        loginLabel = new JLabel("Login");
        loginLabel.setFont(new Font("Arial", Font.BOLD, 24));
        loginLabel.setForeground(Color.WHITE);
        loginLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // create content panel for login
        Font formFont = new Font("Arial", Font.PLAIN, 18);
        contentPanel = new JPanel();
        contentPanel.setLayout(new GridBagLayout());

        // create a panel that is centered in the content panel and contains login form components
        centeredLoginFormPanel = new JPanel();
        centeredLoginFormPanel.setLayout(new GridBagLayout());

        // create login form components (labels and fields)
        // create username label
        usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(formFont);

        // create username textfield
        usernameField = new JTextField(25);
        usernameField.setFont(formFont);

        // create password label
        passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(formFont);

        // create password textfield
        passwordField = new JPasswordField(15);
        passwordField.setFont(formFont);

        // create password toggle button
        passwordToggleButton = new JToggleButton("Show");

        // create login button
        loginButton = new JButton("Login");
        loginButton.setFont(formFont);

        // create no account label
        noAccountLabel = new JLabel("No Account?");
        noAccountLabel.setFont(formFont);
        
        // create register now button
        registerNowButton = new JButton("Register Now");
        registerNowButton.setFont(formFont);
    }

    private void setupLayout() {
        // add login label to header panel
        headerPanel.add(loginLabel);

        // add header panel to login frame
        add(headerPanel, BorderLayout.NORTH);

        GridBagConstraints gbc = new GridBagConstraints();

        // add centered login form panel to login content panel
        gbc.weightx = 0.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.NONE; 
        gbc.anchor = GridBagConstraints.NORTH;
        contentPanel.add(centeredLoginFormPanel, gbc);

        gbc.insets = new Insets(50, 10, 10, 10); // add top padding

        // add username label to centered login from panel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_START;
        centeredLoginFormPanel.add(usernameLabel, gbc);

        gbc.insets = new Insets(10, 10, 10, 10); // reset padding

        // add username textfield to centered login form panel
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredLoginFormPanel.add(usernameField, gbc);

        // add password label to centered login form panel
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_START;
        centeredLoginFormPanel.add(passwordLabel, gbc);

        // add password textfield to centered login form panel
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredLoginFormPanel.add(passwordField, gbc);

        // add password toggle button to centered login form panel
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        centeredLoginFormPanel.add(passwordToggleButton, gbc);

        // add login button to centered login form panel
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.gridheight = 1;     
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredLoginFormPanel.add(loginButton, gbc);

        // add no account label to centered login form panel
        gbc.insets = new Insets(100, 10, 10, 10); // increase top inset to place it further down
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        centeredLoginFormPanel.add(noAccountLabel, gbc);

        // add register now button to centered login form panel
        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.WEST;
        centeredLoginFormPanel.add(registerNowButton, gbc);

        // add login content panel to login frame
        add(contentPanel, BorderLayout.CENTER);

    }

    private void addEventListeners() {
        passwordToggleButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (passwordToggleButton.isSelected()) {
                    showPasswordField();
                } else {
                    hidePasswordField();
                }
            }
        });

        registerNowButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showRegisterDialog(thisFrame);
            }
        });
    }

    //
    // gui helper methods
    //  
    private void showRegisterDialog(JFrame parentFrame) {
        RegisterDialog registerDialog = new RegisterDialog(parentFrame, "Register Form", true);
        registerDialog.setVisible(true);
    }

    private void showPasswordField() {
        passwordField.setEchoChar((char) 0);
        passwordToggleButton.setText("Hide");
    }

    private void hidePasswordField() {
        passwordField.setEchoChar('•');
        passwordToggleButton.setText("Show");
    }


    //
    // business logic methods
    //
    private boolean hasEmptyFields() {
        return false;
    }

    // global gui components
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JToggleButton passwordToggleButton;
    private JButton loginButton;
    private JPanel headerPanel;
    private JLabel loginLabel;
    private JPanel contentPanel;
    private JPanel centeredLoginFormPanel;
    private JLabel usernameLabel;
    private JLabel passwordLabel;
    private JLabel noAccountLabel;
    private JButton registerNowButton;
    private JFrame thisFrame = this;
}