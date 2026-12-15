/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bakotech.schoollibraryborrowingmanagementsystem.MenuAction;

import com.bakotech.schoollibraryborrowingmanagementsystem.DAO.BookDAO;
import com.bakotech.schoollibraryborrowingmanagementsystem.DAO.BorrowingDAO;
import com.bakotech.schoollibraryborrowingmanagementsystem.Models.Book;
import com.bakotech.schoollibraryborrowingmanagementsystem.Models.Bookkeeper;
import com.bakotech.schoollibraryborrowingmanagementsystem.Models.Borrowing;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/**
 *
 * @author USER
 */
public class ReturnBook implements IBookkeeperAction {

    private final BorrowingDAO borrowingDAO;
    private final BookDAO bookDAO;
    private final Scanner input;

    public ReturnBook(BorrowingDAO borrowingDAO, BookDAO bookDAO,
            Scanner input) {

        this.borrowingDAO = borrowingDAO;
        this.bookDAO = bookDAO;
        this.input = input;
    }

    private int extractID(String value, String prefix) {
    value = value.trim().toUpperCase();

    if (!value.startsWith(prefix)) {
        throw new NumberFormatException();
    }

    return Integer.parseInt(value.substring(prefix.length()));
}
    
    @Override
    public void start(Bookkeeper user) {

        System.out.println("\n========== RETURN A BOOK ==========");

        int borrowingID;

        try {
            System.out.print("Enter Borrowing ID (e.g. BR0001): ");
            borrowingID = extractID(input.nextLine(), "BR");
            
            if (borrowingID <= 0) {
                System.out.println("Invalid Borrowing ID.");
                return;
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid Borrowing ID.");
            return;
        }

        try {
            Borrowing borrowing = borrowingDAO.getBorrowingByID(borrowingID);

            if (borrowing == null) {
                System.out.println("Borrowing record not found.");
                return;
            }

            if (!borrowing.getStatus().equalsIgnoreCase("BORROWED")) {
                System.out.println("This book has already been returned.");
                return;
            }

            Book book = bookDAO.getBookById(borrowing.getBookID());

            if (book == null) {
                System.out.println("Book details could not be found.");
                return;
            }

            System.out.println("\n========== BORROWING DETAILS ==========");
            System.out.println("Borrowing ID: " + String.format("BR%04d", borrowing.getBorrowingID()));

            System.out.println("Student ID: " + String.format("STD%04d", borrowing.getStudentID()));

            System.out.println("Book ID: " + String.format("BK%03d", borrowing.getBookID()));
            System.out.println("Book Title: " + book.getTitle());
            System.out.println("Author: " + book.getAuthor());
            System.out.println("Borrowing Date: " + borrowing.getBorrowingDate().format( DateTimeFormatter.ofPattern("dd-MM-yyyy")));
            System.out.println("Expected Return Date: " + borrowing.getExpectedReturnDate().format( DateTimeFormatter.ofPattern("dd-MM-yyyy")));

            LocalDate actualReturnDate = LocalDate.now();

            if (actualReturnDate.isAfter(borrowing.getExpectedReturnDate())) {
                System.out.println("\nWARNING: This book is overdue!");
                System.out.println("Days overdue: "
                        + java.time.temporal.ChronoUnit.DAYS.between(borrowing.getExpectedReturnDate(),  actualReturnDate));
            }

            System.out.print("\nConfirm book return? (Y/N): ");
            String confirmation = input.nextLine().trim();

            if (!confirmation.equalsIgnoreCase("Y")) {
                System.out.println("Book return cancelled.");
                return;
            }

            borrowingDAO.returnBook(borrowingID);

            System.out.println("\nBook returned successfully!");
            System.out.println("Book Title: " + book.getTitle());
            System.out.println("Actual Return Date: "  + actualReturnDate.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
            System.out.println("Available copies have been updated.");

        } catch (Exception e) {
            System.out.println("\nUnable to return book: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "Return a Book";
    }
}
