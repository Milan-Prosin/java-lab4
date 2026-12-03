package lecture8.slide10;

import java.util.function.IntPredicate;

class StudentUtils {
    public static boolean isPassingGrade(int grade) {
        return grade >= 60;
    }
}

public class StaticMethodRef {
    public static void main(String[] args) {
        IntPredicate passingPredicate = StudentUtils::isPassingGrade;

        System.out.println(passingPredicate.test(85));
        System.out.println(passingPredicate.test(55));

        IntPredicate withLambda = grade -> StudentUtils.isPassingGrade(grade);
        System.out.println("Те саме через лямбду: " + withLambda.test(85));
    }
}
