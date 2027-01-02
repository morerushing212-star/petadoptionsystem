package gui.frame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import gui.panel.*;
import model.*;
import manager.*;

public class PetAdoptionSystemFrame extends JFrame {
    private User currentUser;

    // instantiate managers (at one place para sync sila / shares same reference)
    private UserManager userManager = new UserManager();
    private PetManager petManager = new PetManager();
    private AdopterManager adopterManager = new AdopterManager();
    private AdoptionRecordManager adoptionRecordManager = new AdoptionRecordManager();
     
    // instantiate panels for cardlayout
    // pass ang mga needed managers
    private DashboardPanel dashboardPanel = new DashboardPanel();
    private ManageAdoptersPanel manageAdoptersPanel = new ManageAdoptersPanel(adopterManager);
    private AdoptionRecordPanel adoptionRecordPanel = new AdoptionRecordPanel(adoptionRecordManager);
    private ManagePetsPanel managePetsPanel = new ManagePetsPanel(petManager, adoptionRecordManager, adoptionRecordPanel);
    private ManageStaffPanel manageStaffPanel = new ManageStaffPanel(userManager);



    public PetAdoptionSystemFrame(User currentUser) {
        this.currentUser = currentUser; // store ang pangalan sa nag login
        dashboardPanel.setWelcomeLabel("Welcome: " + currentUser.getUsername()); // i display ang pangalan sa dashboard
        setTitle("Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        setSize(1200, 700);
        setLocationRelativeTo(null);   

        createComponents(); // initialize ang components
        setupLayout(); // ipang plastar ang mga componets
        addEventListeners();

        // only show manageStaff to ADMIN roles
        manageStaffButton.setVisible(isAdmin());
    }

    private void createComponents() {
        // create side panel
        sidePanel = new JPanel();
        sidePanel.setLayout(new BorderLayout());
        Color mainColor = new Color(15, 82, 186);
        sidePanel.setBackground(mainColor);
        sidePanel.setPreferredSize(new Dimension(300, 0));

        // create side panel components

        // create pet adoption program label
        petAdoptionProgramLabel = new JLabel("Pet Adoption Program");
        petAdoptionProgramLabel.setForeground(Color.WHITE);
        petAdoptionProgramLabel.setHorizontalAlignment(SwingConstants.CENTER);
        petAdoptionProgramLabel.setFont(new Font("Arial", Font.BOLD, 21));
        petAdoptionProgramLabel.setPreferredSize(new Dimension(0, 120  ));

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

        // create manage staff side button
        manageStaffButton = new JButton("Manage Staff");
        manageStaffButton.setHorizontalAlignment(SwingConstants.LEFT);
        manageStaffButton.setFont(sideButtonFont);
        manageStaffButton.setFocusPainted(false);

        // create main content panel (uses cardlayout)
        contentPanel = new JPanel();
        cardLayout = new CardLayout();
        contentPanel.setLayout(cardLayout);
    }

    private void setupLayout() {
        //
        // setup side panel with gridbaglayout
        //
        sidePanel.add(petAdoptionProgramLabel, BorderLayout.NORTH);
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

        // add manageStaff button
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        sideButtonsContainerPanel.add(manageStaffButton, gbc);

        // add logoutButton
        gbc.gridx = 0; 
        gbc.gridy = 5;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        sideButtonsContainerPanel.add(logoutButton, gbc);

        // add side panel to frame
        add(sidePanel, BorderLayout.WEST);

        // add content panel to frame
        add(contentPanel, BorderLayout.CENTER);

        //
        // CardLayout Panels setup
        //
        
        // add dashboardPanel to contentPanel's cardLayout
        contentPanel.add(dashboardPanel, "dashboard");
        // add manageAdoptersPanel to contentPanel's cardLayout
        contentPanel.add(manageAdoptersPanel, "manageAdopters");
        // add managePetsPanel to contentPanel's cardLayout
        contentPanel.add(managePetsPanel, "managePets");
        // add adoptionRecordPanel to contentPanel's cardLayout
        contentPanel.add(adoptionRecordPanel, "adoptionRecord");
        // add manageStaffPanel to contentPanel's cardLayout
        contentPanel.add(manageStaffPanel, "manageStaff");

        // dashboardButton is selected automatically when PetAdoptionSysmtemFrame is opened
        selectSideButton(dashboardButton);

    }

    private void addEventListeners() {
        // create action listener to highlight selected side buttons
        ActionListener highlightButtonActionListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JButton clickedButton = (JButton) e.getSource();
                selectSideButton(clickedButton);
            }
        };
        
        // add highlightButtonActionListener to each side button
        dashboardButton.addActionListener(highlightButtonActionListener);
        adoptersButton.addActionListener(highlightButtonActionListener);
        petsButton.addActionListener(highlightButtonActionListener);
        adoptionsButton.addActionListener(highlightButtonActionListener);
        logoutButton.addActionListener(highlightButtonActionListener);
        manageStaffButton.addActionListener(highlightButtonActionListener);

        // create action listener for side buttons to show thier respective panels in the cardlayout
        ActionListener showPanelsActionListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == dashboardButton) {
                    cardLayout.show(contentPanel, "dashboard");
                } else if (e.getSource() == adoptersButton) {
                    cardLayout.show(contentPanel, "manageAdopters");
                } else if (e.getSource() == petsButton) {
                    cardLayout.show(contentPanel, "managePets");
                } else if (e.getSource() == adoptionsButton) {
                    cardLayout.show(contentPanel, "adoptionRecord");
                } else if (e.getSource() == manageStaffButton) {
                    cardLayout.show(contentPanel, "manageStaff");
                }
            }   
        };

        // add showPanelsActionListener to each side button
        dashboardButton.addActionListener(showPanelsActionListener);
        adoptersButton.addActionListener(showPanelsActionListener);
        petsButton.addActionListener(showPanelsActionListener);
        adoptionsButton.addActionListener(showPanelsActionListener);
        logoutButton.addActionListener(showPanelsActionListener);
        manageStaffButton.addActionListener(showPanelsActionListener);

        // add action listener to logout button
        logoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                logout();
            }
        });
    }

    //
    // gui helper methods
    //

    private void selectSideButton(JButton button) {
        // Reset previous selected button's background color
        if (selectedSideButton != null) {
            selectedSideButton.setBackground(UIManager.getColor("Button.background"));
        }
        // update selectedSideButton with new button
        selectedSideButton = button;
        // highlight selected side button
        selectedSideButton.setBackground(new Color(255, 102, 149));

    }

    private void logout() {
        dispose();
        LoginFrame login = new LoginFrame();
        login.setVisible(true);
    }

    public void setCurrentUser(User user) {
        currentUser = user;
    }

    private boolean isAdmin() {
        return currentUser != null && currentUser.getRole() == Role.ADMIN;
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
    private JLabel petAdoptionProgramLabel;
    private JPanel contentPanel;
    private JButton manageStaffButton;
    private JButton selectedSideButton = null;
}