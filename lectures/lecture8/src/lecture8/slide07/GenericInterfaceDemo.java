package lecture8.slide07;

interface TestScore<T> {
    boolean isSatisfactory(T score, T threshold);
}

public class GenericInterfaceDemo {
    public static void main(String[] args) {
        TestScore<Integer> intTest = (score, threshold) -> score >= threshold;

        TestScore<Double> doubleTest = (score, threshold) -> score >= threshold;

        System.out.println(intTest.isSatisfactory(85, 60));
        System.out.println(doubleTest.isSatisfactory(72.5, 75.0));
    }
}
