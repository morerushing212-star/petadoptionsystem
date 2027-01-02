package gui.panel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import model.*;

public class DashboardPanel extends JPanel {

    // recents, display 10 only
    private AdoptionRecord[] recentAdoptions = new AdoptionRecord[10];
    private Pet[] recentPets = new Pet[10];

    public DashboardPanel() {
        setBackground(Color.WHITE);
        setLayout(new BorderLayout());
        
        createComponents();
        setupLayout();
        addEventListeners();
        
    }

    private void createComponents() {
        // create header panel for dashboard
        headerPanel = new JPanel();
        headerPanel.setOpaque(false);
        headerPanel.setPreferredSize(new Dimension(0, 100));
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 30, 5, 0));

        // create header dashboard label
        dashboardLabel = new JLabel("Dashboard");
        dashboardLabel.setFont(new Font("Arial", Font.BOLD, 21));
        dashboardLabel.setForeground(new Color(255, 102, 149));
        dashboardLabel.setHorizontalAlignment(SwingConstants.LEFT);

        // create welcome user dashboard label
        welcomeLabel = new JLabel("Welcome: ");
        welcomeLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        welcomeLabel.setHorizontalAlignment(SwingConstants.LEFT);

        // create main content panel for dashboard
        contentPanel = new JPanel();
        contentPanel.setLayout(new GridBagLayout());

        //
        // create statistic cards
        //
        Color cardColor = new Color(15, 82, 186);

        // create adopted pets card
        adoptedPetsCardPanel = new JPanel();
        adoptedPetsCardPanel.setLayout(new BorderLayout());
        adoptedPetsCardPanel.setBackground(cardColor);
        adoptedPetsCardPanel.setPreferredSize(new Dimension(300, 200));
        adoptedPetsCardPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        
        // create adopted pets count label for adoped pets card
        adoptedPetsCountLabel = new JLabel("2");
        adoptedPetsCountLabel.setFont(new Font("Arial", Font.BOLD, 26));
        adoptedPetsCountLabel.setForeground(Color.WHITE);
        adoptedPetsCountLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        // create adopted pets text label for adopted pets card
        adoptedPetsLabel = new JLabel("Pets Adopted");
        adoptedPetsLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        adoptedPetsLabel.setForeground(Color.WHITE);
        adoptedPetsLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // create available pets card
        availablePetsCardPanel = new JPanel();
        availablePetsCardPanel.setLayout(new BorderLayout());
        availablePetsCardPanel.setBackground(cardColor);
        availablePetsCardPanel.setPreferredSize(new Dimension(300, 200));
        availablePetsCardPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));

        // create available pets count label for available pets card
        availablePetsCountLabel = new JLabel("3");
        availablePetsCountLabel.setFont(new Font("Arial", Font.BOLD, 26));
        availablePetsCountLabel.setForeground(Color.WHITE);
        availablePetsCountLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // create avaiable pets count text label for available pets card
        availablePetsLabel = new JLabel("Pets Available");  
        availablePetsLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        availablePetsLabel.setForeground(Color.WHITE);
        availablePetsLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        // create recent adoptions label
        recentAdoptionsLabel = new JLabel("Recent Adoptions:");
        recentAdoptionsLabel.setFont(new Font("Arial", Font.BOLD, 16));
        recentAdoptionsLabel.setForeground(cardColor);

        // create jtable for recent adoptions
        // (use sample data)
        String[] recentAdoptionColumnNames = {"Record ID:", "Adopter:", "Pet:", "Date"};
        Object[][] recentAdoptionsData = {
            {"1", "Anderson", "Coco", "2021-07-15"},
            {"3", "Pepito", "Peluza", "2021-07-17"}
        };
        
        recentAdoptionsTableModel = new DefaultTableModel(recentAdoptionsData, recentAdoptionColumnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        recentAdoptionsTable = new JTable(recentAdoptionsTableModel);
        recentAdoptionsTable.getTableHeader().setReorderingAllowed(false);
        recentAdoptionsTable.getTableHeader().setResizingAllowed(false);

        // create recent pets label
        recentPetsLabel = new JLabel("Recent Pets:");
        recentPetsLabel.setFont(new Font("Arial", Font.BOLD, 16));
        recentPetsLabel.setForeground(cardColor);

        // create jtable for recent pets
        String[] recentPetsColumnNames = {"ID:", "Name:", "Date of entry:", "State:"}; 
        Object[][] recentPetsData = {
            {"1", "Aria", "2021-07-15", "Available"},
            {"2", "Manchas", "2021-07-15", "Adopted"},
            {"3", "Puppy", "2021-07-15", "Available"},
            {"4", "Coco", "2021-07-15", "Adopted"},
            {"5", "Tobie", "2021-07-15", "Available"},
            {"6", "Peluza", "2021-07-18", "Adopted"}
        };

        recentPetsTableModel = new DefaultTableModel(recentPetsData, recentPetsColumnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        recentPetsTable = new JTable(recentPetsTableModel);
        recentPetsTable.getTableHeader().setReorderingAllowed(false);
        recentPetsTable.getTableHeader().setResizingAllowed(false);
    }

    private void setupLayout() {
        //
        // set up header panel
        //
        headerPanel.add(dashboardLabel, BorderLayout.CENTER);
        headerPanel.add(welcomeLabel, BorderLayout.SOUTH);

        // add header panel to the top of dashboard panel
        add(headerPanel, BorderLayout.NORTH);

        // add content panel to the center of dashboard panel
        add(contentPanel, BorderLayout.CENTER);

        GridBagConstraints gbc = new GridBagConstraints();

        // setup cards
        // add components to first card
        adoptedPetsCardPanel.add(adoptedPetsCountLabel, BorderLayout.CENTER);
        adoptedPetsCardPanel.add(adoptedPetsLabel, BorderLayout.SOUTH);

        // add componetns to second card
        availablePetsCardPanel.add(availablePetsCountLabel, BorderLayout.CENTER);
        availablePetsCardPanel.add(availablePetsLabel, BorderLayout.SOUTH);

        // add first card (adopted pets card) to content panel
        gbc.insets = new Insets(10, 50, 10, 50);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.weightx = 1.0;
        gbc.weighty = 0.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        contentPanel.add(adoptedPetsCardPanel, gbc);

        // add second card (avaialble pets card) to content panel
        gbc.insets = new Insets(10, 50, 10, 50);
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.weightx = 1.0;
        gbc.weighty = 0.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        contentPanel.add(availablePetsCardPanel, gbc);

        // add recent adoptions label and jtable
        gbc.gridx = 0;
        gbc.gridy = 1;  
        gbc.gridwidth = 1;
        gbc.weightx = 0.0;
        gbc.weighty = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_START;
        contentPanel.add(recentAdoptionsLabel, gbc);

        gbc.insets = new Insets(5, 50, 10, 50);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        contentPanel.add(new JScrollPane(recentAdoptionsTable), gbc);

        // add recent pets label and jtable
        gbc.insets = new Insets(20, 50, 10, 50);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        gbc.weightx = 0.0;
        gbc.weighty = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_START;
        contentPanel.add(recentPetsLabel, gbc);

        gbc.insets = new Insets(5, 50, 10, 50);
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        contentPanel.add(new JScrollPane(recentPetsTable), gbc);

    }

    private void addEventListeners() {

    }

    //
    // gui helper methods
    //

    // i set ang welcome label sa pangalan sa nag login (tawagon sa PetAdoptionSystemFrame)
    public void setWelcomeLabel(String text) {
        welcomeLabel.setText(text);
    }

    //
    // business logic methods
    //

    // global gui components:
    private JPanel headerPanel;
    private JLabel dashboardLabel;
    private JLabel welcomeLabel;
    private JPanel contentPanel;
    private JPanel adoptedPetsCardPanel;
    private JLabel adoptedPetsCountLabel;
    private JLabel adoptedPetsLabel;
    private JPanel availablePetsCardPanel;
    private JLabel availablePetsCountLabel;
    private JLabel availablePetsLabel;
    private JLabel recentAdoptionsLabel;
    private JTable recentAdoptionsTable;
    private JLabel recentPetsLabel;
    private JTable recentPetsTable;
    private DefaultTableModel recentAdoptionsTableModel;
    private DefaultTableModel recentPetsTableModel;
}
