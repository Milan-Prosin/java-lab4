module university.translation {
    exports university.translation;
    provides university.translation.TranslationService with university.translation.GoogleTranslateService;
    uses university.translation.TranslationService;
}
