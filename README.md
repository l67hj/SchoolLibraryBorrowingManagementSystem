## Project Title

# School Library Borrowing Management System

Student Name: Abdulganiyu Rukayat Bako

Student ID: Student1622862

## Default Login Credentials

Username: Admin

Password: bookkeeper0808

## Project Description

The School Library Borrowing Management System is a Java console-based application developed to manage book records, student registrations and book borrowing activities in a school library.

The application uses Microsoft SQL Server as its database and JDBC to establish communication between the Java application and the database.

Bookkeepers must log in with their registered credentials before accessing the library management menu. After successful authentication, they can manage books, register and view students, process book borrowing and returns, and access borrowing records and reports.

The application uses Object-Oriented Programming principles, the DAO design pattern, input validation and database operations to support the management of library activities.

## Database Setup

The application uses Microsoft SQL Server as its database.

Follow these steps to create and configure the database:

1. Open SQL Server Management Studio (SSMS).
2. Connect to your SQL Server instance.
3. Open the provided database.sql file.
4. Execute the script.
5. The script creates the SchoolLibrarySystem database and its four tables:
   Bookkeeper
   Books
   Students
   Borrowings
6. It also inserts a default bookkeeper account and sample book and student records.

Make sure the database is created successfully before running the Java application.

## JDBC Connection Configuration

The application uses the Microsoft SQL Server JDBC Driver to connect Java to the database.

Database connection settings are stored in a file named config.properties. The DBConnectionServer class loads these settings when the application starts.

## Database Operations and DAO Structure

The application uses the Data Access Object (DAO) design pattern to separate database operations from the application's menu and business logic.

The following DAO classes are implemented:
     BookkeeperDAO: Retrieves bookkeeper account information using the username supplied during login.
     BookDAO: Handles book creation, retrieval, searching by title or author, updating book details and deleting book records.
     StudentDAO: Handles student registration, checks whether a student exists and retrieves registered student records.
     BorrowingDAO: Handles book borrowing, book returns, borrowing record retrieval, due-today reports, overdue reports and individual student borrowing history.

## Borrowing Management
When a book is borrowed, the application validates the borrowing dates, confirms that the student exists, checks for overdue borrowing records and verifies that copies of the selected book are available.

The expected return date must be within 30 days of the borrowing date. Students with overdue, unreturned books are prevented from borrowing additional books, and updates.

The available book quantity is reduced when a borrowing is successfully recorded.

## Book Return Management

When a book is returned, the application checks the borrowing record to ensure it is still active. It then updates the actual return date and borrowing status and increases the available book quantity.

## Database Transactions

Database transactions are implemented for borrowing and returning books. This ensures that related database changes are committed together. If an operation fails, the transaction is rolled back to prevent incomplete updates.

## Borrowing Reports

The application provides the following borrowing reports:
 All borrowing records.
 Books due for return today.
 Overdue books.
 Individual student borrowing history.

Overdue records are identified by comparing the expected return date with the current database date while the borrowing status is still BORROWED.

## Borrowing Books
The BorrowBook class manages the process of borrowing books. Before a borrowing record is created, the application checks whether the student is registered and whether the selected book has available copies.
If a student is not registered, the bookkeeper is given the option to register the student before continuing.
The application records the borrowing date using Java's LocalDate API and allows a maximum borrowing period of 30 days. The expected return date must not be earlier than the borrowing date or more than 30 days after it.
Before saving, the application displays the borrowing details and requests confirmation.

## Returning Books

The ReturnBook class handles book returns. It verifies the borrowing record, checks that the book has not already been returned, and displays the borrowing details before requesting confirmation.

The application also checks whether a book is overdue and calculates the number of days overdue. Once the return is confirmed, the borrowing record is updated and the available book copies are adjusted.

The application provides the following borrowing reports:

  All Borrowing Records: Displays borrowing IDs, student IDs, book IDs, borrowing dates, expected return dates, actual return dates, and borrowing statuses.
  
  Books Due Today: Displays books whose expected return date is the current date.

The reports retrieve their information from the database through BorrowingDAO.

## Overdue Books Report

The ViewOverdueBooks class allows the bookkeeper to view all borrowing records that have passed their expected return dates and have not yet been returned.

The application retrieves overdue records through BorrowingDAO and uses Java's LocalDate and ChronoUnit APIs to calculate the number of days each book is overdue.

The report displays the borrowing ID, student ID, book ID, expected return date, and days overdue.

## PLEASE NOTE THAT EVEN IF THE BOOKID IS BK0001 OR STUDENTID IS STD001 WHEN INSERTING THEIR ID MAKE SURE YOU'RE USING THE ID PROVIDED IN THE MSQL e.g 1,2,3...........

## Menu Action Interface

The application uses the IBookkeeperAction interface to organize its menu operations.

The interface defines a start(Bookkeeper keeper) method, which must be implemented by every menu action class.

This approach allows different operations, such as managing books, registering students, borrowing books, and viewing reports, to follow a common structure while maintaining their individual functionality.

It also makes menu navigation easier to organize and extend without relying on switch statements.

## Student Borrowing History

The ViewStudentBorrowingHistory class allows the bookkeeper to retrieve and view the borrowing history of an individual student using their student ID.

The report displays each borrowing record, including the borrowing ID, book ID, borrowing date, expected return date, actual return date, and status.

It also provides a summary showing:

  Total books borrowed.
  Books currently borrowed.
  Number of late returns.

The application uses this information to help the bookkeeper monitor individual student borrowing activities.

## Model Classes and Object-Oriented Programming

The application uses model classes to represent the main entities in the school library system. These classes organize the data used by the application and provide constructors, getters, and setters for accessing and modifying object properties.

The model classes include:

    Book: Represents library books, including their titles, authors, total copies, and available copies.
    Bookkeeper: Represents the authenticated bookkeeper and stores the username, password hash, and account creation date.
    Student: Represents registered students and stores their personal registration details.
    Borrowing: Represents borrowing transactions, including the student and book IDs, borrowing dates, return dates, and borrowing status.

The project applies object-oriented programming principles through the use of classes, private fields, constructors, encapsulation, getters, and setters.

Java's Date and Time API is used through LocalDate and LocalDateTime to manage borrowing, return, and registration dates.