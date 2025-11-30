package steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import utils.DriverFactory;

public class LoginSteps {

    WebDriver driver;
    LoginPage login;

    @Given("user launches the application")
    public void user_launches_the_application() throws InterruptedException {
        driver = DriverFactory.initDriver();
        driver.manage().window().maximize();
        driver.get("https://admin-demo.nopcommerce.com/login?returnUrl=%2Fadmin%2F");
        Thread.sleep(9000);
        login = new LoginPage(driver);
    }

    @When("user enters username {string} and password {string}")
    public void user_enters_username_and_password(String user, String pass) {
        login.enterUsername(user);
        login.enterPassword(pass);
    }

    @When("user clicks on login button")
    public void user_clicks_on_login_button() {
        login.clickLogin();
    }

    @Then("user should be navigated to home page")
    public void user_should_be_navigated_to_home_page() {
        // Add validation/assertion here
        System.out.println("Add assertions to validate navigation to home page.");
    }
}
