package definitions;

import org.junit.Assert;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import actions.*;
import utils.HelperClass;

public class LoginPageDefinitions {
    private LoginPageActions login; // não inicializar aqui!
    LoginPageActions objLogin = new LoginPageActions(HelperClass.getDriver());
    HomePageActions objHomePage = new HomePageActions();

    @Given("User is on HRMLogin page {string}")
    public void loginTest(String url) {
        login = new LoginPageActions(HelperClass.getDriver()); // driver já inicializado pelo @Before
        HelperClass.openPage(url);

    }

    @When("User enters username as {string} and password as {string}")
    public void goToHomePage(String userName, String passWord) {

        // login to application
        objLogin.login(userName, passWord);

        // go the next page

    }

    @Then("User should be able to login successfully and new page open")
    public void verifyLogin() {

        // Verify home page
        Assert.assertTrue(objHomePage.getHomePageText().contains("Dashboard"));

    }

    @Then("User should be able to see error message {string}")
    public void verifyErrorMessage(String expectedErrorMessage) {

        // Verify error message
        Assert.assertEquals(expectedErrorMessage, objLogin.getErrorMessage());

    }
}