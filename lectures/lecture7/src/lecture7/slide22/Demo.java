package lecture7.slide22;

public class Demo {
    public static void main(String[] args) {
        Character studentGrade = 'A';
        char gradeLetter = studentGrade;

        System.out.println("Автоупаковка: " + studentGrade);
        System.out.println("Авторозпакування: " + gradeLetter);
    }
}
