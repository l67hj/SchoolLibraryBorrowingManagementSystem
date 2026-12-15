CREATE DATABASE SchoolLibrarySystem;

CREATE TABLE Bookkeeper (
    ID INT IDENTITY(1,1) PRIMARY KEY,
    Username NVARCHAR(50) NOT NULL UNIQUE,
    PasswordHash NVARCHAR(60) NOT NULL,
    DateCreated DATETIME2 DEFAULT SYSDATETIME(),

    CHECK (LEN(LTRIM(RTRIM(Username))) > 0)
);

INSERT INTO Bookkeeper (Username, PasswordHash)
VALUES ('Admin', '$2a$12$8XDvSArY2iNkRE71AqZ3NuuvX6vl8H6Tqrk/ZbZGjonS9qZ3pOa1C');

SELECT * FROM Bookkeeper;

CREATE TABLE Books (
    BookID INT IDENTITY(1,1) PRIMARY KEY,
    Title NVARCHAR(200) NOT NULL,
    Author NVARCHAR(120) NOT NULL,
    TotalCopies INT NOT NULL,
    AvailableCopies INT NOT NULL,

    CHECK (TotalCopies >= 0),
    CHECK (AvailableCopies >= 0),
    CHECK (AvailableCopies <= TotalCopies),
    CHECK (LEN(LTRIM(RTRIM(Title))) > 0),
    CHECK (LEN(LTRIM(RTRIM(Author))) > 0)
);

INSERT INTO Books (Title, Author, TotalCopies, AvailableCopies)
VALUES
('Java', 'James Gosling', 10, 10),
('C-Sharp', 'Anders Hejlsberg', 8, 8),
('Othello', 'William Shakespeare', 9, 9),
('C-Programming', 'Dennis Ritchie', 5, 5);

SELECT * FROM Books;


CREATE TABLE Students (
    StudentID INT IDENTITY(1,1) PRIMARY KEY,
    FullName NVARCHAR(120) NOT NULL,
    Course NVARCHAR(100) NOT NULL,
    PhoneNumber NVARCHAR(20) NOT NULL,
    DateRegistered DATETIME2 NOT NULL DEFAULT SYSDATETIME(),

    CONSTRAINT CK_Students_FullName
        CHECK (LEN(LTRIM(RTRIM(FullName))) > 0),

    CONSTRAINT CK_Students_Course
        CHECK (LEN(LTRIM(RTRIM(Course))) > 0),

    CONSTRAINT CK_Students_PhoneNumber
        CHECK (LEN(LTRIM(RTRIM(PhoneNumber))) > 0)
);

INSERT INTO Students (FullName, Course, PhoneNumber)
VALUES
('Rose Marvelous', 'Computer Science', '09058673625'),
('David Okafor', 'Computer Science', '08040596832'),
('Rukayat Bako', 'Software Engineering', '08130658164');

SELECT * FROM Students;


CREATE TABLE Borrowings (
    BorrowingID INT IDENTITY(1,1) PRIMARY KEY,

    StudentID INT NOT NULL,
    BookID INT NOT NULL,

    BorrowingDate DATE NOT NULL
        DEFAULT CAST(GETDATE() AS DATE),

    ExpectedReturnDate DATE NOT NULL,

    ActualReturnDate DATE NULL,

    Status NVARCHAR(20) NOT NULL
        DEFAULT 'BORROWED',

    CONSTRAINT FK_Borrowings_Students
        FOREIGN KEY (StudentID)
        REFERENCES Students(StudentID),

    CONSTRAINT FK_Borrowings_Books
        FOREIGN KEY (BookID)
        REFERENCES Books(BookID),

    CONSTRAINT CK_Borrowings_ExpectedReturn
        CHECK (
            ExpectedReturnDate >= BorrowingDate
            AND ExpectedReturnDate <= DATEADD(DAY, 30, BorrowingDate)
        ),

    CONSTRAINT CK_Borrowings_ActualReturn
        CHECK (
            ActualReturnDate IS NULL
            OR ActualReturnDate >= BorrowingDate
        ),

    CONSTRAINT CK_Borrowings_Status
        CHECK (Status IN ('BORROWED', 'RETURNED')),

    CONSTRAINT CK_Borrowings_ReturnStatus
        CHECK (
            (Status = 'BORROWED' AND ActualReturnDate IS NULL)
            OR
            (Status = 'RETURNED' AND ActualReturnDate IS NOT NULL)
        )
);

CREATE INDEX IX_Borrowings_BookID_Status ON Borrowings(BookID, Status);

CREATE INDEX IX_Borrowings_StudentID_Status ON Borrowings(StudentID, Status);


SELECT * FROM Borrowings;



