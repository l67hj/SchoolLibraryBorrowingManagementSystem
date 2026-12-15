/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bakotech.schoollibraryborrowingmanagementsystem.Menu;

import com.bakotech.schoollibraryborrowingmanagementsystem.DAO.BookDAO;
import com.bakotech.schoollibraryborrowingmanagementsystem.DAO.BorrowingDAO;
import com.bakotech.schoollibraryborrowingmanagementsystem.DAO.StudentDAO;
import com.bakotech.schoollibraryborrowingmanagementsystem.MenuAction.BorrowBook;
import com.bakotech.schoollibraryborrowingmanagementsystem.MenuAction.IBookkeeperAction;
import com.bakotech.schoollibraryborrowingmanagementsystem.MenuAction.ManageBook;
import com.bakotech.schoollibraryborrowingmanagementsystem.MenuAction.RegisterStudent;
import com.bakotech.schoollibraryborrowingmanagementsystem.MenuAction.ReturnBook;
import com.bakotech.schoollibraryborrowingmanagementsystem.MenuAction.ViewAllBorrowingRecords;
import com.bakotech.schoollibraryborrowingmanagementsystem.MenuAction.ViewBooksDueToday;
import com.bakotech.schoollibraryborrowingmanagementsystem.MenuAction.ViewOverdueBooks;
import com.bakotech.schoollibraryborrowingmanagementsystem.MenuAction.ViewRegisterStudents;
import com.bakotech.schoollibraryborrowingmanagementsystem.MenuAction.ViewStudentBorrowingHistory;
import com.bakotech.schoollibraryborrowingmanagementsystem.Models.Bookkeeper;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author USER
 */
public class BookKeeper {

    private Bookkeeper loggedInBookkeeper;
    private BookDAO bookDAO;
    private Scanner input;
    StudentDAO studentDAO;
    BorrowingDAO borrowingDAO;

    public BookKeeper(Bookkeeper user, BookDAO bookDAO, Scanner input, StudentDAO studentDAO, BorrowingDAO borrowingDAO) {
        this.loggedInBookkeeper = user;
        this.bookDAO = bookDAO;
        this.input = input;
        this.studentDAO = studentDAO;
        this.borrowingDAO = borrowingDAO;
    }

    public BookKeeper() {
    }

    public boolean displayMenu() {

        if (loggedInBookkeeper == null) {
            System.out.println("You must log in first.");
            return true;
        }
        List<IBookkeeperAction> menuActions = new ArrayList<>();
        menuActions.add(new ManageBook(bookDAO, input));
        menuActions.add(new RegisterStudent(studentDAO, input));
        menuActions.add(new ViewRegisterStudents(studentDAO));
        menuActions.add(new BorrowBook(borrowingDAO, bookDAO, studentDAO, input));
        menuActions.add(new ReturnBook(borrowingDAO, bookDAO, input));
        menuActions.add(new ViewAllBorrowingRecords(borrowingDAO));
        menuActions.add(new ViewBooksDueToday(borrowingDAO));
        menuActions.add(new ViewOverdueBooks(borrowingDAO));
        menuActions.add(new ViewStudentBorrowingHistory(borrowingDAO, input));

        StringBuilder menu = new StringBuilder("\nWelcome, Bookkeeper!\n");

        for (int i = 0; i < menuActions.size(); i++) {
            menu.append("%d. %s%n".formatted(i + 1, menuActions.get(i).toString()));
        }
        menu.append("10. Logout\n");
        menu.append("0. Exit Application\n");

        while (true) {

            System.out.println(menu.toString());

            try {
                System.out.print("Select an option: ");
                String userChoice = input.nextLine();
                int choice = Integer.parseInt(userChoice.trim());

                if (choice == 10) {
                    System.out.println("You have successfully logged out.");
                    return true;
                }

                if (choice == 0) {
                    System.out.println("Exiting Application...");
                    return false;

                }

                if (choice < 1 || choice > menuActions.size()) {
                    System.out.println("Incorrect selection. Try again.");
                    continue;
                }

                IBookkeeperAction activateMenu = menuActions.get(choice - 1);

                activateMenu.start(loggedInBookkeeper);
                System.out.println("Returned to BookKeeper menu.");

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a valid menu number.");
            }
        }
    }

}
