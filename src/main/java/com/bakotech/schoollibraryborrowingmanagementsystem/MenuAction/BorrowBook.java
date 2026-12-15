/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bakotech.schoollibraryborrowingmanagementsystem.MenuAction;

import com.bakotech.schoollibraryborrowingmanagementsystem.DAO.BookDAO;
import com.bakotech.schoollibraryborrowingmanagementsystem.DAO.BorrowingDAO;
import com.bakotech.schoollibraryborrowingmanagementsystem.DAO.StudentDAO;
import com.bakotech.schoollibraryborrowingmanagementsystem.Models.Book;
import com.bakotech.schoollibraryborrowingmanagementsystem.Models.Bookkeeper;
import com.bakotech.schoollibraryborrowingmanagementsystem.Models.Borrowing;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author USER
 */
public class BorrowBook implements IBookkeeperAction {

    private final BorrowingDAO borrowingDAO;
    private final BookDAO bookDAO;
    private final StudentDAO studentDAO;
    private final Scanner input;

    public BorrowBook(BorrowingDAO borrowingDAO, BookDAO bookDAO,
            StudentDAO studentDAO, Scanner input) {

        this.borrowingDAO = borrowingDAO;
        this.bookDAO = bookDAO;
        this.studentDAO = studentDAO;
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

        System.out.println("\n========== BORROW A BOOK ==========");

        int studentID;

        try {
            System.out.print("Enter Student ID (e.g. STD0001): ");
            studentID = extractID(input.nextLine(), "STD");

            if (studentID <= 0) {
                System.out.println("Invalid Student ID.");
                return;
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid Student ID, e.g. STD0001.");
            return;
        }

        if (!studentDAO.studentExists(studentID)) {

            System.out.println("Student not found.");

            System.out.print("Would you like to register this student? (Y/N): ");
            String answer = input.nextLine().trim();

            if (!answer.equalsIgnoreCase("Y")) {
                System.out.println("Borrowing cancelled.");
                return;
            }

            RegisterStudent registerStudent = new RegisterStudent(studentDAO, input);
            registerStudent.start(user);

            System.out.print("\nEnter the Student ID to continue: ");

            try {
                studentID = extractID(input.nextLine(), "STD");

                if (studentID <= 0 || !studentDAO.studentExists(studentID)) {
                    System.out.println("Student ID not found. Borrowing cancelled.");
                    return;
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid Student ID. Borrowing cancelled.");
                return;
            }
        }

        List<Book> books = bookDAO.getAllBooks();

        System.out.println("\n========== AVAILABLE BOOKS ==========");

        System.out.printf("%-10s %-30s %-25s %-15s%n",
                "Book ID", "Title", "Author", "Available");

        System.out.println("--------------------------------------------------------------------------");

        int availableBookCount = 0;

        for (int i = 0; i < books.size(); i++) {

            Book book = books.get(i);

            if (book.getAvailableCopies() > 0) {
                System.out.printf("%-10s %-30s %-25s %-15d%n",
                        String.format("BK%03d", book.getBookID()),
                        book.getTitle(),
                        book.getAuthor(),
                        book.getAvailableCopies());

                availableBookCount++;
            }
        }

        if (availableBookCount == 0) {
            System.out.println("No books are currently available.");
            return;
        }

        int bookID;

        try {
            System.out.print("\nEnter Book ID to borrow (e.g. BK001): ");
            bookID = extractID(input.nextLine(), "BK");

            if (bookID <= 0) {
                System.out.println("Invalid Book ID.");
                return;
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid Book ID, e.g. BK001.");
            return;
        }

        Book selectedBook = bookDAO.getBookById(bookID);

        if (selectedBook == null || selectedBook.getAvailableCopies() <= 0) {
            System.out.println("Book not found or no copies available.");
            return;
        }

        LocalDate borrowingDate = LocalDate.now();
        LocalDate expectedReturnDate;

        System.out.println("\nBorrowing Date: " + borrowingDate);
        System.out.println("Maximum borrowing period: 30 days.");
        System.out.println("Enter date in this format: dd-MM-yyyy");

        try {
            System.out.print("Expected Return Date: ");

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            expectedReturnDate = LocalDate.parse(input.nextLine().trim(), formatter);

            if (expectedReturnDate.isBefore(borrowingDate)) {
                System.out.println("Return date cannot be before today.");
                return;
            }

            if (expectedReturnDate.isAfter(borrowingDate.plusDays(30))) {
                System.out.println("Return date cannot be more than 30 days.");
                return;
            }

        } catch (DateTimeParseException e) {
            System.out.println("Invalid date. Please use dd-MM-yyyy.");
            return;
        }

        System.out.println("\n========== BORROWING DETAILS ==========");
        System.out.println("Student ID: " + String.format("STD%04d", studentID));
        System.out.println("Book ID: " + String.format("BK%03d", selectedBook.getBookID()));
        System.out.println("Book Title: " + selectedBook.getTitle());
        System.out.println("Author: " + selectedBook.getAuthor());
        System.out.println("Borrowing Date: " + borrowingDate);
        System.out.println("Expected Return Date: " + expectedReturnDate);

        System.out.print("\nConfirm borrowing? (Y/N): ");
        String confirmation = input.nextLine().trim();

        if (!confirmation.equalsIgnoreCase("Y")) {
            System.out.println("Borrowing cancelled.");
            return;
        }

        Borrowing borrowing = new Borrowing(
                studentID,
                bookID,
                borrowingDate,
                expectedReturnDate
        );

        try {
            int borrowingID = borrowingDAO.borrowBook(borrowing);

            System.out.println("\nBook borrowed successfully!");
            System.out.println("Borrowing ID: " + String.format("BR%04d", borrowingID));
            System.out.println("Book Title: " + selectedBook.getTitle());
            System.out.println("Expected Return Date: " + expectedReturnDate);

        } catch (Exception e) {
            System.out.println("\nUnable to borrow book: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "Borrow a Book";
    }
}
