package ro.andrei.platformameditatii.model;

import jakarta.persistence.*;

// represents the database structure for an application user
@Entity
@Table(name = "users")
public class User {

    // unique primary key for every user record
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // stores a unique name for identification during login
    @Column(unique = true, nullable = false)
    private String username;

    // stores the encrypted login credentials
    @Column(nullable = false)
    private String password;

    // defines the security level such as admin or student
    private String role;

    // status indicating if a student has permission to access materials
    private boolean isApproved = false;

    // default constructor for data mapping
    public User() {
    }

    // creates a user with specific identity and access details
    public User(String username, String password, String role, boolean isApproved) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.isApproved = isApproved;
    }

    // returns the user id
    public Long getId() {
        return id;
    }

    // updates the user id
    public void setId(Long id) {
        this.id = id;
    }

    // returns the unique username
    public String getUsername() {
        return username;
    }

    // updates the username value
    public void setUsername(String username) {
        this.username = username;
    }

    // returns the encrypted password string
    public String getPassword() {
        return password;
    }

    // updates the encrypted password string
    public void setPassword(String password) {
        this.password = password;
    }

    // returns the assigned security role
    public String getRole() {
        return role;
    }

    // updates the assigned security role
    public void setRole(String role) {
        this.role = role;
    }

    // returns the current approval state
    public boolean isApproved() {
        return isApproved;
    }

    // updates the current approval state
    public void setApproved(boolean approved) {
        isApproved = approved;
    }
}