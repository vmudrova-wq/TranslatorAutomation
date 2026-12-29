
package pages;

import driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DeepLPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By sourceText =
            By.cssSelector("[dl-test='translator-source-input']");

    private final By translatedText =
            By.cssSelector("[dl-test='translator-target-input']");

    public DeepLPage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void open() {
        driver.get("https://www.deepl.com/translator#en/ru");
    }

    public void enterText(String text) {
        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(sourceText)
        );

        input.clear();
        input.sendKeys(text);
    }

    public String getTranslation() {
        return wait.until(driver -> {
            WebElement result = driver.findElement(translatedText);
            String translation = result.getAttribute("value");

            return translation != null && !translation.isBlank()
                    ? translation
                    : null;
        });
    }
}
