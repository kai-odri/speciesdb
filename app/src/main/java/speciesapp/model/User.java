package speciesapp.model;

// class for admins and users logging into the website
public class User {
    private int userId;
    private String username;
    private String passwordHash; // already hashed before it gets here
    private String role; // either "user" or "admin"

    public User() {}

    // getters and setters:
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}

