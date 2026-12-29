package tests;

import driver.DriverManager;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import pages.DeepLPage;

import java.util.Map;

public class DeepLTest {

    @Test
    public void shouldTranslateEnglishWordsUsingStreamApi() {
        Map<String, String> translations = Map.of(
                "Hello", "Привет",
                "Thank you", "Спасибо",
                "Good morning", "Доброе утро"
        );

        DeepLPage page = new DeepLPage();
        page.open();

        translations.entrySet().stream().forEach(entry -> {
            page.enterText(entry.getKey());

            String actualTranslation = page.getTranslation();

            Assert.assertEquals(
                    actualTranslation,
                    entry.getValue(),
                    "Unexpected translation for: " + entry.getKey()
            );
        });
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }
}