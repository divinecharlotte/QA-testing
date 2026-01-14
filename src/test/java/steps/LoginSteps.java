
package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import pages.LoginPage;

public class LoginSteps {

    private LoginPage loginPage = new LoginPage();

    @Given("user is on login page")
    public void user_is_on_login_page() {
        loginPage.openLoginPage();
    }

    @When("user logs in with {string} and {string}")
    public void user_logs_in_with_and(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("{string} should be displayed")
    public void should_be_displayed(String outcome) {

        // ✅ Verify the expected outcome
        switch (outcome.toLowerCase()) {
            case "dashboard":
                loginPage.verifyDashboard();
                break;
            case "error message":
                loginPage.verifyInvalidLoginMessage();
                break;
            case "validation error":
                loginPage.verifyEmptyFieldValidation();
                break;
            default:
                throw new RuntimeException("Unknown outcome: " + outcome);
        }
    }
}