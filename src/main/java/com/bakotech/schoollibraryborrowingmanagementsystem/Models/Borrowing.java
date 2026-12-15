/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bakotech.schoollibraryborrowingmanagementsystem.Models;

import java.time.LocalDate;

/**
 *
 * @author USER
 */
public class Borrowing {
    private int borrowingID;
    private int studentID;
    private int bookID;
    private LocalDate borrowingDate;
    private LocalDate expectedReturnDate;
    private LocalDate actualReturnDate;
    private String status;

    public Borrowing() {
    }

    public Borrowing(int borrowingID, int studentID, int bookID, LocalDate borrowingDate, LocalDate expectedReturnDate, LocalDate actualReturnDate, String status) {
        this.borrowingID = borrowingID;
        this.studentID = studentID;
        this.bookID = bookID;
        this.borrowingDate = borrowingDate;
        this.expectedReturnDate = expectedReturnDate;
        this.actualReturnDate = actualReturnDate;
        this.status = status;
    }
    public Borrowing(int studentID, int bookID,LocalDate borrowingDate, LocalDate expectedReturnDate) {

    this.studentID = studentID;
    this.bookID = bookID;
    this.borrowingDate = borrowingDate;
    this.expectedReturnDate = expectedReturnDate;
    this.status = "BORROWED";
}

    public int getBorrowingID() {
        return borrowingID;
    }

    public void setBorrowingID(int borrowingID) {
        this.borrowingID = borrowingID;
    }

    public int getStudentID() {
        return studentID;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public int getBookID() {
        return bookID;
    }

    public void setBookID(int bookID) {
        this.bookID = bookID;
    }

    public LocalDate getBorrowingDate() {
        return borrowingDate;
    }

    public void setBorrowingDate(LocalDate borrowingDate) {
        this.borrowingDate = borrowingDate;
    }

    public LocalDate getExpectedReturnDate() {
        return expectedReturnDate;
    }

    public void setExpectedReturnDate(LocalDate expectedReturnDate) {
        this.expectedReturnDate = expectedReturnDate;
    }

    public LocalDate getActualReturnDate() {
        return actualReturnDate;
    }

    public void setActualReturnDate(LocalDate actualReturnDate) {
        this.actualReturnDate = actualReturnDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    
}
