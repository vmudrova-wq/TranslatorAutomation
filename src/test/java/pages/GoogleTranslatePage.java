package pages;

import driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class GoogleTranslatePage implements TranslatorPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By sourceText = By.cssSelector("textarea[aria-label]");
    private final By translatedText = By.cssSelector("span[jsname='W297wb']");

    public GoogleTranslatePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Override
    public void open() {
        driver.get("https://translate.google.com/?sl=en&tl=ru");
    }

    @Override
    public void enterText(String text) {
        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(sourceText)
        );

        input.clear();
        input.sendKeys(text);
    }

    @Override
    public String getSourceText() {
        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(sourceText)
        );

        return input.getAttribute("value");
    }

    @Override
    public String getTranslation() {
        WebElement result = wait.until(
                ExpectedConditions.visibilityOfElementLocated(translatedText)
        );

        return result.getText();
    }
}