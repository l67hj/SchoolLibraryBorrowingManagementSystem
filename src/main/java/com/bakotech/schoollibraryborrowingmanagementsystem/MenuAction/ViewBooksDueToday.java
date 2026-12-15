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
public class ViewBooksDueToday implements IBookkeeperAction {

    private final BorrowingDAO borrowingDAO;

    public ViewBooksDueToday(BorrowingDAO borrowingDAO) {
        this.borrowingDAO = borrowingDAO;
    }

    @Override
    public void start(Bookkeeper user) {

        System.out.println("\n========== BOOKS DUE TODAY ==========");

        try {
            List<Borrowing> borrowings = borrowingDAO.getBooksDueToday();

            if (borrowings.isEmpty()) {
                System.out.println("No books are due today.");
                return;
            }

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

            System.out.printf("%-12s %-12s %-10s %-18s%n",
                    "Borrow ID", "Student ID", "Book ID", "Expected Return");

            System.out.println("------------------------------------------------------------");

            for (int i = 0; i < borrowings.size(); i++) {

                Borrowing borrowing = borrowings.get(i);

                System.out.printf("%-12d %-12d %-10d %-18s%n",
                        borrowing.getBorrowingID(),
                        borrowing.getStudentID(),
                        borrowing.getBookID(),
                        borrowing.getExpectedReturnDate().format(formatter));
            }

        } catch (Exception e) {
            System.out.println("Unable to retrieve due books: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "View Books Due Today";
    }
}
