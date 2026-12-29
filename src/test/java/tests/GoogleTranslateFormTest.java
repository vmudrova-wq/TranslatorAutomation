package tests;

import driver.DriverManager;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import pages.GoogleTranslatePage;

public class GoogleTranslateFormTest {

    @Test
    public void shouldDisplayEnteredTextInSourceField() {
        GoogleTranslatePage page = new GoogleTranslatePage();

        page.open();
        page.enterText("Hello");

        Assert.assertEquals(page.getSourceText(), "Hello");
    }

    @Test
    public void shouldDisplayTranslationAfterEnteringText() {
        GoogleTranslatePage page = new GoogleTranslatePage();

        page.open();
        page.enterText("Good morning");

        Assert.assertEquals(page.getTranslation(), "Доброе утро");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }
}