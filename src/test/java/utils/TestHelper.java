package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class TestHelper {

    private final WebDriver driver;


    public TestHelper(WebDriver driver) {
        this.driver = driver;
    }

    public void open(String url) {

        driver.get(url);
    }


    public String getTitle() {

        return driver.getTitle();
    }


    public String getCurrentUrl() {

        return driver.getCurrentUrl();
    }


    public WebElement find(By locator) {

        return driver.findElement(locator);
    }


    public boolean isDisplayed(By locator) {

        List<WebElement> elements =
                driver.findElements(locator);

        return !elements.isEmpty()
                && elements.get(0).isDisplayed();
    }


    public void click(By locator) {
    WebElement element = new WebDriverWait(
            driver, Duration.ofSeconds(10)
    ).until(
            ExpectedConditions.elementToBeClickable(locator)
    );

    ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView({block: 'center'});",
            element
    );

    element.click();
}


    public void type(By locator, String text) {

    WebElement element = waitForElement(locator, 10);

    element.clear();
    element.sendKeys(text);
    }


    public boolean isSelected(By locator) {

        return find(locator).isSelected();
    }


    public void refresh() {

        driver.navigate().refresh();
    }

    public WebElement waitForElement(By locator, int seconds) {

    return new WebDriverWait(
            driver, Duration.ofSeconds(seconds)
    ).until(
            ExpectedConditions.visibilityOfElementLocated(locator)
    );
    }


    public void sleep(long milliseconds) {

        try {

            Thread.sleep(milliseconds);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
        }
    }
}