
package pages;

import driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public class GoogleTranslatePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By translatedText =
            By.cssSelector("span[jsname='W297wb']");

    public GoogleTranslatePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void open(String text) {
        String encodedText = URLEncoder.encode(
                text,
                StandardCharsets.UTF_8
        );

        driver.get(
                "https://translate.google.com/?sl=en&tl=ru&text="
                        + encodedText
                        + "&op=translate"
        );
    }

    public String getTranslation() {
        WebElement result = wait.until(
                ExpectedConditions.visibilityOfElementLocated(translatedText)
        );

        return result.getText();
    }
}
