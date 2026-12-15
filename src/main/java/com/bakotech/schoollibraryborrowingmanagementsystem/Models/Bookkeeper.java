/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bakotech.schoollibraryborrowingmanagementsystem.Models;

import java.time.LocalDateTime;

/**
 *
 * @author USER
 */
public class Bookkeeper {

    private int id;
    private String username;
    private String passwordHash;
    private LocalDateTime dateCreated;

    public Bookkeeper() {
    }

    public Bookkeeper(int id, String username, String passwordHash, LocalDateTime dateCreated) {
        this.id = id;
        this.username = username;
        this.passwordHash = passwordHash;
        this.dateCreated = dateCreated;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public LocalDateTime getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(LocalDateTime dateCreated) {
        this.dateCreated = dateCreated;
    }

}
