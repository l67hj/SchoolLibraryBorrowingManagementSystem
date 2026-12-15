/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bakotech.schoollibraryborrowingmanagementsystem.MenuAction;

import com.bakotech.schoollibraryborrowingmanagementsystem.DAO.BorrowingDAO;
import com.bakotech.schoollibraryborrowingmanagementsystem.Models.Bookkeeper;
import com.bakotech.schoollibraryborrowingmanagementsystem.Models.Borrowing;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;

/**
 *
 * @author USER
 */
public class ViewOverdueBooks implements IBookkeeperAction {

    private final BorrowingDAO borrowingDAO;

    public ViewOverdueBooks(BorrowingDAO borrowingDAO) {
        this.borrowingDAO = borrowingDAO;
    }

    @Override
    public void start(Bookkeeper user) {

        System.out.println("\n========== OVERDUE BOOKS ==========");

        try {
            List<Borrowing> borrowings = borrowingDAO.getOverdueBorrowings();

            if (borrowings.isEmpty()) {
                System.out.println("There are no overdue books.");
                return;
            }

            DateTimeFormatter formatter
                    = DateTimeFormatter.ofPattern("dd-MM-yyyy");

            System.out.printf("%-12s %-12s %-10s %-18s %-15s%n",
                    "Borrow ID", "Student ID", "Book ID", "Expected Return", "Days Overdue");

            System.out.println("--------------------------------------------------------------------------");
            for (int i = 0; i < borrowings.size(); i++) {

                Borrowing borrowing = borrowings.get(i);
                long daysOverdue = ChronoUnit.DAYS.between(
                        borrowing.getExpectedReturnDate(),
                        LocalDate.now()
                );

                System.out.printf("%-12d %-12d %-10d %-18s %-15d%n",
                        borrowing.getBorrowingID(),
                        borrowing.getStudentID(),
                        borrowing.getBookID(),
                        borrowing.getExpectedReturnDate().format(formatter),
                        daysOverdue);
            }

        } catch (Exception e) {
            System.out.println("Unable to retrieve overdue books: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "View Overdue Books";
    }
}
