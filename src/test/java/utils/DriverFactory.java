package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.util.Locale;

public class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver createDriver() {

        String browser = TestConfig.BROWSER
                .trim()
                .toLowerCase(Locale.ROOT);

        return switch (browser) {
            case "chrome" -> createChromeDriver();
            case "edge" -> createEdgeDriver();

            default -> throw new IllegalArgumentException(
                    "Unsupported browser: " + browser
            );
        };
    }

    private static WebDriver createChromeDriver() {

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--start-maximized");

        return new ChromeDriver(options);
    }

    private static WebDriver createEdgeDriver() {

        EdgeOptions options = new EdgeOptions();
        options.addArguments("--start-maximized");

        return new EdgeDriver(options);
    }

    public static void quitDriver(WebDriver driver) {

        if (driver != null) {
            driver.quit();
        }
    }
}

//mvn test - default browser
//mvn test -Dbrowser=chrome => chrome browser
//mvn test -Dbrowser=edge => edge browser
// mvn test -Dapp.url=http://localhost:3000 =>Different application URL