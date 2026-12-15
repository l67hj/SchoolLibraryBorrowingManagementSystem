/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bakotech.schoollibraryborrowingmanagementsystem.DAO;

/**
 *
 * @author USER
 */
import com.bakotech.schoollibraryborrowingmanagementsystem.Models.Book;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    private Connection cn;

    public BookDAO(Connection cn) {
        this.cn = cn;
    }

    public BookDAO() {
    }

    public int createBook(String title, String author, int totalCopies, int availableCopies) {
        try {
            String sql = "INSERT INTO Books " + "(Title, Author, TotalCopies, AvailableCopies) " + "VALUES (?, ?, ?, ?)";
            PreparedStatement pst = cn.prepareStatement(sql);
            pst.setString(1, title);
            pst.setString(2, author);
            pst.setInt(3, totalCopies);
            pst.setInt(4, availableCopies);

            return pst.executeUpdate();

        } catch (SQLException e) {

            System.err.println("Unable to create book: " + e.getMessage());
            return -1;
        }
    }

    public List<Book> getAllBooks() {

        List<Book> books = new ArrayList<>();

        String sql = "SELECT * FROM Books ORDER BY BookID";

        try (PreparedStatement pst = cn.prepareStatement(sql); ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                Book book = new Book();

                book.setBookID(rs.getInt("BookID"));
                book.setTitle(rs.getString("Title"));
                book.setAuthor(rs.getString("Author"));
                book.setTotalCopies(rs.getInt("TotalCopies"));
                book.setAvailableCopies(rs.getInt("AvailableCopies"));

                books.add(book);
            }

        } catch (SQLException e) {
            System.err.println("Unable to retrieve books: " + e.getMessage());
        }

        return books;
    }
    
    public List<Book> searchBooks(String keyword) {

    List<Book> books = new ArrayList<>();

    String sql = "SELECT * FROM Books "
            + "WHERE Title LIKE ? OR Author LIKE ? "
            + "ORDER BY Title";

    try (PreparedStatement pst = cn.prepareStatement(sql)) {

        pst.setString(1, "%" + keyword + "%");
        pst.setString(2, "%" + keyword + "%");

        try (ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                Book book = new Book();

                book.setBookID(rs.getInt("BookID"));
                book.setTitle(rs.getString("Title"));
                book.setAuthor(rs.getString("Author"));
                book.setTotalCopies(rs.getInt("TotalCopies"));
                book.setAvailableCopies(rs.getInt("AvailableCopies"));

                books.add(book);
            }
        }

    } catch (SQLException e) {
        System.err.println("Unable to search books: " + e.getMessage());
    }

    return books;
}
    
    public Book getBookById(int bookID) {

        String sql = "SELECT * FROM Books WHERE BookID = ?";

        try (PreparedStatement pst = cn.prepareStatement(sql)) {

            pst.setInt(1, bookID);

            try (ResultSet rs = pst.executeQuery()) {

                if (rs.next()) {

                    Book book = new Book();

                    book.setBookID(rs.getInt("BookID"));
                    book.setTitle(rs.getString("Title"));
                    book.setAuthor(rs.getString("Author"));
                    book.setTotalCopies(rs.getInt("TotalCopies"));
                    book.setAvailableCopies(rs.getInt("AvailableCopies"));

                    return book;
                }
            }

        } catch (SQLException e) {
            System.err.println("Unable to find book: " + e.getMessage());
        }

        return null;
    }

    public int updateBook(Book book) {
        
        String sql = "UPDATE Books SET "
        + "Title = ?, Author = ?, "
        + "TotalCopies = ?, AvailableCopies = ? "
        + "WHERE BookID = ? "
        + "AND ? >= (TotalCopies - AvailableCopies) "
        + "AND NOT EXISTS ("
        + "SELECT 1 FROM Borrowings "
        + "WHERE Borrowings.BookID = Books.BookID "
        + "AND Borrowings.Status = 'BORROWED')";

        try (PreparedStatement pst = cn.prepareStatement(sql)) {

            pst.setString(1, book.getTitle());
            pst.setString(2, book.getAuthor());
            pst.setInt(3, book.getTotalCopies());
            pst.setInt(4, book.getAvailableCopies());
            pst.setInt(5, book.getBookID());
            pst.setInt(6, book.getTotalCopies());

            return pst.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Unable to update book: " + e.getMessage());
            return -1;
        }
    }
    
    public int updateBookTitle(int bookID, String title) {

    String sql = "UPDATE Books SET Title = ? "
            + "WHERE BookID = ? "
            + "AND NOT EXISTS ("
            + "SELECT 1 FROM Borrowings "
            + "WHERE Borrowings.BookID = Books.BookID "
            + "AND Borrowings.Status = 'BORROWED')";

    try (PreparedStatement pst = cn.prepareStatement(sql)) {

        pst.setString(1, title);
        pst.setInt(2, bookID);

        return pst.executeUpdate();

    } catch (SQLException e) {
        System.err.println("Unable to update book title: " + e.getMessage());
        return -1;
    }
}
    
    public int updateBookAuthor(int bookID, String author) {

    String sql = "UPDATE Books SET Author = ? "
            + "WHERE BookID = ? "
            + "AND NOT EXISTS ("
            + "SELECT 1 FROM Borrowings "
            + "WHERE Borrowings.BookID = Books.BookID "
            + "AND Borrowings.Status = 'BORROWED')";

    try (PreparedStatement pst = cn.prepareStatement(sql)) {

        pst.setString(1, author);
        pst.setInt(2, bookID);

        return pst.executeUpdate();

    } catch (SQLException e) {
        System.err.println("Unable to update book author: " + e.getMessage());
        return -1;
    }
}

    public int updateBookCopies(int bookID, int totalCopies,
            int availableCopies) {

        String sql = "UPDATE Books SET "
                + "TotalCopies = ?, AvailableCopies = ? "
                + "WHERE BookID = ? "
                + "AND ? >= (TotalCopies - AvailableCopies)";

        try (PreparedStatement pst = cn.prepareStatement(sql)) {

            pst.setInt(1, totalCopies);
            pst.setInt(2, availableCopies);
            pst.setInt(3, bookID);
            pst.setInt(4, totalCopies);

            return pst.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Unable to update book copies: " + e.getMessage());
            return -1;
        }
    }

    public int deleteBook(int bookID) {

        String sql = "DELETE FROM Books "
                + "WHERE BookID = ? "
                + "AND NOT EXISTS ("
                + "SELECT 1 FROM Borrowings "
                + "WHERE Borrowings.BookID = Books.BookID "
                + "AND Borrowings.Status = 'BORROWED') ";

        try (PreparedStatement pst = cn.prepareStatement(sql)) {

            pst.setInt(1, bookID);

            return pst.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Unable to delete book: " + e.getMessage());
            return -1;
        }
    }

}
