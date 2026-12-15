/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bakotech.schoollibraryborrowingmanagementsystem.MenuAction;

import com.bakotech.schoollibraryborrowingmanagementsystem.DAO.BorrowingDAO;
import com.bakotech.schoollibraryborrowingmanagementsystem.Models.Bookkeeper;
import com.bakotech.schoollibraryborrowingmanagementsystem.Models.Borrowing;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author USER
 */
public class ViewStudentBorrowingHistory implements IBookkeeperAction {

    private final BorrowingDAO borrowingDAO;
    private final Scanner input;

    public ViewStudentBorrowingHistory(BorrowingDAO borrowingDAO, Scanner input) {
        this.borrowingDAO = borrowingDAO;
        this.input = input;
    }

    @Override
    public void start(Bookkeeper user) {

        System.out.println("\n========== STUDENT BORROWING HISTORY ==========");

        try {
            System.out.print("Enter Student ID: ");
            int studentID = Integer.parseInt(input.nextLine().trim());

            if (studentID <= 0) {
                System.out.println("Invalid Student ID.");
                return;
            }

            List<Borrowing> borrowings
                    = borrowingDAO.getBorrowingsByStudentID(studentID);

            if (borrowings.isEmpty()) {
                System.out.println("No borrowing history found for this student.");
                return;
            }

            int totalBorrowed = borrowings.size();
            int currentlyBorrowed = 0;
            int lateReturns = 0;

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

            System.out.printf("%-12s %-10s %-15s %-15s %-15s %-12s%n",
                    "Borrow ID", "Book ID", "Borrow Date",
                    "Expected", "Actual Return", "Status");

            System.out.println("--------------------------------------------------------------------------");

            for (int i = 0; i < borrowings.size(); i++) {

                Borrowing borrowing = borrowings.get(i);

                if (borrowing.getStatus().equalsIgnoreCase("BORROWED")) {
                    currentlyBorrowed++;
                }

                if (borrowing.getStatus().equalsIgnoreCase("RETURNED")
                        && borrowing.getActualReturnDate() != null
                        && borrowing.getActualReturnDate()
                                .isAfter(borrowing.getExpectedReturnDate())) {
                    lateReturns++;
                }

                String actualReturn
                        = borrowing.getActualReturnDate() == null
                        ? "Not returned"
                        : borrowing.getActualReturnDate().format(formatter);

                System.out.printf("%-12d %-10d %-15s %-15s %-15s %-12s%n",
                        borrowing.getBorrowingID(),
                        borrowing.getBookID(),
                        borrowing.getBorrowingDate().format(formatter),
                        borrowing.getExpectedReturnDate().format(formatter),
                        actualReturn,
                        borrowing.getStatus());
            }

            System.out.println("\n========== BORROWING SUMMARY ==========");
            System.out.println("Student ID: " + studentID);
            System.out.println("Total Books Borrowed: " + totalBorrowed);
            System.out.println("Currently Borrowed: " + currentlyBorrowed);
            System.out.println("Late Returns: " + lateReturns);

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid Student ID.");
        } catch (Exception e) {
            System.out.println("Unable to retrieve student history: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "View Student Borrowing History";
    }
}
