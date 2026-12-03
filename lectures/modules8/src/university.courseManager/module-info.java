module university.courseManager {
    requires transitive university.databaseModule;
    exports university.courses to university.studentManager;
    exports university.catalog;
}
