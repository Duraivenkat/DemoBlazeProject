package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    WebDriver driver;

    WebDriverWait wait;

    public BasePage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void click(WebElement element) {

        wait.until(ExpectedConditions.elementToBeClickable(element));

        element.click();
    }

    public void type(WebElement element, String text) {

        wait.until(ExpectedConditions.visibilityOf(element));

        element.clear();

        element.sendKeys(text);
    }

    public String getText(WebElement element) {

        wait.until(ExpectedConditions.visibilityOf(element));

        return element.getText();
    }

    public void waitForAlert() {

        wait.until(ExpectedConditions.alertIsPresent());
    }
}