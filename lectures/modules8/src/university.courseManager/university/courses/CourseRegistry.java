package university.courses;

import university.database.Database;

public class CourseRegistry {
    private final Database database;

    public CourseRegistry(Database database) {
        this.database = database;
    }

    public void register(Course course) {
        for (String student : database.getStudents()) {
            System.out.println(student + " записаний на курс " + course.getTitle());
        }
    }
}
