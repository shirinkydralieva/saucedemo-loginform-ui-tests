package steps;

import driver.ThreadLocalDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import pages.MainPage;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class LoginSteps {

    private final WebDriver driver = ThreadLocalDriver.getDriver();
    private final LoginPage loginPage = new LoginPage(driver);
    private final MainPage mainPage = new MainPage(driver);

    @Given("I open login page")
    public void openPage(){
        loginPage
                .openPage();
    }

    @When("I type {string} into username field")
    public void typeUsername(String username){
        loginPage
                .typeUsername(username);
    }

    @When("I type {string} into password field")
    public void typePassword(String password){
        loginPage
                .typePassword(password);
    }

    @When("I clear both username and password fields")
    public void clearBothUsernameAndPassword(){
        loginPage
                .clearUsername()
                .clearPassword();

    }

    @When("I click Login button")
    public void submitLogin(){
        loginPage.submitLogin();
    }

    @Then("I should see the error message with text {string}")
    public void checkErrorMessage(String errorMessage){
        assertThat(loginPage.getErrorMessage(), equalTo(errorMessage));

    }

    @When("I clear the password field")
    public void clearPassword(){
        loginPage.clearPassword();
    }

    @When("I log in with {string} and {string}")
    public void loginAsValidUser(String username, String password){
        loginPage.loginAsValidUser(username, password);
    }

    @Then("I should see the dashboard title {string}")
    public void checkDashboardTitle(String dashBoardTitle){
        assertThat(mainPage.getDashboardTitle(), equalTo(dashBoardTitle));
    }
}
