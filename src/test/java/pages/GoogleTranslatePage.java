
package pages;

import driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class GoogleTranslatePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators
    private final By sourceText = By.cssSelector("textarea[aria-label]");
    private final By translatedText = By.cssSelector("span[jsname='W297wb']");

    public GoogleTranslatePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void open() {
        driver.get(
                "https://translate.google.com/?sl=en&tl=ru&text=Hello&op=translate"
        );
    }

    public void enterText(String text) {
        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(sourceText)
        );

        input.sendKeys(text);
    }

    public String getTranslation() {
        WebElement result = wait.until(
                ExpectedConditions.visibilityOfElementLocated(translatedText)
        );

        return result.getText();
    }
}
