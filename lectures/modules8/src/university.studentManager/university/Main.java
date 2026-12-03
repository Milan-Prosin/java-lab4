package university;

import university.catalog.CatalogInfo;
import university.courses.Course;
import university.courses.CourseRegistry;
import university.database.Database;
import university.student.Student;

public class Main {

    private static final String SECRET = "внутрішні дані модуля";

    public static void main(String[] args) {
        System.out.println(CatalogInfo.info());

        Database database = new Database();
        CourseRegistry registry = new CourseRegistry(database);
        registry.register(new Course("Java"));

        Student student = new Student("Ivan");
        System.out.println("Студент з модуля studentManager: " + student.getName());

        Module self = Main.class.getModule();
        Module courses = Course.class.getModule();
        System.out.println("university.courses експортується для " + self.getName() + ": "
                + courses.isExported("university.courses", self));
        System.out.println("university.courses експортується для всіх: "
                + courses.isExported("university.courses"));
        System.out.println("university.catalog експортується для всіх: "
                + courses.isExported("university.catalog"));
    }
}
