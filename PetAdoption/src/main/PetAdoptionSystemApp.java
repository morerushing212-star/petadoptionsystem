package main;

import javax.swing.SwingUtilities;
import gui.LoginFrame;

// Program's entry
public class PetAdoptionSystemApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() { 
            @Override
            public void run() {
                LoginFrame login = new LoginFrame();
                login.setVisible(true);
            }
        });
    }
}
