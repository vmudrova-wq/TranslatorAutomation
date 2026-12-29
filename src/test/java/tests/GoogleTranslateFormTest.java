package tests;

import driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class GoogleTranslateFormTest {

    @Test
    public void shouldDisplayEnteredTextInSourceField() {
        WebDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.get("https://translate.google.com/?sl=en&tl=ru");

        WebElement sourceField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("textarea[aria-label]")
                )
        );

        String text = "Hello";

        sourceField.sendKeys(text);

        Assert.assertEquals(sourceField.getAttribute("value"), text);
    }

    @Test
    public void shouldDisplayTranslationAfterEnteringText() {
        WebDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.get("https://translate.google.com/?sl=en&tl=ru");

        WebElement sourceField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("textarea[aria-label]")
                )
        );

        sourceField.sendKeys("Good morning");

        WebElement translation = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("span[jsname='W297wb']")
                )
        );

        Assert.assertEquals(translation.getText(), "Доброе утро");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }
}