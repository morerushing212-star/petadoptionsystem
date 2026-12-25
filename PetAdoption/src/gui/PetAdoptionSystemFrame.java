package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.net.ssl.X509ExtendedTrustManager;

public class PetAdoptionSystemFrame extends JFrame {
     
    // panels for cardlayout
    private DashboardPanel dashboardPanel = new DashboardPanel();


    public PetAdoptionSystemFrame() {
        setTitle("Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        setSize(1200, 700);
        setLocationRelativeTo(null);   

        createComponents(); // initialize ang components
        setupLayout(); // ipang plastar ang mga componets
        addEventListeners();
    }

    private void createComponents() {
        //
        // create side panel
        //
        sidePanel = new JPanel();
        sidePanel.setLayout(new BorderLayout());
        Color mainColor = new Color(15, 82, 186);
        sidePanel.setBackground(mainColor);
        sidePanel.setPreferredSize(new Dimension(300, 0));

        //
        // create side panel components
        //

        // create pet adoption program label
        petAdoptionLabel = new JLabel("Pet Adoption Program");
        petAdoptionLabel.setForeground(Color.WHITE);
        petAdoptionLabel.setHorizontalAlignment(SwingConstants.CENTER);
        petAdoptionLabel.setFont(new Font("Arial", Font.BOLD, 21));
        petAdoptionLabel.setPreferredSize(new Dimension(0, 120  ));

        // create side button content panel
        sideButtonContentPanel = new JPanel();
        sideButtonContentPanel.setLayout(new GridBagLayout());
        sideButtonContentPanel.setOpaque(false);

        // create sidebutton container panel
        sideButtonsContainerPanel = new JPanel();
        sideButtonsContainerPanel.setLayout(new GridBagLayout());
        sideButtonsContainerPanel.setOpaque(false);

        Font sideButtonFont = new Font("Arial", Font.BOLD, 14);

        // create dashboard side button
        dashboardButton = new JButton("Dashboard");
        dashboardButton.setHorizontalAlignment(SwingConstants.LEFT);
        dashboardButton.setFont(sideButtonFont);
        dashboardButton.setFocusPainted(false);

        // create adopters side button
        adoptersButton = new JButton("Adopters");   
        adoptersButton.setHorizontalAlignment(SwingConstants.LEFT);
        adoptersButton.setFont(sideButtonFont);
        adoptersButton.setFocusPainted(false);

        // create pets side button
        petsButton = new JButton("Pets");
        petsButton.setHorizontalAlignment(SwingConstants.LEFT);
        petsButton.setFont(sideButtonFont);
        petsButton.setFocusPainted(false);

        // create adoptions side button
        adoptionsButton = new JButton("Adoptions");
        adoptionsButton.setHorizontalAlignment(SwingConstants.LEFT);
        adoptionsButton.setFont(sideButtonFont);
        adoptionsButton.setFocusPainted(false);

        // create logout side button
        logoutButton = new JButton("Logout");
        logoutButton.setHorizontalAlignment(SwingConstants.LEFT);
        logoutButton.setFont(sideButtonFont);
        logoutButton.setFocusPainted(false);

        //
        // main content panel (uses cardlayout)
        //

        // create content panel
        contentPanel = new JPanel();
        cardLayout = new CardLayout();
        contentPanel.setLayout(cardLayout);
    }

    private void setupLayout() {
        //
        // setup side panel with gridbaglayout
        //
        sidePanel.add(petAdoptionLabel, BorderLayout.NORTH);
        sidePanel.add(sideButtonContentPanel, BorderLayout.CENTER);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 0, 5, 0);

        // add side button content panel (sudlanan para sa side button container)
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTH;
        sideButtonContentPanel.add(sideButtonsContainerPanel, gbc);

        // add dashboard side button
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        sideButtonsContainerPanel.add(dashboardButton, gbc);

        // add adopters side button
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        sideButtonsContainerPanel.add(adoptersButton, gbc);

        // add pets side button
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        sideButtonsContainerPanel.add(petsButton, gbc);

        // add adoptions side button
        gbc.gridx = 0; 
        gbc.gridy = 3;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        sideButtonsContainerPanel.add(adoptionsButton, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        sideButtonsContainerPanel.add(logoutButton, gbc);

        // add side panel to frame
        add(sidePanel, BorderLayout.WEST);

        // add content panel to frame
        add(contentPanel, BorderLayout.CENTER);

        //
        // CardLayout Panels
        //
        
        // add dashboard panel to content panel cardlayout
        contentPanel.add(dashboardPanel, "dashboard");

    }

    private void addEventListeners() {
        // create focus listener for side buttons
        FocusListener sideButtonFocusListener = new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                // hightlight when focused
                JButton sideButton = (JButton)e.getComponent();
                sideButton.setBackground(new Color(255, 102, 149));
            }

            @Override
            public void focusLost(FocusEvent e) {
                // returns to orignal color
                JButton sideButton = (JButton)e.getComponent();
                sideButton.setBackground(UIManager.getColor("Button.background"));
            }

        };

        // add side button focus listener to side buttons
        dashboardButton.addFocusListener(sideButtonFocusListener);
        adoptersButton.addFocusListener(sideButtonFocusListener);
        petsButton.addFocusListener(sideButtonFocusListener);
        adoptionsButton.addFocusListener(sideButtonFocusListener);
        logoutButton.addFocusListener(sideButtonFocusListener);

        // add action listener to logout button
        logoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                logout();
            }
        });

        // create action listener for side buttons to show thier respective panels in the cardlayout
        ActionListener sideButtonActionListene = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == dashboardButton) {
                    cardLayout.show(contentPanel, "dashboard");
                }
            }
        };

        
    }
    //
    // gui helper methods
    //

    // 
    // business logic methods
    //
    private void logout() {
        dispose();
        LoginFrame login = new LoginFrame();
        login.setVisible(true);
    }

    // global gui components:
    private JPanel sidePanel;
    private JPanel sideButtonContentPanel;
    private JPanel sideButtonsContainerPanel;
    private JButton dashboardButton;
    private JButton adoptersButton;
    private JButton petsButton;
    private JButton adoptionsButton;
    private JButton logoutButton;
    private CardLayout cardLayout;
    private JLabel petAdoptionLabel;
    private JPanel contentPanel;

    public static void main(String[] args) {
        new PetAdoptionSystemFrame().setVisible(true);
    }
}


/*
progress commments:


todo:
- make side buttons blend to background but change when hovered or clicked


screens:
- dashbaord panel
- manage pet panel
- adopters panel


dashboard panel:
- pets adopted card
- pets available card
- recent adoptions (5) jtable
- recently added pets (5) jtable
*/