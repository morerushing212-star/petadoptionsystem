package main;

import javax.swing.SwingUtilities;

import gui.frame.LoginFrame;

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

/*
todo:
-managers do not need to parse
-replace staff name with username variable
-process adoption feature
-replace naming on formPanels to info panels
-remove option to delete pets and adoption records for staffs
-dashboard


In the future there could be an alternate version where:
- 3 roles (admin, staff, adopter as customer)
- public registration is for adopters
- adopter has panels: "Browse Pets" and "My Applications"
- additional "My Account Panel"
- adopter has a balance
- raw jdbc with mysql
- log and activity history
- layered architechture, although skipping controller
*/