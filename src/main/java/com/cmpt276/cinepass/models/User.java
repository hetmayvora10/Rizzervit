package com.cmpt276.cinepass.models;

import jakarta.persistence.*;


// This class represents the User entity in the database.
@Entity
@Table(name="users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int uid; // represents the id of the user
    private String name; // represents the name of the user
    private String password; // represents the password of the user
    private String email;  // represents the email of the user


    // Constructors
    public User(){};


    public User(String name, String email, String password) {
        this.name = name;
        this.password = password;
        this.email = email;
    }


    // Getters and Setters
    public String getName() {
        return name;
    }


    public String getPassword() {
        return password;
    }


    public String getEmail() {
        return email;
    }


    public int getUid() {
        return uid;
    }


    public void setName(String name) {
        this.name = name;
    }


    public void setPassword(String password) {
        this.password = password;
    }


    public void setEmail(String email) {
        this.email = email;
    }


    public void setUid(int uid) {
        this.uid = uid;
    }


}