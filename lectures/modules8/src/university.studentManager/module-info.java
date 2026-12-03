module university.studentManager {
    requires university.courseManager;
    exports university.student;
    opens university.student.records;
}
