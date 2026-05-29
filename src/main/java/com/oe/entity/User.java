package com.oe.entity;
import java.util.Date;
public class User {
    private String id;
    private String password;
    private String email;
    private String fullname;
    private boolean isAdmin;
    private Date createdAt;
    public User() {}
    public User(String id, String password, String email, String fullname, boolean isAdmin) {
        this.id = id;
        this.password = password;
        this.email = email;
        this.fullname = fullname;
        this.isAdmin = isAdmin;
        this.createdAt = new Date();
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getFullname() { return fullname; }
    public void setFullname(String fullname) { this.fullname = fullname; }
    public boolean isAdmin() { return isAdmin; }
    public void setAdmin(boolean isAdmin) { this.isAdmin = isAdmin; }
    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
}