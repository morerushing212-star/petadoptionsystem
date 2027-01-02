package gui.dialog;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.table.DefaultTableModel;

import model.*;
import manager.*;
import java.time.LocalDate;

// mu take ug selected pet, then i match sa selected adopter
public class ProcessAdoptionDialog extends JDialog {

    private AdoptionRecordManager adoptionRecordManager;
    private PetManager petManager;

    private Pet selectedPet;
    private Adopter selectedAdopter;

    public ProcessAdoptionDialog(AdoptionRecordManager adoptionRecordManager, PetManager petManager, Pet selectedPet) {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        setSize(1000, 800);
        setTitle("Process pet adoption");
        setModal(true);
        setLocationRelativeTo(null);

        createComponents();
        setupLayout();
        addEventListeners();

        this.adoptionRecordManager = adoptionRecordManager;
        this.petManager = petManager;
        this.selectedPet = selectedPet;
    }

    private void createComponents() {
        // create header panel
        headerPanel = new JPanel();
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(30, 10, 30, 10));
        Color mainColor = new Color(15, 82, 186);

        // create process adoption header label
        processAdoptionLabel = new JLabel("Process Adoption");
        processAdoptionLabel.setFont(new Font("Arial", Font.BOLD, 26));
        processAdoptionLabel.setForeground(mainColor);
        processAdoptionLabel.setHorizontalAlignment(SwingConstants.CENTER);
    
        // create button panel
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 10));

        Font buttonFont = new Font("Arial", Font.PLAIN, 18);
        // create unselect button
        unselectButton = new JButton("UNSELECT");
        unselectButton.setFont(buttonFont);
        unselectButton.setBackground(mainColor);
        unselectButton.setForeground(Color.WHITE);

        // create chooseSelectedButton
        chooseSelectedButton = new JButton("CHOOSE SELECTED");
        chooseSelectedButton.setFont(buttonFont);
        chooseSelectedButton.setBackground(mainColor);
        chooseSelectedButton.setForeground(Color.WHITE);

        // create cancelButton
        cancelButton = new JButton("CANCEL");
        cancelButton.setFont(buttonFont);
        cancelButton.setBackground(new Color(209, 66, 27));
        cancelButton.setForeground(Color.WHITE);

        // create choose adopter label
        chooseAdopterLabel = new JLabel("Choose Adopter");
        chooseAdopterLabel.setFont(new Font("Arial", Font.BOLD, 16));

        // create adopter list Table
        String[] columnNames = {
            "Adopter ID:", "Name:", "Age:", "Contact:", "Address:","Email:"
        };

        Object[][] tableData = {
            {"1", "Tyrone", "20", "09123456789", "Dahican", "tyrone@gmail.com"},
            {"2", "Mark", "21", "09123456789", "Dahican", "mark@gmail.com"},
            {"3", "Deniel", "22", "09123456789", "Dahican", "deniel@gmail.com"}
        };

        tableModel = new DefaultTableModel(tableData, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        adopterListTable = new JTable(tableModel);
        adopterListTable.getTableHeader().setReorderingAllowed(false);
        adopterListTable.getTableHeader().setResizingAllowed(false);

        // create content panel
        contentPanel = new JPanel();
        contentPanel.setLayout(new GridBagLayout());

    }

    private void setupLayout() {
        // add processAdoptionLabel to headerPanel
        headerPanel.add(processAdoptionLabel, BorderLayout.CENTER);

        // add header panel to ProcessAdoptionDialog
        add(headerPanel, BorderLayout.NORTH);

        // add buttons to button panel
        buttonPanel.add(unselectButton);
        buttonPanel.add(chooseSelectedButton);
        buttonPanel.add(cancelButton);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 30, 5, 30);

        // add chooseAdopterLabel to contentPanel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_START;
        contentPanel.add(chooseAdopterLabel, gbc);

        // add adopterListTable to contentPanel
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        gbc.weighty = 0.5;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        contentPanel.add(new JScrollPane(adopterListTable), gbc);

        // add buttonPanel to contentPanel
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 1.0;
        gbc.weighty = 0.5;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        contentPanel.add(buttonPanel, gbc);

        // add contentPanel to ProcessAdoptionDialog
        add(contentPanel, BorderLayout.CENTER);
    }

    private void addEventListeners() {
        unselectButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                adopterListTable.clearSelection();
            }
        }); 
    
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        chooseSelectedButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = adopterListTable.getSelectedRow();

                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(null, "Please choose an adopter first.");
                    return;
                }

                // get data from selected row
                String adopterId = adopterListTable.getValueAt(selectedRow, 0).toString();
                String name = adopterListTable.getValueAt(selectedRow, 1).toString();
                int age = Integer.parseInt(adopterListTable.getValueAt(selectedRow, 2).toString());
                String contact = adopterListTable.getValueAt(selectedRow, 3).toString();
                String address = adopterListTable.getValueAt(selectedRow, 4).toString();
                String email = adopterListTable.getValueAt(selectedRow, 5).toString();

                selectedAdopter = new Adopter(adopterId, name, age, contact, address, email);

                LocalDate today = LocalDate.now();
                int confirm = JOptionPane.showConfirmDialog(
                    null,
                    getConfirmDialogMessage(selectedPet, selectedAdopter, today),
                    "Confirm adoption process?",
                    JOptionPane.YES_NO_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {
                    
                    boolean adoptionRecordAdded = adoptionRecordManager.addAdoptionRecord(selectedAdopter, selectedPet, today);

                    if (adoptionRecordAdded) {
                        // if successlly added, remove pet from pet list
                        petManager.removePet(selectedPet.getPetId());
                        JOptionPane.showMessageDialog(null, "Successfully processed pet adoption.");
                        dispose();
                    } else {
                       JOptionPane.showMessageDialog(null, "Failed to process pet adoption.");
                    }
                }
            }
        });
    }

    //
    // gui helper methods
    //
    private String getConfirmDialogMessage(Pet selectedPet, Adopter selectedAdopter, LocalDate today) {
        return "Process the adoption of " + selectedPet.getName() + "(Pet ID: " + selectedPet.getPetId() + ") by " + selectedAdopter.getName() + " (Adopter ID: " + selectedAdopter.getAdopterId() + ")?\n" +
        "This will create an adoption record dated " + today.toString();
    }

    private JPanel headerPanel;
    private JLabel processAdoptionLabel;
    private JPanel buttonPanel;
    private JButton unselectButton;
    private JButton chooseSelectedButton;
    private JButton cancelButton;
    private JLabel chooseAdopterLabel;
    private DefaultTableModel tableModel;
    private JTable adopterListTable;
    private JPanel contentPanel;
}
