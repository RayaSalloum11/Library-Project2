package com.mycompany.librarygui;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class LibraryGUI extends JFrame {
    
    LibraryManager manager = new LibraryManager();
    JTextArea out = new JTextArea();
    
    JTextField isbnT = new JTextField(), titleT = new JTextField();
    JTextField authorT = new JTextField(), copiesT = new JTextField();
    JTextField sidT = new JTextField(), snameT = new JTextField(), isbnB = new JTextField();
    JCheckBox grad = new JCheckBox();
    
    Color lightPurple = new Color(235, 225, 250);  
    Color darkPurple = new Color(150, 100, 200);   
    Color mediumPurple = new Color(150, 100, 200);
    Color deepPurple = new Color(150, 100, 200);

    public LibraryGUI() {
        setTitle("Library System");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(lightPurple);

        JLabel head = new JLabel("Library Management System", SwingConstants.CENTER);
        head.setFont(new Font("Arial", Font.BOLD, 26));
        head.setForeground(darkPurple);
        head.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        add(head, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Arial", Font.BOLD, 18));
        tabs.setBackground(lightPurple);
        tabs.setForeground(Color.BLACK);
        tabs.addTab("Books", booksPanel());
        tabs.addTab("Borrowing", borrowPanel());
        tabs.addTab("Reports", reportsPanel());
        add(tabs, BorderLayout.CENTER);

        out.setEditable(false);
        out.setFont(new Font("Arial", Font.PLAIN, 16));
        out.setBackground(Color.WHITE);
        out.setRows(6);
        out.setBorder(BorderFactory.createLineBorder(darkPurple, 2));
        add(new JScrollPane(out), BorderLayout.SOUTH);

        setVisible(true);
    }

    JPanel booksPanel() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(lightPurple);
        p.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(15, 15, 15, 15);
        g.fill = GridBagConstraints.HORIZONTAL;

        String[] labels = {"ISBN:", "Title:", "Author:", "Copies:"};
        JTextField[] fields = {isbnT, titleT, authorT, copiesT};
        for (int i = 0; i < 4; i++) {
            g.gridx = 0; g.gridy = i;
            g.weightx = 0.2;
            JLabel lbl = new JLabel(labels[i]);
            lbl.setFont(new Font("Arial", Font.BOLD, 18));
            lbl.setForeground(Color.BLACK);
            p.add(lbl, g);
            g.gridx = 1;
            g.weightx = 0.8;
            fields[i].setFont(new Font("Arial", Font.PLAIN, 18));
            fields[i].setForeground(Color.BLACK);
            fields[i].setBackground(Color.WHITE);
            fields[i].setBorder(BorderFactory.createLineBorder(darkPurple, 2));
            fields[i].setPreferredSize(new Dimension(200, 40));
            p.add(fields[i], g);
        }

        JPanel btns = new JPanel(new GridLayout(1, 4, 15, 0));
        btns.setBackground(lightPurple);
        btns.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        
        JButton add = btn("Add", darkPurple);
        JButton search = btn("Search", mediumPurple);
        JButton delete = btn("Delete", deepPurple);
        JButton update = btn("Update", darkPurple);
        
        btns.add(add); btns.add(search); btns.add(delete); btns.add(update);
        g.gridx = 0; g.gridy = 4; g.gridwidth = 2; g.weightx = 1;
        p.add(btns, g);add.addActionListener(e -> {
            try {
                Book b = new Book(isbnT.getText(), titleT.getText(), 
                                  authorT.getText(), Integer.parseInt(copiesT.getText()));
                manager.addBook(b);
                out.setText("Book added: " + b.title + "\n");
                clear(isbnT, titleT, authorT, copiesT);
            } catch (Exception ex) {
                out.setText("Error: Invalid data\n");
            }
        });
        search.addActionListener(e -> {
            Book b = manager.find(isbnT.getText());
            out.setText(b == null ? "Not found\n" : b + "\n");
        });
        delete.addActionListener(e -> {
            out.setText(manager.deleteBook(isbnT.getText()) ? "Deleted\n" : "Not found\n");
        });
        update.addActionListener(e -> {
            try {
                Book b = manager.find(isbnT.getText());
                if (b != null) {
                    b.totalCopies = Integer.parseInt(copiesT.getText());
                    b.availableCopies = b.totalCopies;
                    out.setText("Updated\n");
                } else out.setText("Not found\n");
            } catch (Exception ex) {
                out.setText("Error\n");
            }
        });
        return p;
    }

    JPanel borrowPanel() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(lightPurple);
        p.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(15, 15, 15, 15);
        g.fill = GridBagConstraints.HORIZONTAL;

        String[] labels = {"Student ID:", "Name:", "ISBN:", "Graduating:"};
        Component[] fields = {sidT, snameT, isbnB, grad};
        for (int i = 0; i < 4; i++) {
            g.gridx = 0; g.gridy = i;
            g.weightx = 0.2;
            JLabel lbl = new JLabel(labels[i]);
            lbl.setFont(new Font("Arial", Font.BOLD, 18));
            lbl.setForeground(Color.BLACK);
            p.add(lbl, g);
            g.gridx = 1;
            g.weightx = 0.8;
            if (fields[i] instanceof JTextField) {
                JTextField tf = (JTextField) fields[i];
                tf.setFont(new Font("Arial", Font.PLAIN, 18));
                tf.setForeground(Color.BLACK);
                tf.setBackground(Color.WHITE);
                tf.setBorder(BorderFactory.createLineBorder(darkPurple, 2));
                tf.setPreferredSize(new Dimension(200, 40));
                p.add(tf, g);
            } else {
                grad.setFont(new Font("Arial", Font.PLAIN, 18));
                grad.setBackground(lightPurple);
                grad.setForeground(Color.BLACK);
                p.add(grad, g);
            }
        }

        JPanel btns = new JPanel(new GridLayout(1, 2, 20, 0));
        btns.setBackground(lightPurple);
        btns.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        
        JButton borrow = btn("Borrow", darkPurple);
        JButton ret = btn("Return", mediumPurple);
        
        btns.add(borrow); btns.add(ret);
        g.gridx = 0; g.gridy = 4; g.gridwidth = 2; g.weightx = 1;
        p.add(btns, g);

        borrow.addActionListener(e -> {
            Student s = new Student(sidT.getText(), snameT.getText(), grad.isSelected());
            out.setText(manager.borrow(s, isbnB.getText()) ? "Borrowed\n" : "Added to waiting list\n");
        });
        ret.addActionListener(e -> {
            Student s = new Student(sidT.getText(), snameT.getText(), grad.isSelected());
            out.setText(manager.returnBook(s, isbnB.getText()) ? "Returned\n" : "Error\n");
        });
        return p;
    }

    JPanel reportsPanel() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(lightPurple);
        p.setBorder(BorderFactory.createEmptyBorder(40, 50, 40, 50));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(20, 20, 20, 20);
        g.fill = GridBagConstraints.BOTH;JPanel btns = new JPanel(new GridLayout(2, 2, 25, 25));
        btns.setBackground(lightPurple);
        btns.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JButton topBooks = btn2("Most Borrowed", darkPurple);
        JButton topAuthors = btn2("Top Authors", mediumPurple);
        JButton total = btn2("Available Books", deepPurple);
        JButton all = btn2("All Books", darkPurple);
        
        btns.add(topBooks); btns.add(topAuthors);
        btns.add(total); btns.add(all);
        g.gridx = 0; g.gridy = 0; g.weightx = 1; g.weighty = 1;
        p.add(btns, g);

        topBooks.addActionListener(e -> {
            ArrayList<Book> list = manager.topBooks();
            String msg = "Most Borrowed:\n";
            if (list.isEmpty()) msg += "No books found\n";
            else for (int i = 0; i < Math.min(5, list.size()); i++)
                msg += "  " + (i+1) + ". " + list.get(i).title + " (" + list.get(i).borrowCount + ")\n";
            out.setText(msg);
        });
        topAuthors.addActionListener(e -> {
            ArrayList<String> authors = manager.topAuthors();
            String msg = "Top Authors:\n";
            if (authors.isEmpty()) msg += "No authors found\n";
            else for (int i = 0; i < Math.min(5, authors.size()); i++)
                msg += "  " + (i+1) + ". " + authors.get(i) + "\n";
            out.setText(msg);
        });
        total.addActionListener(e -> {
            out.setText("Available: " + manager.totalAvailable() + 
                       "\nTotal: " + manager.totalBooks() + "\n");
        });
        all.addActionListener(e -> {
            ArrayList<Book> list = manager.getAllBooks();
            String msg = "All Books:\n";
            if (list.isEmpty()) msg += "No books in library\n";
            else for (Book b : list)
                msg += "  " + b.title + " (" + b.availableCopies + " copies)\n";
            out.setText(msg);
        });
        return p;
    }

    JButton btn(String t, Color c) {
        JButton b = new JButton(t);
        b.setBackground(c);
        b.setForeground(Color.BLACK);
        b.setFont(new Font("Arial", Font.BOLD, 18));
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        b.setPreferredSize(new Dimension(150, 50));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    JButton btn2(String t, Color c) {
        JButton b = new JButton(t);
        b.setBackground(c);
        b.setForeground(Color.BLACK);
        b.setFont(new Font("Arial", Font.BOLD, 20));
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));
        b.setPreferredSize(new Dimension(250, 80));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    void clear(JTextField... f) {
        for (JTextField t : f) t.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LibraryGUI());
    }
}