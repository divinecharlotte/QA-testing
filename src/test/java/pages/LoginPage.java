package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.junit.Assert;
import utils.ConfigReader;
import utils.DriverFactory;
import static junit.framework.TestCase.assertTrue;

public class LoginPage {

    private WebDriver driver;

    // ========= LOCATORS =========
    private By usernameField = By.id("username");
    private By passwordField = By.id("password");
    private By loginButton   = By.name("login");
    private By errorMessage  = By.cssSelector(".woocommerce-error");

    // ========= CONSTRUCTOR =========
    public LoginPage() {
        this.driver = DriverFactory.getDriver();
    }

    // ========= ACTIONS =========
    public void openLoginPage() {
        driver.get(
                ConfigReader.get("baseUrl") +
                        ConfigReader.get("loginPath")
        );
    }

    public void login(String username, String password) {
        // Clear fields first
        driver.findElement(usernameField).clear();
        driver.findElement(passwordField).clear();

        if (username != null && !username.isEmpty()) {
            driver.findElement(usernameField).sendKeys(username);
        }

        if (password != null && !password.isEmpty()) {
            driver.findElement(passwordField).sendKeys(password);
        }

        driver.findElement(loginButton).click();
    }

    // ========= ASSERTIONS =========
    public void verifyDashboard() {
        assertTrue(
                "Dashboard not displayed",
                driver.getCurrentUrl().contains("/account/") &&
                        !driver.getCurrentUrl().contains("Dashboard")
        );
    }

    public void verifyInvalidLoginMessage() {
        assertTrue(
                "Invalid login error not shown",
                driver.findElement(errorMessage).isDisplayed()
        );
    }

    public void verifyEmptyFieldValidation() {
        // For empty fields, WooCommerce shows browser validation or error
        assertTrue(
                "Validation message not shown",
                driver.getCurrentUrl().contains("my-account") ||
                        driver.findElement(errorMessage).isDisplayed()
        );
    }
}