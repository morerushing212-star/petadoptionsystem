package manager;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

import model.*;


public class UserManager {

    // diri i load ang mga users gikan sa txt
    private final ArrayList<User> users = new ArrayList<>();
    
    // i load ang mga pending registration requests
    private final ArrayList<StaffRequest> staffRequests = new ArrayList<>();

    public UserManager() {
        loadUsersFromFile();
        loadStaffRequestsFromFile();
    }

    // regex patterns for validation
    private static final String USERNAME_PATTERN = "^[a-zA-Z][a-zA-Z0-9.-_ ]{1,18}[a-zA-Z0-9]$";
    private static final String PASSWORD_PATTERN = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!]).{8,20}$";
    private static final String CONTACT_PATTERN = "^09[0-9]{9}$";

        private void loadUsersFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader("src\\data\\users.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] userData = line.split("\\|", -1);
                User user = new User(userData[0], userData[1], userData[2], userData[3], Role.valueOf(userData[4]));
                users.add(user);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
    

    private boolean saveUsersToFile() {
        // save ang arraylist ug balik sa txt file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src\\data\\users.txt"))) {
            
            for (User user: users) {
                String line = user.getId() + "|" + user.getUsername() + "|" + user.getEncryptedPassword() + "|" + user.getContact() + "|" + user.getRole() ;
                writer.write(line);
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    
    private void loadStaffRequestsFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader("src\\data\\staffRequests.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] requestData = line.split("\\|", -1);
                StaffRequest request = new StaffRequest(requestData[0], requestData[1], requestData[2], requestData[3]);
                staffRequests.add(request);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    private boolean saveStaffRequestsToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src\\data\\staffRequests.txt"))) {
            for (StaffRequest request: staffRequests) {
                String line = request.getUsername() + "|" + request.getEncryptedPassword() + "|" + request.getContact() + "|" + request.getDateSubmitted();
                writer.write(line);
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    // login logic methods
    public String decryptPassword(String encryptedPassword) {
        String result = "";
        int shift = 5;

        for (char ch : encryptedPassword.toCharArray()) {
            if (Character.isLetter(ch)) {
                // Determine ASCII starting point ('A' = 65, 'a' = 97)
                char base = Character.isUpperCase(ch) ? 'A' : 'a';
                
                // Shift character and wrap around the 26-letter alphabet
                char unshifted = (char) (((ch - base - shift + 26) % 26) + base);
                result += unshifted;
            } else {
                // Keep spaces, numbers, and symbols unchanged
                result += ch;
            }
        }
        return result;
    }

    public User loginUser(String username, String password) {
        for (User user: users) {
            // compare entered credentials to each user 
            if (username.equals(user.getUsername()) && 
                password.equals(decryptPassword(user.getEncryptedPassword()))) {
                // return found user
                return user;     
            }
        }
        return null;
    }

    // register methods
    public boolean validateUsername(String username) {
        // compare entered username with regex pattern
        return username.matches(USERNAME_PATTERN);
    }

    public boolean isUsernameTaken(String username) {
        // check users arraylist if there is a matching username
        for (User user: users) {
            // compare entered username to each usernames
            if (username.equals(user.getUsername())) {
                    return true;
            }
        }

        // check also the pending requests
        for (StaffRequest request: staffRequests) {
            if (username.equals(request.getUsername())) {
                return true;
            }
        }
        return false;
    }

    public boolean validatePassword(String password) {
        if (password.isBlank()) {
            return false;
        }

        // compare entered password with regex pattern
        return password.matches(PASSWORD_PATTERN);
    }

    public boolean checkMatchingPassword(String createPassword, String confirmPassword) {
        return createPassword.equals(confirmPassword);
    }

    public String encryptPassword(String password) {
        // caesar cipher (AI ni)
        String result = "";
        int shift = 5;

        for (char ch : password.toCharArray()) {
            if (Character.isLetter(ch)) {
                // Determine ASCII starting point ('A' = 65, 'a' = 97)
                char base = Character.isUpperCase(ch) ? 'A' : 'a';
                
                // Shift character and wrap around the 26-letter alphabet
                char shifted = (char) ((ch - base + shift) % 26 + base);
                result += shifted;
            } else {
                // Keep spaces, numbers, and symbols unchanged
                result += ch;
            }
        }
        return result;
    }

    public boolean validateContact(String contact) {
        return contact.matches(CONTACT_PATTERN);
    }

    public boolean registerUser(String username, String password, String contact) {
        // encrypt password
        String encryptedPassword = encryptPassword(password);

        // get the date today
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String dateSubmitted = LocalDate.now().format(formatter);

        // save as pending request, not yet an official staff
        StaffRequest request = new StaffRequest(username, encryptedPassword, contact, dateSubmitted);
        staffRequests.add(request);

        return saveStaffRequestsToFile();
    }

    public ArrayList<StaffRequest> getStaffRequests() {
        return staffRequests;
    }

    public boolean approveRequest(int index) {
        StaffRequest request = staffRequests.get(index);

        // add to users with role STAFF
        String id = generateNewUserId();
        User user = new User(id, request.getUsername(), request.getEncryptedPassword(), request.getContact(), Role.STAFF);
        users.add(user);

        // save users first, then remove the request
        if (!saveUsersToFile()) {
            users.remove(user);
            return false;
        }

        staffRequests.remove(index);
        return saveStaffRequestsToFile();
    }

    public boolean rejectRequest(int index) {
        // remove only, do not write in users.txt
        staffRequests.remove(index);
        return saveStaffRequestsToFile();
    }

    public boolean updateUser(String id, String username, String contact) {
        // get user by id, then replace with new data
        for (int i = 0; i < users.size(); i++) {

            if (users.get(i).getId().equals(id)) {
                User user = users.get(i);
                user.setUsername(username);
                user.setContact(contact);
                users.set(i, user);

                return saveUsersToFile();
            }
        }
        return false;
    }

    public ArrayList<User> getUsers() {
        return users;
    }

    public boolean removeUser(String userId) {
        for (int i = 0; i < users.size(); i++) {

            if (users.get(i).getId().equals(userId)) {

                users.remove(i);
                return saveUsersToFile();
            }
        }
        return false;
    }

    private String generateNewUserId() {
        // initialize variable
        int newId = 1;

        try {
            File file = new File("src\\data\\counter\\user_id_counter.txt");

            // read from counter file
            if (file.exists()) {
                Scanner scanner = new Scanner(file);

                if (scanner.hasNextInt()) {
                    newId = scanner.nextInt();
                }

                scanner.close();
            }

            // increment counter
            FileWriter writer = new FileWriter(file);
            writer.write(String.valueOf(newId + 1));
            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
        return String.valueOf(newId);
    }
    
}