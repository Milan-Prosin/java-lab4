package university.data;

import java.sql.Timestamp;

public class DataManager {
    public static void main(String[] args) {
        Timestamp now = Timestamp.valueOf("2024-09-01 10:00:00");
        System.out.println("Дані оновлено: " + now);
        System.out.println("Модуль: " + DataManager.class.getModule().getName());
    }
}
