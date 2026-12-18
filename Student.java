package com.mycompany.librarygui;

public class Student implements Comparable<Student> {
    String id;
    String name;
    boolean graduating;

    public Student(String id, String name, boolean graduating) {
        this.id = id;
        this.name = name;
        this.graduating = graduating;
    }

    @Override
    public int compareTo(Student o) {
        if (this.graduating && !o.graduating) {
            return -1;
        }
        if (!this.graduating && o.graduating) {
            return 1;
        }
        return this.id.compareTo(o.id);
    }

    @Override
    public String toString() {
        return name + " (" + id + ")" + (graduating ? " [Graduating]" : "");
    }
}