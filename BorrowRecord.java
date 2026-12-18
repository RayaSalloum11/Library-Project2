package com.mycompany.librarygui;

import java.time.LocalDate;

public class BorrowRecord {
    String studentId;
    String studentName;
    String isbn;
    LocalDate borrowDate;
    LocalDate returnDate;

    public BorrowRecord(String studentId, String studentName, String isbn) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.isbn = isbn;
        this.borrowDate = LocalDate.now();
        this.returnDate = borrowDate.plusDays(14);
    }

    public String getIsbn() {
        return isbn;
    }

    @Override
    public String toString() {
        return studentName + " borrowed " + isbn + " | Date: " + borrowDate + " | Return by: " + returnDate;
    }
}