/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bakotech.schoollibraryborrowingmanagementsystem;

import org.mindrot.jbcrypt.BCrypt;

/**
 *
 * @author USER
 */
public class HashPasswordManagent {

    public static String hashedPassword(String password) {
        return BCrypt.hashpw(password, BCrypt.gensalt(12));
    }

    public static boolean isPasswordCorrect(String password, String hashPassword) {
        return BCrypt.checkpw(password, hashPassword);
    }

}
