/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bakotech.schoollibraryborrowingmanagementsystem.DAO;

import com.bakotech.schoollibraryborrowingmanagementsystem.Models.Bookkeeper;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author USER
 */
public class BookkeeperDAO {

    private final Connection cn;

    public BookkeeperDAO(Connection cn) {
        this.cn = cn;
    }

    public Bookkeeper findByUsername(String username) {

        String sql = "SELECT * FROM Bookkeeper WHERE Username = ?";

        try (PreparedStatement pst = cn.prepareStatement(sql)) {

            pst.setString(1, username);

            try (ResultSet rs = pst.executeQuery()) {

                if (rs.next()) {

                    Bookkeeper bookkeeper = new Bookkeeper();

                    bookkeeper.setId(rs.getInt("ID"));
                    bookkeeper.setUsername(rs.getString("Username"));
                    bookkeeper.setPasswordHash(rs.getString("PasswordHash"));

                    if (rs.getTimestamp("DateCreated") != null) {
                        bookkeeper.setDateCreated(rs.getTimestamp("DateCreated").toLocalDateTime());
                    }
                    return bookkeeper;
                }
            }

        } catch (SQLException e) {
            System.err.println("Error finding bookkeeper: " + e.getMessage());
        }

        return null;
    }
}
