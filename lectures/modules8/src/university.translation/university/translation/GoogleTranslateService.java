package university.translation;

public class GoogleTranslateService implements TranslationService {
    @Override
    public String translate(String text) {
        if (text.equals("Hello, world")) {
            return "Привіт, світе";
        }
        return text;
    }
}
