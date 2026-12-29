package pages;

public interface TranslatorPage {

    void open();

    void enterText(String text);

    String getSourceText();

    String getTranslation();
}