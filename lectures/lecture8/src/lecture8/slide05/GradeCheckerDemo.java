package lecture8.slide05;

interface GradeChecker {
    boolean isPassing(int grade);
}

public class GradeCheckerDemo {
    public static void main(String[] args) {
        GradeChecker gradeChecker = (grade) -> grade >= 60;

        System.out.println(gradeChecker.isPassing(75));
        System.out.println(gradeChecker.isPassing(55));
    }
}
