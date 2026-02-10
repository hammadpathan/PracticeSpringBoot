package com.example.demo;


import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    private String name;
    private String email;

    public User() {}

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Add getters and setters here
    public long getId() {return id; }
    public String getName() { return name; }
    public String getEmail() { return email;}

    public void setName(String name) { this.name = name;}
    public void setEmail(String email) { this.email = email;}

}
