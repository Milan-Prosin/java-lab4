package lecture7.slide29;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
@interface CourseInfo {
    String courseName();
    int year();
}

@CourseInfo(courseName = "Java Programming", year = 2024)
class UniversityCourse {
}

@Deprecated
class OldCourse {
}

class CourseTitles {
    @Deprecated
    public String getCourseName() {
        return "Old Java Course";
    }
}

public class Demo {
    public static void main(String[] args) {
        CourseInfo info = UniversityCourse.class.getAnnotation(CourseInfo.class);
        System.out.println("Курс: " + info.courseName() + ", рік: " + info.year());

        System.out.println("OldCourse застарілий: " + OldCourse.class.isAnnotationPresent(Deprecated.class));

        CourseTitles titles = new CourseTitles();
        System.out.println(titles.getCourseName());
    }
}
