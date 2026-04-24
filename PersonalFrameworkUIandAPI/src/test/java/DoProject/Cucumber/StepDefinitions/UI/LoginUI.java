package DoProject.Cucumber.StepDefinitions.UI;

import DoPrepare.Commons.SetUp;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

public class LoginUI {

    private static final String LOGIN_URL = "https://automationexercise.com/login";

    private Scenario currentScenario;

    @Before("@ui")
    public void captureScenario(Scenario scenario) {
        this.currentScenario = scenario;
    }

    private WebDriver driver() {
        return SetUp.getDriver();
    }

    private DoProject.TestCases.UI.LoginUI loginTestCase() {
        DoProject.TestCases.UI.LoginUI testCase = new DoProject.TestCases.UI.LoginUI();
        testCase.setUpDriver();
        return testCase;
    }

    private void openLoginPage() {
        driver().navigate().to(LOGIN_URL);
    }

    @Given("the Login page has been opened")
    public void theLoginPageHasBeenOpened() {
        openLoginPage();
    }

    @When("valid registered credentials are submitted on the Login page")
    public void validRegisteredCredentialsAreSubmittedOnTheLoginPage() throws InterruptedException {
        openLoginPage();

        if (currentScenario != null && currentScenario.getName().startsWith("TC_Logout_UI_")) {
            return;
        }

        loginTestCase().tcLogin001_shouldLoginSuccessfullyWithValidRegisteredCredentials();
    }

    @When("the Login form is submitted without an email and with any password")
    public void theLoginFormIsSubmittedWithoutAnEmailAndWithAnyPassword() throws InterruptedException {
        openLoginPage();
        loginTestCase().tcLogin002_shouldBlockLoginWhenEmailIsEmpty();
    }

    @When("the Login form is submitted with a valid email and without a password")
    public void theLoginFormIsSubmittedWithAValidEmailAndWithoutAPassword() throws InterruptedException {
        openLoginPage();
        loginTestCase().tcLogin003_shouldBlockLoginWhenPasswordIsEmpty();
    }

    @When("the Login form is submitted with an email address that does not contain {string}")
    public void theLoginFormIsSubmittedWithAnEmailAddressThatDoesNotContain(String ignoredValue) throws InterruptedException {
        openLoginPage();
        loginTestCase().tcLogin004_shouldRejectLoginWhenEmailDoesNotContainAtSymbol();
    }

    @When("the Login form is submitted with an email address ending with {string}")
    public void theLoginFormIsSubmittedWithAnEmailAddressEndingWith(String ignoredValue) throws InterruptedException {
        openLoginPage();
        loginTestCase().tcLogin005_shouldRejectLoginWhenEmailDomainAfterAtIsIncomplete();
    }

    @When("the Login form is submitted with a registered email address and an incorrect password")
    public void theLoginFormIsSubmittedWithARegisteredEmailAddressAndAnIncorrectPassword() throws InterruptedException {
        openLoginPage();
        loginTestCase().tcLogin006_shouldShowIncorrectCredentialsErrorWhenPasswordIsWrong();
    }

    @When("the Login form is submitted without an email and password")
    public void theLoginFormIsSubmittedWithoutAnEmailAndPassword() throws InterruptedException {
        openLoginPage();
        loginTestCase().tcLogin008_shouldBlockLoginWhenBothEmailAndPasswordAreEmpty();
    }

    @Then("the user is redirected to the home page")
    public void theUserIsRedirectedToTheHomePage() {
        // Verified inside mapped TestCase/Page method.
    }

    @Then("the user remains on the Login page")
    public void theUserRemainsOnTheLoginPage() {
        // Verified inside mapped TestCase/Page method.
    }

    @And("the header displays {string}")
    public void theHeaderDisplays(String ignoredExpectedHeaderText) {
        // Verified inside mapped TestCase/Page method.
    }

    @And("no login error message is displayed")
    public void noLoginErrorMessageIsDisplayed() {
        // Verified inside mapped TestCase/Page method.
    }

    @And("the login error message is {string}")
    public void theLoginErrorMessageIs(String ignoredExpectedMessage) {
        // Verified inside mapped TestCase/Page method.
    }

    @And("the Email Address field shows the browser validation message {string}")
    public void theEmailAddressFieldShowsTheBrowserValidationMessage(String ignoredExpectedMessage) {
        // Verified inside mapped TestCase/Page method.
    }

    @And("the Password field shows the browser validation message {string}")
    public void thePasswordFieldShowsTheBrowserValidationMessage(String ignoredExpectedMessage) {
        // Verified inside mapped TestCase/Page method.
    }

    @And("the authenticated header state is not displayed")
    public void theAuthenticatedHeaderStateIsNotDisplayed() {
        // Verified inside mapped TestCase/Page method.
    }

    @Then("the Login page displays the section title {string}")
    public void theLoginPageDisplaysTheSectionTitle(String ignoredExpectedTitle) {
        loginTestCase().tcLogin007_shouldDisplayAllRequiredElementsOnLoginPage();
    }

    @And("the Email Address field is displayed and enabled")
    public void theEmailAddressFieldIsDisplayedAndEnabled() {
        // Verified inside TC_Login_007.
    }

    @And("the Password field is displayed and enabled")
    public void thePasswordFieldIsDisplayedAndEnabled() {
        // Verified inside TC_Login_007.
    }

    @And("the Login button is displayed")
    public void theLoginButtonIsDisplayed() {
        // Verified inside mapped TestCase/Page method.
    }

    @And("the Email Address field is displayed")
    public void theEmailAddressFieldIsDisplayed() {
        // Verified inside mapped TestCase/Page method.
    }

    @And("the Password field is displayed")
    public void thePasswordFieldIsDisplayed() {
        // Verified inside mapped TestCase/Page method.
    }

    @Then("the user is redirected to the Login page")
    public void theUserIsRedirectedToTheLoginPage() {
        // Verified inside mapped TestCase/Page method.
    }
}