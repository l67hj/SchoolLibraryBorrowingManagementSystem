/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bakotech.schoollibraryborrowingmanagementsystem.Service;

import com.bakotech.schoollibraryborrowingmanagementsystem.DAO.BookkeeperDAO;
import com.bakotech.schoollibraryborrowingmanagementsystem.HashPasswordManagent;
import com.bakotech.schoollibraryborrowingmanagementsystem.Models.Bookkeeper;

/**
 *
 * @author USER
 */
public class AuthenticationService {

    private final BookkeeperDAO bookkeeperDAO;
    private int failedAttempts = 0;
    private boolean locked = false;

    private Bookkeeper loggedInBookkeeper;

    public AuthenticationService(BookkeeperDAO bookkeeperDAO) {
        this.bookkeeperDAO = bookkeeperDAO;
    }

    public boolean authenticate(String username, String password) {

        if (locked) {
            System.out.println("Account is locked. Access denied.");
            return false;
        }

        loggedInBookkeeper = null;

        if (username == null || username.trim().isEmpty()
                || password == null || password.isEmpty()) {

            System.out.println("Username and password cannot be empty.");
            return false;
        }

        Bookkeeper bookkeeper = bookkeeperDAO.findByUsername(username.trim());

        if (bookkeeper != null) {

            try {
                boolean correct = HashPasswordManagent.isPasswordCorrect(password,bookkeeper.getPasswordHash());
                if (correct) {
                    failedAttempts = 0;
                    loggedInBookkeeper = bookkeeper;
                    return true;
                }

            } catch (IllegalArgumentException e) {
                System.err.println("Invalid stored password hash.");
            }
        }

        failedAttempts++;

        if (failedAttempts >= 3) {
            locked = true;
            System.out.println("You have been locked out after 3 failed attempts." );
        }

        return false;
    }

    public Bookkeeper getLoggedInBookkeeper() {
        return loggedInBookkeeper;
    }

    public boolean isLocked() {
        return locked;
    }
}
