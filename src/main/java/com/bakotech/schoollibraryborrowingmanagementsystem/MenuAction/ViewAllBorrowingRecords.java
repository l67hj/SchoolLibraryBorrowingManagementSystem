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

/**
 *
 * @author USER
 */
public class ViewAllBorrowingRecords implements IBookkeeperAction {

    private final BorrowingDAO borrowingDAO;

    public ViewAllBorrowingRecords(BorrowingDAO borrowingDAO) {
        this.borrowingDAO = borrowingDAO;
    }

    @Override
    public void start(Bookkeeper user) {

        System.out.println("\n========== ALL BORROWING RECORDS ==========");

        try {

            List<Borrowing> borrowings = borrowingDAO.getAllBorrowings();

            if (borrowings.isEmpty()) {
                System.out.println("No borrowing records found.");
                return;
            }

            DateTimeFormatter formatter
                    = DateTimeFormatter.ofPattern("dd-MM-yyyy");

            System.out.printf("%-12s %-12s %-10s %-15s %-15s %-15s %-12s%n",
                    "Borrow ID", "Student ID", "Book ID",
                    "Borrow Date", "Expected", "Actual Return", "Status");

            System.out.println("------------------------------------------------------------------------------------------------");

            for (int i = 0; i < borrowings.size(); i++) {

                Borrowing borrowing = borrowings.get(i);

                String actualReturn = borrowing.getActualReturnDate() == null
                        ? "Not returned"
                        : borrowing.getActualReturnDate().format(formatter);

                System.out.printf("%-12d %-12d %-10d %-15s %-15s %-15s %-12s%n",
                        borrowing.getBorrowingID(),
                        borrowing.getStudentID(),
                        borrowing.getBookID(),
                        borrowing.getBorrowingDate().format(formatter),
                        borrowing.getExpectedReturnDate().format(formatter),
                        actualReturn,
                        borrowing.getStatus());
            }

        } catch (Exception e) {
            System.out.println("Unable to retrieve borrowing records: "
                    + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "View All Borrowing Records";
    }
}
