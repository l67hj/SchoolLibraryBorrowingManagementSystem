/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bakotech.schoollibraryborrowingmanagementsystem.MenuAction;

import com.bakotech.schoollibraryborrowingmanagementsystem.DAO.BookDAO;
import com.bakotech.schoollibraryborrowingmanagementsystem.Models.Bookkeeper;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author USER
 */
public class ManageBook implements IBookkeeperAction {

    private final BookDAO bookDAO;
    private final Scanner input;

    public ManageBook(BookDAO bookDAO, Scanner input) {
        this.bookDAO = bookDAO;
        this.input = input;
    }

    @Override
    public void start(Bookkeeper keeper) {

        List<IBookkeeperAction> bookActions = new ArrayList<>();

        bookActions.add(new AddBook(bookDAO, input));
        bookActions.add(new UpdateBooks(bookDAO, input));
        bookActions.add(new ViewBooks(bookDAO));
        bookActions.add(new DeleteBooks(bookDAO, input));
        bookActions.add(new SearchBooks(bookDAO, input));

        while (true) {

            System.out.println("\n========== BOOK MANAGEMENT ==========");

            for (int i = 0; i < bookActions.size(); i++) {
                System.out.println((i + 1) + ". " + bookActions.get(i));
            }

            System.out.println("6. Return to Main Menu");

            try {
                System.out.print("Enter your choice: ");
                int choice = Integer.parseInt(input.nextLine().trim());

                if (choice == 6) {
                    System.out.println("Returning to Main Menu...");
                    return;
                }

                if (choice < 1 || choice > bookActions.size()) {
                    System.out.println("Incorrect selection. Try again.");
                    continue;
                }

                bookActions.get(choice - 1).start(keeper);

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a valid menu number.");
            }
        }
    }

    @Override
    public String toString() {
        return "Manage Books";
    }
}
