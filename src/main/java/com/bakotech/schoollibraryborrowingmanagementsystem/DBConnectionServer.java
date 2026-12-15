/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bakotech.schoollibraryborrowingmanagementsystem;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

/**
 *
 * @author USER
 */
public class DBConnectionServer {

    private String url;
    private String userName;
    private String passWord;
    private Connection cn;
    public boolean isConnected = false;

    Properties props = new Properties();

    public DBConnectionServer() {
        boolean loadedSuccessfully = loadConnection();
        if (loadedSuccessfully) {
            connectionManager();
        } else {
            throw new RuntimeException("Unable to read configurations");
        }
    }

    private boolean loadConnection() {
        try {
            InputStream file = SchoolLibraryBorrowingManagementSystem.class.getClassLoader().getResourceAsStream("config.properties");
            if (file == null) {
                System.err.println("config.properties not found");
                return false;
            }
            try (file) {
                props.load(file);
            }

            url = props.getProperty("db.url");
            userName = props.getProperty("db.username");
            passWord = props.getProperty("db.password");

            if (url == null || userName == null || passWord == null) {
                System.err.println("Missing database configuration values");
                return false;
            }
            return true;
        } catch (Exception e) {
            System.err.println("Failed to read config.properties: " + e.getMessage());
            return false;
        }
    }

    public boolean connectionManager() {
        try {
            System.out.println("About to Extablished Connection to SQL Server.......");
            cn = DriverManager.getConnection(url, userName, passWord);
            isConnected = true;
            System.out.println("Connection Extablished Successfully.....");
            return true;
        } catch (Exception e) {
            System.err.println("Database connection failed Reason: " + e.getMessage());

            return false;
        }
    }

    public boolean disconnect() {
        try {
            if (cn != null && !cn.isClosed()) {
                cn.close();
            }
            isConnected = false;
            System.out.println("Database connection closed.");
            return true;
        } catch (Exception e) {
            System.out.println("Error occurred when closing connection");
            return false;
        }

    }

    public Connection getConnection() {
        return cn;
    }

}
