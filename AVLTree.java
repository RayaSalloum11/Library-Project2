package com.mycompany.librarygui;

import java.util.ArrayList;

public class AVLTree {
    AVLNode root;

    int height(AVLNode n) {
        return n == null ? 0 : n.height;
    }

    int balance(AVLNode n) {
        return n == null ? 0 : height(n.left) - height(n.right);
    }

    AVLNode rightRotate(AVLNode y) {
        AVLNode x = y.left;
        AVLNode T2 = x.right;
        x.right = y;
        y.left = T2;
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        return x;
    }

    AVLNode leftRotate(AVLNode x) {
        AVLNode y = x.right;
        AVLNode T2 = y.left;
        y.left = x;
        x.right = T2;
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        return y;
    }

    AVLNode insertRec(AVLNode node, Book book) {
        if (node == null) {
            return new AVLNode(book);
        }

        if (book.isbn.compareTo(node.book.isbn) < 0) {
            node.left = insertRec(node.left, book);
        } else if (book.isbn.compareTo(node.book.isbn) > 0) {
            node.right = insertRec(node.right, book);
        } else {
            return node;
        }

        node.height = 1 + Math.max(height(node.left), height(node.right));
        int b = balance(node);

        if (b > 1 && book.isbn.compareTo(node.left.book.isbn) < 0) {
            return rightRotate(node);
        }
        if (b < -1 && book.isbn.compareTo(node.right.book.isbn) > 0) {
            return leftRotate(node);
        }
        if (b > 1 && book.isbn.compareTo(node.left.book.isbn) > 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }
        if (b < -1 && book.isbn.compareTo(node.right.book.isbn) < 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    public void insert(Book book) {
        root = insertRec(root, book);
    }

    public Book search(String isbn) {
        AVLNode cur = root;
        while (cur != null) {
            if (isbn.equals(cur.book.isbn)) {
                return cur.book;
            }
            if (isbn.compareTo(cur.book.isbn) < 0) {
                cur = cur.left;
            } else {
                cur = cur.right;
            }
        }
        return null;
    }

    public void delete(String isbn) {
        root = deleteRec(root, isbn);
    }

    AVLNode deleteRec(AVLNode node, String isbn) {
        if (node == null) {
            return null;
        }

        if (isbn.compareTo(node.book.isbn) < 0) {
            node.left = deleteRec(node.left, isbn);
        } else if (isbn.compareTo(node.book.isbn) > 0) {
            node.right = deleteRec(node.right, isbn);
        } else {
            if (node.left == null) {
                return node.right;
            } else if (node.right == null) {
                return node.left;
            }

            AVLNode temp = minValueNode(node.right);
            node.book = temp.book;
            node.right = deleteRec(node.right, temp.book.isbn);
        }

        if (node == null) {
            return null;
        }

        node.height = Math.max(height(node.left), height(node.right)) + 1;
        int b = balance(node);

        if (b > 1 && balance(node.left) >= 0) {
            return rightRotate(node);
        }
        if (b > 1 && balance(node.left) < 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }
        if (b < -1 && balance(node.right) <= 0) {
            return leftRotate(node);
        }
        if (b < -1 && balance(node.right) > 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    AVLNode minValueNode(AVLNode node) {
        AVLNode current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }// ===== جلب جميع الكتب =====
    void inorder(AVLNode node, ArrayList<Book> list) {
        if (node == null) {
            return;
        }
        inorder(node.left, list);
        list.add(node.book);
        inorder(node.right, list);
    }

    public ArrayList<Book> getAllBooks() {
        ArrayList<Book> list = new ArrayList<>();
        inorder(root, list);
        return list;
    }
}