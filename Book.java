package com.mycompany.librarygui;

public class Book {
    String isbn;
    String title;
    String author;
    int totalCopies;
    int availableCopies;
    int borrowCount;

    public Book(String isbn, String title, String author, int totalCopies) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
        this.borrowCount = 0;
    }

    @Override
    public String toString() {
        return isbn + " - " + title + " - " + author + " | Available: " + availableCopies;
    }
}