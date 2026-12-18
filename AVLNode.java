package com.mycompany.librarygui;

public class AVLNode {
    Book book;
    AVLNode left, right;
    int height;

    public AVLNode(Book book) {
        this.book = book;
        this.height = 1;
    }
}