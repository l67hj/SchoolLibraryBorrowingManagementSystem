/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bakotech.schoollibraryborrowingmanagementsystem.MenuAction;

import com.bakotech.schoollibraryborrowingmanagementsystem.DAO.BookDAO;
import com.bakotech.schoollibraryborrowingmanagementsystem.Models.Bookkeeper;
import java.util.Scanner;

/**
 *
 * @author USER
 */
public class AddBook implements IBookkeeperAction {

    private BookDAO book;
    private String title;
    private String author;
    int totalCopies;
    int availableCopies;
    private Scanner input;

    public AddBook(BookDAO bookDAO, Scanner input) {
        this.book = bookDAO;
        this.input = input;
    }

    public AddBook() {
    }

    @Override
    public void start(Bookkeeper keeper) {
        while (true) {

            try {
                System.out.println("\n========== ADD NEW BOOK ==========");
                System.out.print("Enter book title: ");
                title = input.nextLine().trim();

                if (title.isEmpty()) {
                    System.out.println("Book title cannot be empty.");
                    continue;
                }

                System.out.print("Enter author's name: ");
                author = input.nextLine().trim();

                if (author.isEmpty()) {
                    System.out.println("Author's name cannot be empty.");
                    continue;
                }

                while (true) {
                    try {
                        System.out.print("Enter total copies: ");
                        totalCopies = Integer.parseInt(input.nextLine().trim());

                        if (totalCopies <= 0) {
                            System.out.println(
                                    "Total copies must be greater than zero.");
                            continue;
                        }

                        break;

                    } catch (NumberFormatException e) {
                        System.out.println(
                                "Please enter a valid whole number.");
                    }
                }

                availableCopies = totalCopies;

                StringBuilder review = new StringBuilder();

                review.append("\n========== BOOK DETAILS ==========\n");
                review.append("Title: ").append(title).append("\n");
                review.append("Author: ").append(author).append("\n");
                review.append("Total Copies: ").append(totalCopies).append("\n");
                review.append("Available Copies: ").append(availableCopies).append("\n");

                System.out.println(review);

                System.out.print("Do you want to add this book? (Y/N): ");

                String answer = input.nextLine().trim();

                boolean shouldAddBook = answer.equalsIgnoreCase("Y");

                if (!shouldAddBook) {
                    System.out.println("Book addition cancelled.");
                    return;
                }

                System.out.println("\nAdding book..................");

                int success = book.createBook(
                        title, author, totalCopies, availableCopies);

                if (success > 0) {
                    System.out.println(title + " was added successfully.");
                } else {
                    System.out.println("Failed to add book. Please try again.");
                }

                break;

            } catch (Exception e) {
                System.out.println(
                        "Unable to add book: " + e.getMessage());
                return;
            }
        }
    }

    @Override
    public String toString() {
        return "Add New Book";
    }
}
