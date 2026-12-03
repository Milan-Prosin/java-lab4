package lecture8.slide13;

import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class StandardInterfaces {
    public static void main(String[] args) {
        Predicate<Integer> isEven = (n) -> (n % 2) == 0;
        System.out.println(isEven.test(4));
        System.out.println(isEven.test(5));

        Consumer<String> printer = text -> System.out.println("Студент: " + text);
        printer.accept("Ivan");

        Function<String, Integer> length = String::length;
        System.out.println("Довжина імені: " + length.apply("Olga"));

        Supplier<Double> defaultGrade = () -> 60.0;
        System.out.println("Прохідний бал: " + defaultGrade.get());

        UnaryOperator<String> upper = String::toUpperCase;
        System.out.println(upper.apply("petro"));

        BinaryOperator<Integer> sum = Integer::sum;
        System.out.println("Сума оцінок: " + sum.apply(85, 90));
    }
}
