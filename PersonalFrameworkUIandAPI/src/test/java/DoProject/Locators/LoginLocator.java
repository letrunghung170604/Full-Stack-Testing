package DoProject.Locators;

import DoPrepare.Keywords.UiKeywords;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginLocator {

    protected WebDriver driver;
    protected UiKeywords uiKeywords;
    protected String loginUrl = "https://automationexercise.com/login";
    protected String dashboardUrl = "https://automationexercise.com/";

    @FindBy(xpath = "//h2[normalize-space()='Login to your account']") protected WebElement loginTitle;
    @FindBy(xpath = "//input[@data-qa='login-email']") protected WebElement emailField;
    @FindBy(xpath = "//input[@placeholder='Password']") protected WebElement passwordField;
    @FindBy(xpath = "//button[normalize-space()='Login']") protected WebElement loginButton;
    @FindBy(xpath = "//a[normalize-space()='Logout']") protected WebElement logoutButton;
    @FindBy(xpath = "//a[normalize-space()='Delete Account']") protected WebElement deleteButton;
    @FindBy(xpath = "//li[10]//a[1]") protected WebElement loggedInButton;
    @FindBy(xpath = "//p[normalize-space()='Your email or password is incorrect!']") protected WebElement errorMessage;
}
