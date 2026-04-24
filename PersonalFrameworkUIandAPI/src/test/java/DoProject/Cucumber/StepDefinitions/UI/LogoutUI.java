package DoProject.Cucumber.StepDefinitions.UI;

import DoPrepare.Commons.SetUp;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

public class LogoutUI {

    private static final String LOGIN_URL = "https://automationexercise.com/login";

    private Scenario currentScenario;

    @Before("@ui")
    public void captureScenario(Scenario scenario) {
        this.currentScenario = scenario;
    }

    private WebDriver driver() {
        return SetUp.getDriver();
    }

    private DoProject.TestCases.UI.LogoutUI logoutTestCase() {
        DoProject.TestCases.UI.LogoutUI testCase = new DoProject.TestCases.UI.LogoutUI();
        testCase.setUpDriver();
        return testCase;
    }

    private void openLoginPage() {
        driver().navigate().to(LOGIN_URL);
    }

    @When("Logout is clicked from the header")
    public void logoutIsClickedFromTheHeader() {
        if (currentScenario == null) {
            return;
        }

        String scenarioName = currentScenario.getName();

        // TC_Logout_UI_001 should execute here because this is the first unique action step.
        if (scenarioName.startsWith("TC_Logout_UI_001")) {
            openLoginPage();
            logoutTestCase().tcLogout001_shouldLogoutSuccessfullyFromHeaderAndReturnToLoginPage();
        }

        // TC_Logout_UI_003 and TC_Logout_UI_004 should not execute here.
        // Their full flows are executed in later unique steps.
    }

    @When("the user navigates to the Products page")
    public void theUserNavigatesToTheProductsPage() {
        if (currentScenario != null && currentScenario.getName().startsWith("TC_Logout_UI_002")) {
            openLoginPage();
            logoutTestCase().tcLogout002_shouldAllowLogoutFromNonHomeAuthenticatedPage();
        }
    }

    @Then("the Logout button is enabled")
    public void theLogoutButtonIsEnabled() {
        // Verified inside TC_Logout_002.
    }

    @When("the user navigates directly to the Checkout page URL")
    public void theUserNavigatesDirectlyToTheCheckoutPageUrl() {
        openLoginPage();
        logoutTestCase().tcLogout003_shouldBlockProtectedPageAccessAfterLogoutViaDirectUrl();
    }

    @When("the browser Back button is clicked")
    public void theBrowserBackButtonIsClicked() {
        // This step is part of TC_Logout_UI_004 flow.
        // The full validation is executed at the refresh step.
    }

    @When("the page is refreshed")
    public void thePageIsRefreshed() {
        openLoginPage();
        logoutTestCase().tcLogout004_shouldNotRestoreUsableAuthenticatedStateWhenNavigatingBackAfterLogout();
    }
}