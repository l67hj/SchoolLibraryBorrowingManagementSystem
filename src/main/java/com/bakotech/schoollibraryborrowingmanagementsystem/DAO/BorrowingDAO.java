/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bakotech.schoollibraryborrowingmanagementsystem.DAO;

import com.bakotech.schoollibraryborrowingmanagementsystem.Models.Borrowing;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author USER
 */
public class BorrowingDAO {

    private final Connection connection;

    public BorrowingDAO(Connection connection) {
        this.connection = connection;
    }

    public int borrowBook(Borrowing borrowing) throws SQLException {

        boolean previousAutoCommit = connection.getAutoCommit();

        try {
            connection.setAutoCommit(false);

            LocalDate borrowingDate = borrowing.getBorrowingDate();
            LocalDate expectedReturnDate = borrowing.getExpectedReturnDate();

            if (borrowingDate == null || expectedReturnDate == null) {
                throw new SQLException("Borrowing date and expected return date are required.");
            }

            if (expectedReturnDate.isBefore(borrowingDate)
                    || expectedReturnDate.isAfter(borrowingDate.plusDays(30))) {
                throw new SQLException("Return date must be within 30 days of borrowing.");
            }

            String studentSQL = "SELECT StudentID FROM Students WHERE StudentID = ?";

            try (PreparedStatement ps = connection.prepareStatement(studentSQL)) {
                ps.setInt(1, borrowing.getStudentID());

                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        throw new SQLException("Student ID does not exist.");
                    }
                }
            }

            String overdueSQL = """
                SELECT COUNT(*)
                FROM Borrowings
                WHERE StudentID = ?
                AND Status = 'BORROWED'
                AND ExpectedReturnDate < CAST(GETDATE() AS DATE)
                """;

            try (PreparedStatement ps = connection.prepareStatement(overdueSQL)) {
                ps.setInt(1, borrowing.getStudentID());

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next() && rs.getInt(1) > 0) {
                        throw new SQLException(
                                "This student has an overdue book and cannot borrow another book."
                        );
                    }
                }
            }

            String updateBookSQL = """
                UPDATE Books
                SET AvailableCopies = AvailableCopies - 1
                WHERE BookID = ?
                AND AvailableCopies > 0
                """;

            try (PreparedStatement ps = connection.prepareStatement(updateBookSQL)) {
                ps.setInt(1, borrowing.getBookID());

                int rowsUpdated = ps.executeUpdate();

                if (rowsUpdated == 0) {
                    throw new SQLException(
                            "Book does not exist or has no available copies."
                    );
                }
            }

            String insertSQL = """
                INSERT INTO Borrowings
                (StudentID, BookID, BorrowingDate, ExpectedReturnDate, Status)
                VALUES (?, ?, ?, ?, 'BORROWED')
                """;

            int borrowingID;

            try (PreparedStatement ps = connection.prepareStatement(
                    insertSQL, Statement.RETURN_GENERATED_KEYS)) {

                ps.setInt(1, borrowing.getStudentID());
                ps.setInt(2, borrowing.getBookID());
                ps.setDate(3, Date.valueOf(borrowingDate));
                ps.setDate(4, Date.valueOf(expectedReturnDate));

                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        borrowingID = rs.getInt(1);
                    } else {
                        throw new SQLException("Could not generate Borrowing ID.");
                    }
                }
            }

            connection.commit();

            borrowing.setBorrowingID(borrowingID);

            return borrowingID;

        } catch (SQLException e) {
            connection.rollback();
            throw e;

        } finally {
            connection.setAutoCommit(previousAutoCommit);
        }
    }

    public Borrowing getBorrowingByID(int borrowingID) throws SQLException {

        String sql = """
        SELECT BorrowingID, StudentID, BookID,
               BorrowingDate, ExpectedReturnDate,
               ActualReturnDate, Status
        FROM Borrowings
        WHERE BorrowingID = ?
        """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, borrowingID);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new Borrowing(
                            rs.getInt("BorrowingID"),
                            rs.getInt("StudentID"),
                            rs.getInt("BookID"),
                            rs.getDate("BorrowingDate").toLocalDate(),
                            rs.getDate("ExpectedReturnDate").toLocalDate(),
                            rs.getDate("ActualReturnDate") == null
                            ? null
                            : rs.getDate("ActualReturnDate").toLocalDate(),
                            rs.getString("Status")
                    );
                }
            }
        }

        return null;
    }

    public void returnBook(int borrowingID) throws SQLException {

        boolean previousAutoCommit = connection.getAutoCommit();

        try {
            connection.setAutoCommit(false);

            String checkSQL = """
            SELECT BookID
            FROM Borrowings WITH (UPDLOCK, ROWLOCK)
            WHERE BorrowingID = ?
            AND Status = 'BORROWED'
            """;

            int bookID;

            try (PreparedStatement ps = connection.prepareStatement(checkSQL)) {
                ps.setInt(1, borrowingID);

                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        throw new SQLException(
                                "Borrowing record does not exist or has already been returned."
                        );
                    }

                    bookID = rs.getInt("BookID");
                }
            }

            String updateBorrowingSQL = """
            UPDATE Borrowings
            SET ActualReturnDate = CAST(GETDATE() AS DATE),
                Status = 'RETURNED'
            WHERE BorrowingID = ?
            AND Status = 'BORROWED'
            """;

            try (PreparedStatement ps = connection.prepareStatement(updateBorrowingSQL)) {
                ps.setInt(1, borrowingID);

                if (ps.executeUpdate() == 0) {
                    throw new SQLException("Could not update borrowing record.");
                }
            }

            String updateBookSQL = """
            UPDATE Books
            SET AvailableCopies = AvailableCopies + 1
            WHERE BookID = ?
            AND AvailableCopies < TotalCopies
            """;

            try (PreparedStatement ps = connection.prepareStatement(updateBookSQL)) {
                ps.setInt(1, bookID);

                if (ps.executeUpdate() == 0) {
                    throw new SQLException("Could not update available book copies.");
                }
            }

            connection.commit();

        } catch (SQLException e) {
            connection.rollback();
            throw e;

        } finally {
            connection.setAutoCommit(previousAutoCommit);
        }
    }

    public List<Borrowing> getAllBorrowings() throws SQLException {

        List<Borrowing> borrowings = new ArrayList<>();

        String sql = """
        SELECT BorrowingID, StudentID, BookID,
               BorrowingDate, ExpectedReturnDate,
               ActualReturnDate, Status
        FROM Borrowings
        ORDER BY BorrowingID DESC
        """;

        try (PreparedStatement ps = connection.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Borrowing borrowing = new Borrowing(
                        rs.getInt("BorrowingID"),
                        rs.getInt("StudentID"),
                        rs.getInt("BookID"),
                        rs.getDate("BorrowingDate").toLocalDate(),
                        rs.getDate("ExpectedReturnDate").toLocalDate(),
                        rs.getDate("ActualReturnDate") == null
                        ? null
                        : rs.getDate("ActualReturnDate").toLocalDate(),
                        rs.getString("Status")
                );

                borrowings.add(borrowing);
            }
        }

        return borrowings;
    }

    public List<Borrowing> getBooksDueToday() throws SQLException {

        List<Borrowing> borrowings = new ArrayList<>();

        String sql = """
        SELECT BorrowingID, StudentID, BookID,
               BorrowingDate, ExpectedReturnDate,
               ActualReturnDate, Status
        FROM Borrowings
        WHERE Status = 'BORROWED'
        AND ExpectedReturnDate = CAST(GETDATE() AS DATE)
        """;

        try (PreparedStatement ps = connection.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Borrowing borrowing = new Borrowing(
                        rs.getInt("BorrowingID"),
                        rs.getInt("StudentID"),
                        rs.getInt("BookID"),
                        rs.getDate("BorrowingDate").toLocalDate(),
                        rs.getDate("ExpectedReturnDate").toLocalDate(),
                        rs.getDate("ActualReturnDate") == null ? null
                        : rs.getDate("ActualReturnDate").toLocalDate(),
                        rs.getString("Status")
                );

                borrowings.add(borrowing);
            }
        }

        return borrowings;
    }

    public List<Borrowing> getOverdueBorrowings() throws SQLException {

        List<Borrowing> borrowings = new ArrayList<>();

        String sql = """
        SELECT BorrowingID, StudentID, BookID,
               BorrowingDate, ExpectedReturnDate,
               ActualReturnDate, Status
        FROM Borrowings
        WHERE Status = 'BORROWED'
        AND ExpectedReturnDate < CAST(GETDATE() AS DATE)
        ORDER BY ExpectedReturnDate
        """;

        try (PreparedStatement ps = connection.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Borrowing borrowing = new Borrowing(
                        rs.getInt("BorrowingID"),
                        rs.getInt("StudentID"),
                        rs.getInt("BookID"),
                        rs.getDate("BorrowingDate").toLocalDate(),
                        rs.getDate("ExpectedReturnDate").toLocalDate(),
                        rs.getDate("ActualReturnDate") == null ? null
                        : rs.getDate("ActualReturnDate").toLocalDate(),
                        rs.getString("Status")
                );

                borrowings.add(borrowing);
            }
        }

        return borrowings;
    }

    public List<Borrowing> getBorrowingsByStudentID(int studentID)
            throws SQLException {

        List<Borrowing> borrowings = new ArrayList<>();

        String sql = """
        SELECT BorrowingID, StudentID, BookID,
               BorrowingDate, ExpectedReturnDate,
               ActualReturnDate, Status
        FROM Borrowings
        WHERE StudentID = ?
        ORDER BY BorrowingDate DESC
        """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, studentID);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    Borrowing borrowing = new Borrowing(
                            rs.getInt("BorrowingID"),
                            rs.getInt("StudentID"),
                            rs.getInt("BookID"),
                            rs.getDate("BorrowingDate").toLocalDate(),
                            rs.getDate("ExpectedReturnDate").toLocalDate(),
                            rs.getDate("ActualReturnDate") == null ? null
                            : rs.getDate("ActualReturnDate").toLocalDate(),
                            rs.getString("Status")
                    );

                    borrowings.add(borrowing);
                }
            }
        }

        return borrowings;
    }

}
