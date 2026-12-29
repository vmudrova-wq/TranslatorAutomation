
package tests;

import driver.DriverManager;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import pages.GoogleTranslatePage;

public class GoogleTranslateTest {

    @Test
    public void shouldTranslateHelloFromEnglishToRussian() {
        GoogleTranslatePage translatePage = new GoogleTranslatePage();

        translatePage.open();

        String actualTranslation = translatePage.getTranslation();

        Assert.assertEquals(
                actualTranslation,
                "Привет",
                "Google Translate returned an unexpected translation"
        );
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
