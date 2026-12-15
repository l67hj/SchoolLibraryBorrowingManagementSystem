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
public class SearchBooks implements IBookkeeperAction {

    private final BookDAO bookDAO;
    private final Scanner input;

    public SearchBooks(BookDAO bookDAO, Scanner input) {
        this.bookDAO = bookDAO;
        this.input = input;
    }

    @Override
    public void start(Bookkeeper keeper) {

        System.out.println("\n========== SEARCH BOOKS ==========");

        System.out.print("Enter book title or author: ");
        String keyword = input.nextLine().trim();

        if (keyword.isEmpty()) {
            System.out.println("Search keyword cannot be empty.");
            return;
        }

        List<Book> books = bookDAO.searchBooks(keyword);

        if (books.isEmpty()) {
            System.out.println("No books found matching your search.");
            return;
        }

        System.out.printf("%-10s %-30s %-25s %-15s %-15s%n",
                "Book ID", "Title", "Author", "Total Copies", "Available");

        System.out.println("--------------------------------------------------------------------------------");

        for (int i = 0; i < books.size(); i++) {

            Book book = books.get(i);

            System.out.printf("%-10d %-30s %-25s %-15d %-15d%n",
                    book.getBookID(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getTotalCopies(),
                    book.getAvailableCopies());
        }

        System.out.println("\nTotal books found: " + books.size());
    }

    @Override
    public String toString() {
        return "Search Books by Title or Author";
    }
}
