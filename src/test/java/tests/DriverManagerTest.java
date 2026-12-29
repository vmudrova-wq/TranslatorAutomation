
package tests;

import driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class DriverManagerTest {

    @Test
    public void shouldOpenGoogleChrome() {
        WebDriver driver = DriverManager.getDriver();

        driver.get("https://translate.google.com/");

        String pageTitle = driver.getTitle();

        Assert.assertNotNull(pageTitle, "Page title should not be null");
        Assert.assertFalse(pageTitle.isBlank(), "Page title should not be empty");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
