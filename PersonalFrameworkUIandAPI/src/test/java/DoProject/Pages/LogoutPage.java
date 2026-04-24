package DoProject.Pages;

import DoPrepare.Keywords.UiKeywords;
import DoProject.Locators.LogoutLocator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogoutPage extends LogoutLocator {

    public LogoutPage(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        uiKeywords = new UiKeywords(driver);
    }

    public void loginSuccessfully(String emailValue, String passwordValue) {
        uiKeywords.assertUrlContains(loginUrl, "Wrong behavior - User is not on the Login page before performing login in Logout flow.");
        uiKeywords.assertEqualsCaM(loginTitle.getText(), "Login to your account", "You not in login page");

        emailField.sendKeys(emailValue);
        passwordField.sendKeys(passwordValue);
        loginButton.click();

        uiKeywords.assertUrlToBe(dashboardUrl, "Wrong behavior - User is not redirected to the home page after logging in for Logout flow.");
        uiKeywords.assertEqualsCaM(logoutButton.getText(), "Logout", "Logout Button not visible");
        uiKeywords.assertEqualsCaM(deleteButton.getText(), "Delete Account", "Delete Account not visible");
        uiKeywords.assertTrueCaM(loggedInButton.getText().contains("Logged in as"), "Logged In Button not visible");
    }

    public void tcLogout001_shouldLogoutSuccessfullyFromHeaderAndReturnToLoginPage(String emailValue, String passwordValue)
    {
        loginSuccessfully(emailValue, passwordValue);

        logoutButton.click();
        uiKeywords.assertUrlContains(loginUrl, "Wrong behavior - User is not redirected to the Login page after clicking Logout from the header.");
        uiKeywords.assertEqualsCaM(loginTitle.getText(), "Login to your account", "Wrong behavior - You not in login page");
        uiKeywords.assertTrueCaM(emailField.isDisplayed(), "Email field is not display");
        uiKeywords.assertTrueCaM(passwordField.isDisplayed(), "Password field is not display");
        uiKeywords.assertTrueCaM(loginButton.isDisplayed(), "Login button is not display");

        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(logoutButton), "Wrong behavior - Logout Button is visible");
        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(deleteButton), "Wrong behavior - Delete Account is visible");
        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(loggedInButton), "Wrong behavior - Logged In Button is visible");
    }

    public void tcLogout002_shouldAllowLogoutFromNonHomeAuthenticatedPage(String emailValue, String passwordValue)
    {
        loginSuccessfully(emailValue, passwordValue);

        productsButton.click();
        uiKeywords.assertTrueCaM(logoutButton.isDisplayed(), "Logout Button is not displayed when logout from another page");
        uiKeywords.assertTrueCaM(logoutButton.isEnabled(), "Logout Button is not interact when logout from another page");

        logoutButton.click();
        uiKeywords.assertUrlContains(loginUrl, "Wrong behavior - User is not redirected to the Login page after logging out from the Products page.");
        uiKeywords.assertEqualsCaM(loginTitle.getText(), "Login to your account", "Wrong behavior - You not in login page");
        uiKeywords.assertTrueCaM(emailField.isDisplayed(), "Email field is not display");
        uiKeywords.assertTrueCaM(passwordField.isDisplayed(), "Password field is not display");
        uiKeywords.assertTrueCaM(loginButton.isDisplayed(), "Login button is not display");

        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(logoutButton), "Wrong behavior - Logout Button is visible");
        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(deleteButton), "Wrong behavior - Delete Account is visible");
        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(loggedInButton), "Wrong behavior - Logged In Button is visible");
    }

    public void tcLogout003_shouldBlockProtectedPageAccessAfterLogoutViaDirectUrl(String emailValue, String passwordValue) {

        loginSuccessfully(emailValue, passwordValue);

        logoutButton.click();
        uiKeywords.assertUrlContains(loginUrl, "Wrong behavior - User is not redirected to the Login page immediately after logout.");
        uiKeywords.assertEqualsCaM(loginTitle.getText(), "Login to your account", "Wrong behavior - You not in login page after logout");
        uiKeywords.assertTrueCaM(emailField.isDisplayed(), "Email field is not display");
        uiKeywords.assertTrueCaM(passwordField.isDisplayed(), "Password field is not display");
        uiKeywords.assertTrueCaM(loginButton.isDisplayed(), "Login button is not display");

        driver.navigate().to(checkoutUrl);

        uiKeywords.assertUrlContains(loginUrl, "Wrong behavior - Protected page is still accessible after logout via direct URL.");
        uiKeywords.assertEqualsCaM(loginTitle.getText(), "Login to your account", "Wrong behavior - Protected page is still accessible after logout");
        uiKeywords.assertTrueCaM(emailField.isDisplayed(), "Email field is not display");
        uiKeywords.assertTrueCaM(passwordField.isDisplayed(), "Password field is not display");
        uiKeywords.assertTrueCaM(loginButton.isDisplayed(), "Login button is not display");

        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(logoutButton), "Wrong behavior - Logout Button is visible");
        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(deleteButton), "Wrong behavior - Delete Account is visible");
        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(loggedInButton), "Wrong behavior - Logged In Button is visible");
    }

    public void tcLogout004_shouldNotRestoreUsableAuthenticatedStateWhenNavigatingBackAfterLogout(String emailValue, String passwordValue) {

        loginSuccessfully(emailValue, passwordValue);

        logoutButton.click();
        uiKeywords.assertUrlContains(loginUrl, "Wrong behavior - User is not redirected to the Login page immediately after logout.");
        uiKeywords.assertEqualsCaM(loginTitle.getText(), "Login to your account", "Wrong behavior - You not in login page after logout");
        uiKeywords.assertTrueCaM(emailField.isDisplayed(), "Email field is not display");
        uiKeywords.assertTrueCaM(passwordField.isDisplayed(), "Password field is not display");
        uiKeywords.assertTrueCaM(loginButton.isDisplayed(), "Login button is not display");

        driver.navigate().back();
        driver.navigate().refresh();

        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(logoutButton), "Wrong behavior - Logout Button is visible after refresh");
        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(deleteButton), "Wrong behavior - Delete Account is visible after refresh");
        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(loggedInButton), "Wrong behavior - Logged In Button is visible after refresh");
    }

}