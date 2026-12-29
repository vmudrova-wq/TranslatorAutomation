package tests;

import driver.DriverManager;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.GoogleTranslatePage;

public class GoogleTranslateTest {

    @DataProvider(name = "translationCases")
    public Object[][] translationCases() {
        return new Object[][]{
                {"Hello", "Привет"},
                {"Good morning", "Доброе утро"},
                {"Thank you", "Спасибо"}
        };
    }

    @Test(dataProvider = "translationCases")
    public void shouldTranslateEnglishToRussian(
            String input,
            String expectedTranslation
    ) {
        GoogleTranslatePage page = new GoogleTranslatePage();

        page.open();
        page.enterText(input);

        String actualTranslation = page.getTranslation();

        Assert.assertEquals(
                actualTranslation,
                expectedTranslation,
                "Unexpected translation for: " + input
        );
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }
}