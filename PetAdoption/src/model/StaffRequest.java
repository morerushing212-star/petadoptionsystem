package model;

public class StaffRequest {
    private String username;
    private String encryptedPassword;
    private String contact;
    private String dateSubmitted;

    public StaffRequest() {}

    public StaffRequest(String username, String encryptedPassword, String contact, String dateSubmitted) {
        this.username = username;
        this.encryptedPassword = encryptedPassword;
        this.contact = contact;
        this.dateSubmitted = dateSubmitted;
    }

    public String getUsername() {
        return username;
    }

    public String getEncryptedPassword() {
        return encryptedPassword;
    }

    public String getContact() {
        return contact;
    }

    public String getDateSubmitted() {
        return dateSubmitted;
    }
}