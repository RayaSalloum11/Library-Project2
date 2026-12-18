package com.mycompany.librarygui;

import java.util.*;

public class LibraryManager {
    AVLTree tree = new AVLTree();
    Map<String, ArrayList<BorrowRecord>> records = new HashMap<>();
    Map<String, PriorityQueue<Student>> waiting = new HashMap<>();
    final int MAX_BORROWS = 3;

    public void addBook(Book b) {
        Book old = tree.search(b.isbn);
        if (old != null) {
            old.totalCopies += b.totalCopies;
            old.availableCopies += b.totalCopies;
        } else {
            tree.insert(b);
        }
    }

    public Book find(String isbn) {
        return tree.search(isbn);
    }

    public boolean deleteBook(String isbn) {
        Book b = tree.search(isbn);
        if (b == null) {
            return false;
        }
        tree.delete(isbn);
        waiting.remove(isbn);
        return true;
    }

    public boolean borrow(Student s, String isbn) {
        Book b = find(isbn);
        if (b == null) {
            return false;
        }

        records.putIfAbsent(s.id, new ArrayList<>());
        if (records.get(s.id).size() >= MAX_BORROWS) {
            return false;
        }

        if (b.availableCopies > 0) {
            b.availableCopies--;
            b.borrowCount++;
            records.get(s.id).add(new BorrowRecord(s.id, s.name, isbn));
            return true;
        } else {
            waiting.putIfAbsent(isbn, new PriorityQueue<>());
            waiting.get(isbn).add(s);
            return false;
        }
    }

    public boolean returnBook(Student s, String isbn) {
        Book b = find(isbn);
        if (b == null) {
            return false;
        }

        if (records.containsKey(s.id)) {
            ArrayList<BorrowRecord> studentRecords = records.get(s.id);
            for (int i = 0; i < studentRecords.size(); i++) {
                if (studentRecords.get(i).getIsbn().equals(isbn)) {
                    studentRecords.remove(i);
                    break;
                }
            }
        }

        b.availableCopies++;

        if (waiting.containsKey(isbn) && !waiting.get(isbn).isEmpty()) {
            Student next = waiting.get(isbn).poll();
            borrow(next, isbn);
        }
        return true;
    }

    public ArrayList<Book> topBooks() {
        ArrayList<Book> list = tree.getAllBooks();
        list.sort((a, b) -> b.borrowCount - a.borrowCount);
        return list;
    }

    public ArrayList<String> topAuthors() {
        Map<String, Integer> count = new HashMap<>();
        for (Book b : tree.getAllBooks()) {
            count.put(b.author, count.getOrDefault(b.author, 0) + b.borrowCount);
        }

        ArrayList<String> authors = new ArrayList<>(count.keySet());
        authors.sort((a1, a2) -> count.get(a2) - count.get(a1));
        return authors;
    }

    public int totalAvailable() {
        int sum = 0;
        for (Book b : tree.getAllBooks()) {
            sum += b.availableCopies;
        }
        return sum;
    }

    public int totalBooks() {
        return tree.getAllBooks().size();
    }

    // ===== دالة getAllBooks مضبوطة =====
    public ArrayList<Book> getAllBooks() {
        return tree.getAllBooks();
    }
}