package tests;

import driver.DriverManager;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import pages.DeepLPage;

public class DeepLFormTest {

    @Test
    public void shouldDisplayEnteredTextInSourceField() {
        DeepLPage page = new DeepLPage();

        page.open();
        page.enterText("Hello");

        Assert.assertEquals(page.getSourceText(), "Hello");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }
}