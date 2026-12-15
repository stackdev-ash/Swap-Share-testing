package utils;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class TestBase {

    protected WebDriver driver;
    protected TestHelper helper;

    @BeforeClass
    public void setUp() {
        driver = DriverFactory.createDriver();
        helper = new TestHelper(driver);
    }

    @AfterClass
    public void tearDown() {
        DriverFactory.quitDriver(driver);
    }

    protected void runTest(
        String id,
        String scenario,
        String expected,
        Runnable test
    ) {
    try {
        test.run();

        ExcelReporter.saveResult(
                id, scenario, expected,
                "All assertions passed.", "PASS"
        );

    } catch (AssertionError | RuntimeException e) {

        ExcelReporter.saveResult(
                id, scenario, expected,
                e.toString(), "FAIL"
        );

        throw e;
    }
    }
}