package lecture8.slide04;

interface StudentScore {
    double getAverageGrade(int[] grades);
}

public class StudentScoreDemo {
    public static void main(String[] args) {
        StudentScore studentScore = (grades) -> {
            int sum = 0;
            for (int grade : grades) sum += grade;
            return (double) sum / grades.length;
        };

        System.out.println("Середній бал: " + studentScore.getAverageGrade(new int[]{90, 85, 77, 100}));
    }
}
