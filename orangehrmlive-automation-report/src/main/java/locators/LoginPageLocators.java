package locators;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPageLocators {

    @FindBy(name = "username")
    public WebElement userName;

    @FindBy(name = "password")
    public WebElement password;

    @FindBy(id = "logInPanelHeading")
    public WebElement titleText;

    @FindBy(css = "button.orangehrm-login-button")
    public WebElement login;

    @FindBy(css = "div.oxd-alert-content.oxd-alert-content--error p.oxd-alert-content-text")
    public WebElement errorMessage;

}