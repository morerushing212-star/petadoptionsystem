package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.awt.event.*;

public class AdoptionRecordPanel extends JPanel {
    public AdoptionRecordPanel() {
        setBackground(Color.WHITE);
        setLayout(new BorderLayout());

        createComponents();
        setupLayout();
        addEventListeners();
    }

    private void createComponents() {
        // create header panel
        headerPanel = new JPanel();
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        Color mainColor = new Color(15, 82, 186);

        // create adoption records label
        adoptionRecordsLabel = new JLabel("Adoption Records");
        adoptionRecordsLabel.setFont(new Font("Arial", Font.BOLD, 26));
        adoptionRecordsLabel.setForeground(mainColor);
        adoptionRecordsLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // create search panel
        searchPanel = new JPanel();
        searchPanel.setLayout(new BorderLayout());
        searchPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // create search adoption record label
        searchAdoptionRecordLabel = new JLabel("Search Adoption Record");
        searchAdoptionRecordLabel.setFont(new Font("Arial", Font.PLAIN, 21));

        // create search adoption record textfield
        searchAdoptionRecordField = new JTextField(25);
        searchAdoptionRecordField.setFont(new Font("Arial", Font.PLAIN, 16));

        // create total records card panel (left card)
        totalRecordsCardPanel = new JPanel();
        totalRecordsCardPanel.setLayout(new BorderLayout());
        totalRecordsCardPanel.setBackground(mainColor);
        totalRecordsCardPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        Font cardTextLabelFont = new Font("Arial", Font.PLAIN, 16);
        Font cardInfoLabelFont = new Font("Arial", Font.BOLD, 26);

        // create total records text label
        totalRecordsLabel = new JLabel("Total Records");
        totalRecordsLabel.setFont(cardTextLabelFont);
        totalRecordsLabel.setForeground(Color.WHITE);

        // create total records count label
        totalRecordsCountLabel = new JLabel("24");
        totalRecordsCountLabel.setFont(cardInfoLabelFont);
        totalRecordsCountLabel.setForeground(Color.WHITE);

        // create latest adoption card panel (right card)
        latestAdoptionCardPanel = new JPanel();
        latestAdoptionCardPanel.setLayout(new BorderLayout());
        latestAdoptionCardPanel.setBackground(mainColor);
        latestAdoptionCardPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // create latest adoption text label
        latestAdoptionLabel = new JLabel("Latest Adoption");
        latestAdoptionLabel.setFont(cardTextLabelFont);
        latestAdoptionLabel.setForeground(Color.WHITE);

        // create latest adoption date label
        latestAdoptionDateLabel = new JLabel("2026-12-26");
        latestAdoptionDateLabel.setFont(cardInfoLabelFont);
        latestAdoptionDateLabel.setForeground(Color.WHITE);
        
        // create table panel
        tablePanel = new JPanel();
        tablePanel.setLayout(new BorderLayout());

        // create adoption list text label
        adoptionListLabel = new JLabel("Adoption List");
        adoptionListLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        // create adoption record table
        String[] columnNames = {"Record ID:", "Adopter", "Pet:", "Type:", "Date:"};
        Object[][] dummyData = {
            {"1", "John", "Nony", "CAT", "2026-12-10"},
            {"2", "Mary", "SBSS", "DOG", "2026-12-15"},
            {"3", "Alex", "LOLY", "CAT", "2026-12-20"}
        };

        tableModel = new DefaultTableModel(dummyData, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        adoptionRecordTable = new JTable(tableModel);
        // prevent users from swapping or dragging columns
        adoptionRecordTable.getTableHeader().setReorderingAllowed(false);
        // prevent users form resizing columns through the headers
        adoptionRecordTable.getTableHeader().setResizingAllowed(false);


        // create button panel
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.RIGHT, 20, 10));

        Font buttonFont = new Font("Arial", Font.PLAIN, 16);

        // create unselect button
        unselectButton = new JButton("Unselect");
        unselectButton.setFont(buttonFont);

        // create remove selected button
        removeSelectedButton = new JButton("Remove Selected");
        removeSelectedButton.setFont(buttonFont);
        removeSelectedButton.setBackground(new Color(209, 66, 27));
        removeSelectedButton.setForeground(Color.WHITE);

        // create content panel
        contentPanel = new JPanel();
        contentPanel.setLayout(new GridBagLayout());
    }

    private void setupLayout() {
        // add adoptionRecordsLabel to headerPanel
        headerPanel.add(adoptionRecordsLabel, BorderLayout.CENTER);

        // add headerPanel to top of AdoptionRecordPanel (main panel)
        add(headerPanel, BorderLayout.NORTH);

        // add searchAdoptionRecordLabel to searchPanel
        searchPanel.add(searchAdoptionRecordLabel, BorderLayout.NORTH);

        // add searchAdoptionRecordField to searchPanel
        searchPanel.add(searchAdoptionRecordField, BorderLayout.CENTER);

        GridBagConstraints gbc = new GridBagConstraints();

        // add searchPanel to contentPanel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        contentPanel.add(searchPanel, gbc);

        // add totalRecordsLabel to totalRecordsCardPanel
        totalRecordsCardPanel.add(totalRecordsLabel, BorderLayout.NORTH);
        // add totalRecordsCountLabel to totalRecordsCardPanel
        totalRecordsCardPanel.add(totalRecordsCountLabel, BorderLayout.CENTER);

        // add latestAdoptionLabel to latestAdoptionCardPanel
        latestAdoptionCardPanel.add(latestAdoptionLabel, BorderLayout.NORTH);
        // add latestAdoptionDateLabel to latestAdoptionCardPanel
        latestAdoptionCardPanel.add(latestAdoptionDateLabel, BorderLayout.CENTER);

        // add totalRecordsLabel (left card) to contentPanel
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.weightx = 1.0;
        gbc.weighty = 0.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        contentPanel.add(totalRecordsCardPanel, gbc);

        // add latestAdoptionCardPanel (right card) to contentPanel
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.weightx = 1.0;
        gbc.weighty = 0.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        contentPanel.add(latestAdoptionCardPanel, gbc);

        // add adoptionRecordTable to tablePanel
        tablePanel.add(new JScrollPane(adoptionRecordTable), BorderLayout.CENTER);

        // add tablePanel to contentPanel
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        contentPanel.add(tablePanel, gbc);

        // add buttons to buttonPanel
        buttonPanel.add(unselectButton);
        buttonPanel.add(removeSelectedButton);

        // add buttonPanel to contentPanel
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.weighty = 0.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        contentPanel.add(buttonPanel, gbc);

        // add contentPanel to AdoptionRecordPanel (main panel)
        add(contentPanel, BorderLayout.CENTER);
    }

    private void addEventListeners() {

    }

    // global gui components
    private JPanel headerPanel;
    private JLabel adoptionRecordsLabel;
    private JPanel searchPanel;
    private JLabel searchAdoptionRecordLabel;
    private JTextField searchAdoptionRecordField;
    private JPanel totalRecordsCardPanel;
    private JLabel totalRecordsLabel;
    private JLabel totalRecordsCountLabel;
    private JPanel latestAdoptionCardPanel;
    private JLabel latestAdoptionLabel;
    private JLabel latestAdoptionDateLabel;
    private JPanel tablePanel;
    private JLabel adoptionListLabel;
    private DefaultTableModel tableModel;
    private JTable adoptionRecordTable;
    private JPanel buttonPanel;
    private JButton unselectButton;
    private JButton removeSelectedButton;
    private JPanel contentPanel;
}
