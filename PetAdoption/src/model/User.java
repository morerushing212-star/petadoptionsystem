package model;

public class User {
    private String id;
    private String username;
    private String encryptedPassword;
    private String contact;
    private Role role;

    public User() {}

    public User(String id, String username, String password, String contact, Role role) {
        this.id = id;
        this.username = username;
        this.encryptedPassword = password;
        this.contact = contact;
        this.role = role;
    }

    public String getId() {
        return id;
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

    public Role getRole() {
        return role;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }
}
