package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {

    private static WebDriver driver;

    // Initialize WebDriver
    public static void initDriver() {
        // ✅ Use WebDriverManager instead of hard-coded path
        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Optional: add implicit wait
        // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    // Get the driver instance
    public static WebDriver getDriver() {
        if (driver == null) {
            initDriver();
        }
        return driver;
    }

    // Quit the driver
    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null; // reset for next test
        }
    }
}
