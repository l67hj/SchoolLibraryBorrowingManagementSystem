/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bakotech.schoollibraryborrowingmanagementsystem.MenuAction;

import com.bakotech.schoollibraryborrowingmanagementsystem.DAO.BookDAO;
import com.bakotech.schoollibraryborrowingmanagementsystem.Models.Book;
import com.bakotech.schoollibraryborrowingmanagementsystem.Models.Bookkeeper;
import java.util.List;

/**
 *
 * @author USER
 */
public class ViewBooks implements IBookkeeperAction {

    private BookDAO bookDAO;

    public ViewBooks(BookDAO bookDAO) {
        this.bookDAO = bookDAO;
    }

    @Override
    public void start(Bookkeeper user) {

        List<Book> books = bookDAO.getAllBooks();

        if (books.isEmpty()) {
            System.out.println("\nNo books available.");
            return;
        }

        System.out.println("\n==============================================================");
        System.out.println("                       ALL BOOKS");
        System.out.println("==============================================================");

        System.out.printf("%-5s %-23s %-21s %8s %12s%n",
                "BOOK ID", "TITLE", "AUTHOR", "TOTAL", "AVAILABLE");

        System.out.println("------------------------------------------------------------------------");

        for (int i = 0; i < books.size(); i++) {

            Book book = books.get(i);

            System.out.printf("%-10s %-25s %-25s %-10d %-10d%n",
                    String.format("BK%03d", book.getBookID()),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getTotalCopies(),
                    book.getAvailableCopies());
        }

    }

    @Override
    public String toString() {
        return "View All Books";
    }
}
