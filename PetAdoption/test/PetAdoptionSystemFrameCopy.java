import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// ================ test copy
public class PetAdoptionSystemFrameCopy extends JFrame{
    private JPanel sidePanel;

    public PetAdoptionSystemFrameCopy() {
        //
        // side panel
        //
        sidePanel = new JPanel();
        sidePanel.setLayout(new BorderLayout());
        Color mainColor = new Color(15, 82, 186);
        sidePanel.setBackground(mainColor);
        sidePanel.setPreferredSize(new Dimension(300, 0));
        add(sidePanel, BorderLayout.WEST);

        JLabel petAdoptionLabel = new JLabel("Pet Adoption Program");
        petAdoptionLabel.setForeground(Color.WHITE);
        petAdoptionLabel.setHorizontalAlignment(SwingConstants.CENTER);
        petAdoptionLabel.setFont(new Font("Arial", Font.BOLD, 21));
        petAdoptionLabel.setPreferredSize(new Dimension(0, 120  ));

        sidePanel.add(petAdoptionLabel, BorderLayout.NORTH);

        // 
        // create and add side panel buttons with gridbaglayout
        //
        //JPanel sideButtonContentPanel = new JPanel();
        //sideButtonContentPanel.setLayout(new GridBagLayout());
        //sideButtonContentPanel.setOpaque(false);
        //sidePanel.add(sideButtonContentPanel, BorderLayout.CENTER);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 0, 5, 0);

        JPanel sideButtonsContainer = new JPanel();
        sideButtonsContainer.setLayout(new GridBagLayout());
        sideButtonsContainer.setOpaque(false);
        gbc.weightx = 1.0;
        gbc.weighty = 0.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTH;
        sidePanel.add(sideButtonsContainer, BorderLayout.CENTER);

        Font sideButtonFont = new Font("Arial", Font.BOLD, 14);

        JButton dashboardButton = new JButton("Dashboard");
        dashboardButton.setHorizontalAlignment(SwingConstants.LEFT);
        dashboardButton.setFont(sideButtonFont);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        sideButtonsContainer.add(dashboardButton, gbc);

        JButton adoptersButton = new JButton("Adopters");
        adoptersButton.setHorizontalAlignment(SwingConstants.LEFT);
        adoptersButton.setFont(sideButtonFont);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        sideButtonsContainer.add(adoptersButton, gbc);

        JButton petsButton = new JButton("Pets");
        petsButton.setHorizontalAlignment(SwingConstants.LEFT);
        petsButton.setFont(sideButtonFont);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        sideButtonsContainer.add(petsButton, gbc);
        
        JButton adoptionsButton = new JButton("Adoptions");
        adoptionsButton.setHorizontalAlignment(SwingConstants.LEFT);
        adoptionsButton.setFont(sideButtonFont);
        gbc.gridx = 0; 
        gbc.gridy = 3;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        sideButtonsContainer.add(adoptionsButton, gbc);

        JButton logoutButton = new JButton("Logout");
        logoutButton.setHorizontalAlignment(SwingConstants.LEFT);
        logoutButton.setFont(sideButtonFont);
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        sideButtonsContainer.add(logoutButton, gbc);


        setTitle("Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        setSize(1200, 600);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        new PetAdoptionSystemFrameCopy().setVisible(true);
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