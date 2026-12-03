package university.reports;

import university.annotations.Report;

@Report("Семестровий звіт")
public class ReportMain {
    public static void main(String[] args) {
        System.out.println("Звіт сформовано");
        System.out.println("Модуль university.annotations потрібен лише під час компіляції");
    }
}
