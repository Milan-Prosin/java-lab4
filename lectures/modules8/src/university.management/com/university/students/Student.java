package com.university.students;

public class Student {
    private final String name;
    private final java.sql.Date registered;

    public Student(String name, String date) {
        this.name = name;
        this.registered = java.sql.Date.valueOf(date);
    }

    @Override
    public String toString() {
        return name + " (зареєстрований " + registered + ")";
    }
}
