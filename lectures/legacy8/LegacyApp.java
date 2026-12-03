public class LegacyApp {
    public static void main(String[] args) {
        Helper helper = new Helper();
        System.out.println(helper.getMessage());
        System.out.println("Іменований модуль: " + LegacyApp.class.getModule().isNamed());
    }
}
