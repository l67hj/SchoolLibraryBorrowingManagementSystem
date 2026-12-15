/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bakotech.schoollibraryborrowingmanagementsystem.MenuAction;

import com.bakotech.schoollibraryborrowingmanagementsystem.DAO.BookDAO;
import com.bakotech.schoollibraryborrowingmanagementsystem.Models.Book;
import com.bakotech.schoollibraryborrowingmanagementsystem.Models.Bookkeeper;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author USER
 */
public class DeleteBooks implements IBookkeeperAction {

    private BookDAO bookDAO;
    private Scanner input;

    public DeleteBooks(BookDAO bookDAO, Scanner input) {
        this.bookDAO = bookDAO;
        this.input = input;
    }

    @Override
    public void start(Bookkeeper user) {

        List<Book> books = bookDAO.getAllBooks();

        if (books.isEmpty()) {
            System.out.println("\nNo books available to delete.");
            return;
        }

        displayBooks(books);

        try {
            System.out.print("\nSelect a book to delete (0 to cancel): ");
            int choice = Integer.parseInt(input.nextLine());

            if (choice == 0) {
                System.out.println("Delete operation cancelled.");
                return;
            }

            if (choice < 1 || choice > books.size()) {
                System.out.println("Invalid selection.");
                return;
            }

            Book selectedBook = books.get(choice - 1);

            System.out.println("\nSelected Book: " + selectedBook.getTitle());

            System.out.print("Are you sure you want to delete this book? (Y/N): ");
            String confirmation = input.nextLine().trim();

            if (confirmation.equalsIgnoreCase("Y")) {

                int result = bookDAO.deleteBook(selectedBook.getBookID());

                if (result > 0) {
                    System.out.println("Book deleted successfully.");

                } else if (result == 0) {
                    System.out.println(
                            "Unable to delete book. It may have active borrowing records."
                    );

                } else {
                    System.out.println("An error occurred while deleting the book.");
                }

            } else if (confirmation.equalsIgnoreCase("N")) {

                System.out.println("Delete operation cancelled.");

            } else {
                System.out.println("Invalid confirmation.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }

    private void displayBooks(List<Book> books) {

        System.out.println("\n==============================================================");
        System.out.println("                       AVAILABLE BOOKS");
        System.out.println("==============================================================");

        System.out.printf("%-5s %-23s %-21s %8s %12s%n",
                "NO.", "TITLE", "AUTHOR", "TOTAL", "AVAILABLE");

        System.out.println("--------------------------------------------------------------");

        for (int i = 0; i < books.size(); i++) {

            Book book = books.get(i);

            System.out.printf("%-5d %-23s %-21s %8d %12d%n",
                    i + 1,
                    book.getTitle(),
                    book.getAuthor(),
                    book.getTotalCopies(),
                    book.getAvailableCopies());
        }

        System.out.println("--------------------------------------------------------------");
        System.out.println("0. Cancel");
    }

    @Override
    public String toString() {
        return "Delete Book";
    }
}
