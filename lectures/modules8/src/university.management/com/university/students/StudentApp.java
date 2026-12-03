package com.university.students;

public class StudentApp {
    public static void main(String[] args) {
        Student student = new Student("Ivan", "2024-09-01");
        System.out.println(student);
        System.out.println("Модуль: " + StudentApp.class.getModule().getName());
    }
}
