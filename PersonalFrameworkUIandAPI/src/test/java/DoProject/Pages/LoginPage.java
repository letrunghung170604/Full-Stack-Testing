package DoProject.Pages;

import DoPrepare.Keywords.UiKeywords;
import DoProject.Locators.LoginLocator;
import org.openqa.selenium.HasCapabilities;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends LoginLocator {



    public LoginPage(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        uiKeywords = new UiKeywords(driver);
    }

    private String getBrowserName() {
        return ((HasCapabilities) driver).getCapabilities().getBrowserName().toLowerCase();
    }

    private boolean isEmailTypeMismatch() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Object result = js.executeScript("return arguments[0].validity.typeMismatch;", emailField);
        return result != null && Boolean.parseBoolean(result.toString());
    }

    private void assertCrossBrowserEmailFormatValidation(String expectedChromeMessageFragment) {
        String browserName = getBrowserName();
        String actualValidationMessage = uiKeywords.getValidationMessage(emailField);

        // Native browser validation text is browser-specific.
        // Chrome and Firefox do not guarantee the same exact wording.
        System.out.println("Browser name: " + browserName);
        System.out.println("Email validation message: " + actualValidationMessage);

        // Stable cross-browser checks.
        uiKeywords.assertTrueCaM(
                actualValidationMessage != null && !actualValidationMessage.trim().isEmpty(),
                "Validation message should not be empty for invalid email format."
        );

        uiKeywords.assertTrueCaM(
                isEmailTypeMismatch(),
                "Email field should remain invalid because the email format is incorrect."
        );

        // Keep the stronger text assertion only for Chromium browsers.
        if (browserName.contains("chrome") || browserName.contains("edge") || browserName.contains("firefox")) {
            uiKeywords.assertTrueCaM(
                    actualValidationMessage.contains(expectedChromeMessageFragment),
                    "Validation message is incorrect"
            );
        }
    }


    public void tcLogin001_shouldLoginSuccessfullyWithValidRegisteredCredentials(String emailValue, String passwordValue) throws InterruptedException {

        uiKeywords.assertUrlContains(loginUrl, "Wrong behavior - User is not on the Login page before submitting valid credentials.");

        uiKeywords.assertEqualsCaM(loginTitle.getText(), "Login to your account", "You not in login page");
        emailField.sendKeys(emailValue);
        passwordField.sendKeys(passwordValue);
        loginButton.click();

        uiKeywords.assertUrlToBe(dashboardUrl, "Wrong behavior - User is not redirected to the home page after submitting valid credentials.");
        uiKeywords.assertEqualsCaM(logoutButton.getText(), "Logout", "Logout Button not visible");
        uiKeywords.assertEqualsCaM(deleteButton.getText(), "Delete Account", "Delete Account not visible");
        uiKeywords.assertTrueCaM(loggedInButton.getText().contains("Logged in as"), "Logged In Button not visible");
    }

    public void tcLogin002_shouldBlockLoginWhenEmailIsEmpty(String passwordValue) throws InterruptedException {

        uiKeywords.assertUrlContains(loginUrl, "Wrong behavior - User is not on the Login page before submitting the form with empty email.");

        uiKeywords.assertEqualsCaM(loginTitle.getText(), "Login to your account", "You not in login page");
        passwordField.sendKeys(passwordValue);
        loginButton.click();
        uiKeywords.assertEqualsCaM(uiKeywords.getValidationMessage(emailField), "Please fill out this field.", "Validation message is incorrect");
        Thread.sleep(4000);
        uiKeywords.assertNotEqualsCaM(driver.getCurrentUrl(), dashboardUrl, "You are in Login page");
        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(logoutButton), "Logout Button is visible");
        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(deleteButton), "Delete Account is visible");
        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(loggedInButton), "Logged In Button is visible");
    }

    public void tcLogin003_shouldBlockLoginWhenPasswordIsEmpty(String emailValue) throws InterruptedException {

        uiKeywords.assertUrlContains(loginUrl, "Wrong behavior - User is not on the Login page before submitting the form with empty password.");

        uiKeywords.assertEqualsCaM(loginTitle.getText(), "Login to your account", "You not in login page");
        emailField.sendKeys(emailValue);
        loginButton.click();
        uiKeywords.assertEqualsCaM(uiKeywords.getValidationMessage(passwordField), "Please fill out this field.", "Validation message is incorrect");
        Thread.sleep(4000);
        uiKeywords.assertNotEqualsCaM(driver.getCurrentUrl(), dashboardUrl, "You are in Login page");
        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(logoutButton), "Logout Button is visible");
        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(deleteButton), "Delete Account is visible");
        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(loggedInButton), "Logged In Button is visible");
    }

    public void tcLogin004_shouldRejectLoginWhenEmailDoesNotContainAtSymbol(String emailValue, String passwordValue) throws InterruptedException {

        uiKeywords.assertUrlContains(loginUrl, "Wrong behavior - User is not on the Login page before submitting an invalid email without '@'.");

        uiKeywords.assertEqualsCaM(loginTitle.getText(), "Login to your account", "You not in login page");
        emailField.sendKeys(emailValue);
        passwordField.sendKeys(passwordValue);
        loginButton.click();

        assertCrossBrowserEmailFormatValidation("Please include an '@' in the email address.");

        Thread.sleep(4000);
        uiKeywords.assertNotEqualsCaM(driver.getCurrentUrl(), dashboardUrl, "You are in Login page");
        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(logoutButton), "Logout Button is visible");
        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(deleteButton), "Delete Account is visible");
        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(loggedInButton), "Logged In Button is visible");
    }

    public void tcLogin005_shouldRejectLoginWhenEmailDomainAfterAtIsIncomplete(String emailValue, String passwordValue) throws InterruptedException {

        uiKeywords.assertUrlContains(loginUrl, "Wrong behavior - User is not on the Login page before submitting an email ending with '@'.");

        uiKeywords.assertEqualsCaM(loginTitle.getText(), "Login to your account", "You not in login page");
        emailField.sendKeys(emailValue);
        passwordField.sendKeys(passwordValue);
        loginButton.click();

        assertCrossBrowserEmailFormatValidation("Please enter a part following '@'.");

        Thread.sleep(4000);
        uiKeywords.assertNotEqualsCaM(driver.getCurrentUrl(), dashboardUrl, "You are in Login page");
        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(logoutButton), "Logout Button is visible");
        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(deleteButton), "Delete Account is visible");
        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(loggedInButton), "Logged In Button is visible");
    }

    public void tcLogin006_shouldShowIncorrectCredentialsErrorWhenPasswordIsWrong(String emailValue, String passwordValue) throws InterruptedException {

        uiKeywords.assertUrlContains(loginUrl, "Wrong behavior - User is not on the Login page before submitting incorrect credentials.");

        uiKeywords.assertEqualsCaM(loginTitle.getText(), "Login to your account", "You not in login page");
        emailField.sendKeys(emailValue);
        passwordField.sendKeys(passwordValue);
        loginButton.click();
        uiKeywords.assertEqualsCaM(errorMessage.getText(), "Your email or password is incorrect!", "Error message fail");
        Thread.sleep(4000);
        uiKeywords.assertNotEqualsCaM(driver.getCurrentUrl(), dashboardUrl, "You are in Login page");
        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(logoutButton), "Logout Button is visible");
        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(deleteButton), "Delete Account is visible");
        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(loggedInButton), "Logged In Button is visible");
    }

    public void tcLogin007_shouldDisplayAllRequiredElementsOnLoginPage() {

        uiKeywords.assertUrlContains(loginUrl, "Wrong behavior - User is not on the Login page when verifying the required login UI elements.");

        uiKeywords.assertTrueCaM(loginTitle.isDisplayed(), "Login title is not display");
        uiKeywords.assertEqualsCaM(loginTitle.getText(), "Login to your account", "You not in login page");

        uiKeywords.assertTrueCaM(emailField.isDisplayed(), "Email field is not display");
        uiKeywords.assertTrueCaM(emailField.isEnabled(), "Email field is not enable");

        uiKeywords.assertTrueCaM(passwordField.isDisplayed(), "Password field is not display");
        uiKeywords.assertTrueCaM(passwordField.isEnabled(), "Password field is not enable");

        uiKeywords.assertTrueCaM(loginButton.isDisplayed(), "Login button is not display");
        uiKeywords.assertTrueCaM(loginButton.isEnabled(), "Login button is not enable");
    }

    public void tcLogin008_shouldBlockLoginWhenBothEmailAndPasswordAreEmpty() throws InterruptedException {

        uiKeywords.assertUrlContains(loginUrl, "Wrong behavior - User is not on the Login page before submitting the form with both email and password empty.");

        uiKeywords.assertEqualsCaM(loginTitle.getText(), "Login to your account", "You not in login page");
        loginButton.click();
        uiKeywords.assertEqualsCaM(uiKeywords.getValidationMessage(emailField), "Please fill out this field.", "Validation message is incorrect");
        Thread.sleep(4000);
        uiKeywords.assertNotEqualsCaM(driver.getCurrentUrl(), dashboardUrl, "You are in Login page");
        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(logoutButton), "Logout Button is visible");
        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(deleteButton), "Delete Account is visible");
        uiKeywords.assertFalseCaM(uiKeywords.isElementDisplayedSafe(loggedInButton), "Logged In Button is visible");
    }
}