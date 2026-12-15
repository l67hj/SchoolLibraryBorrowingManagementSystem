/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.bakotech.schoollibraryborrowingmanagementsystem;

import com.bakotech.schoollibraryborrowingmanagementsystem.DAO.BookDAO;
import com.bakotech.schoollibraryborrowingmanagementsystem.DAO.BookkeeperDAO;
import com.bakotech.schoollibraryborrowingmanagementsystem.DAO.BorrowingDAO;
import com.bakotech.schoollibraryborrowingmanagementsystem.DAO.StudentDAO;
import com.bakotech.schoollibraryborrowingmanagementsystem.Menu.BookKeeper;
import com.bakotech.schoollibraryborrowingmanagementsystem.Models.Bookkeeper;
import com.bakotech.schoollibraryborrowingmanagementsystem.Service.AuthenticationService;
import java.util.Scanner;

/**
 *
 * @author USER
 */
public class SchoolLibraryBorrowingManagementSystem {

    public static DBConnectionServer mss;

    public static void main(String[] args) {

        Scanner userInput = new Scanner(System.in);

        try {
            mss = new DBConnectionServer();

            if (!mss.isConnected) {
                System.out.println("Database connection failed.");
                return;
            }

            BookkeeperDAO bookkeeperDAO = new BookkeeperDAO(mss.getConnection());
            AuthenticationService authService = new AuthenticationService(bookkeeperDAO);
            StudentDAO studentDAO = new StudentDAO(mss.getConnection());
            BorrowingDAO borrowingDAO = new BorrowingDAO(mss.getConnection());

            while (true) {

                if (authService.isLocked()) {
                    System.out.println("Account locked. Application closing.");
                    break;
                }

                System.out.println("\nLOGIN");

                System.out.print("Username: ");
                String username = userInput.nextLine();

                System.out.print("Password: ");
                String userPassword = userInput.nextLine();

                if (authService.authenticate(username, userPassword)) {

                    BookDAO bookDAO = new BookDAO(mss.getConnection());

                    System.out.println("=======================================");
                    System.out.println("SCHOOL LIBRARY MANAGEMENT");
                    System.out.println("=======================================");

                    BookKeeper menu = new BookKeeper(authService.getLoggedInBookkeeper(), bookDAO, userInput, studentDAO, borrowingDAO);

                    boolean loggedOut = menu.displayMenu();
                    if (!loggedOut) {
                        break;
                    }

                } else {
                    System.out.println("Invalid username or password please check and try again.");
                }
            }

        } catch (Exception e) {
            System.err.println("Application error: " + e.getMessage());

        } finally {
            if (mss != null) {
                mss.disconnect();
            }

            userInput.close();
        }
    }
}
