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
public class UpdateBooks implements IBookkeeperAction {

    private BookDAO bookDAO;
    private Scanner input;
    int choice;

    public UpdateBooks(BookDAO bookDAO, Scanner input) {
        this.bookDAO = bookDAO;
        this.input = input;
    }

    @Override
    public void start(Bookkeeper user) {

        List<Book> books = bookDAO.getAllBooks();

        if (books.isEmpty()) {
            System.out.println("No books available to update.");
            return;
        }

        displayBooks(books);

        try {
            System.out.print("\nSelect a book to update (0 to cancel): ");
            choice = Integer.parseInt(input.nextLine());

            if (choice == 0) {
                System.out.println("Update cancelled.");
                return;
            }

            if (choice < 1 || choice > books.size()) {
                System.out.println("Invalid selection.");
                return;
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
            return;
        }

        Book selectedBook = books.get(choice - 1);

        System.out.println("\nSelected Book: " + selectedBook.getTitle());

        System.out.println("\n========== UPDATE BOOK ==========");
        System.out.println("1. Update Title");
        System.out.println("2. Update Author");
        System.out.println("3. Update Total Copies");
        System.out.println("4. Update All Details");
        System.out.println("0. Cancel");

        try {
            System.out.print("\nSelect an option: ");
            choice = Integer.parseInt(input.nextLine());

            if (choice == 1) {
                updateTitle(selectedBook, input);

            } else if (choice == 2) {
                updateAuthor(selectedBook, input);

            } else if (choice == 3) {
                updateCopies(selectedBook, input);

            } else if (choice == 4) {
                updateAllDetails(selectedBook, input);

            } else if (choice == 0) {
                System.out.println("Update cancelled.");

            } else {
                System.out.println("Invalid selection.");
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

        System.out.println("----------------------------------------------------------------------");

        for (int i = 0; i < books.size(); i++) {

            Book book = books.get(i);

            System.out.printf("%-5d %-23s %-21s %8d %12d%n",
                    i + 1,
                    book.getTitle(),
                    book.getAuthor(),
                    book.getTotalCopies(),
                    book.getAvailableCopies());
        }

        System.out.println("\n0. Cancel");
    }

    private void saveChanges(int success) {

        if (success > 0) {
            System.out.println("Book details updated successfully.");

        } else if (success == 0) {
            System.out.println("Update unsuccessful. The book may have borrowed copies or may not exist.");

        } else {
            System.out.println("Unable to update book details.");
        }
    }

    private void updateTitle(Book book, Scanner input) {

        System.out.print("Enter new title: ");
        String title = input.nextLine().trim();

        if (title.isEmpty()) {
            System.out.println("Title cannot be empty.");
            return;
        }
        int success = bookDAO.updateBookTitle(book.getBookID(), title);
        saveChanges(success);
    }

    private void updateAuthor(Book book, Scanner input) {

        System.out.print("Enter new author: ");
        String author = input.nextLine().trim();

        if (author.isEmpty()) {
            System.out.println("Author cannot be empty.");
            return;
        }
        int success = bookDAO.updateBookAuthor(book.getBookID(), author);
        saveChanges(success);
    }

    private void updateCopies(Book book, Scanner input) {

        try {
            System.out.print("Enter new total copies: ");
            int totalCopies = Integer.parseInt(input.nextLine());

            int borrowedCopies = book.getTotalCopies() - book.getAvailableCopies();

            if (totalCopies < 0) {
                System.out.println("Total copies cannot be negative.");
                return;
            }

            if (totalCopies < borrowedCopies) {
                System.out.println(
                        "Total copies cannot be less than currently borrowed copies."
                );
                return;
            }

            int availableCopies = totalCopies - borrowedCopies;

            int success = bookDAO.updateBookCopies(book.getBookID(), totalCopies, availableCopies);

            saveChanges(success);

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }

    private void updateAllDetails(Book book, Scanner input) {

        System.out.print("Enter new title: ");
        String title = input.nextLine().trim();

        System.out.print("Enter new author: ");
        String author = input.nextLine().trim();

        if (title.isEmpty() || author.isEmpty()) {
            System.out.println("Title and author cannot be empty.");
            return;
        }

        try {
            System.out.print("Enter new total copies: ");
            int totalCopies = Integer.parseInt(input.nextLine());

            int borrowedCopies
                    = book.getTotalCopies() - book.getAvailableCopies();

            if (totalCopies < 0 || totalCopies < borrowedCopies) {
                System.out.println(
                        "Invalid total copies. Check the number of borrowed copies."
                );
                return;
            }

            book.setTitle(title);
            book.setAuthor(author);
            book.setTotalCopies(totalCopies);
            book.setAvailableCopies(totalCopies - borrowedCopies);

            int succes = bookDAO.updateBook(book);

            saveChanges(succes);

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }

    @Override
    public String toString() {
        return "Update Book Details";
    }
}
