package university.translation;

import java.util.ServiceLoader;

public class TranslationApp {
    public static void main(String[] args) {
        ServiceLoader<TranslationService> loader = ServiceLoader.load(TranslationService.class);
        for (TranslationService service : loader) {
            System.out.println(service.getClass().getSimpleName() + ": " + service.translate("Hello, world"));
        }
    }
}
