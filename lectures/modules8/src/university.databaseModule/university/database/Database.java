package university.database;

import java.util.List;

public class Database {
    private final List<String> students = List.of("Ivan", "Olga", "Petro", "Maria");

    public List<String> getStudents() {
        return students;
    }
}
