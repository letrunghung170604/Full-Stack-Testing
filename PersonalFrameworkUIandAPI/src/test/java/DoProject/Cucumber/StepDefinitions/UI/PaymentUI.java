package DoProject.Cucumber.StepDefinitions.UI;

import DoPrepare.Commons.SetUp;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

public class PaymentUI {

    private static final String LOGIN_URL = "https://automationexercise.com/login";

    private WebDriver driver() {
        return SetUp.getDriver();
    }

    private DoProject.TestCases.UI.PaymentUI paymentTestCase() {
        DoProject.TestCases.UI.PaymentUI testCase = new DoProject.TestCases.UI.PaymentUI();
        testCase.setUpDriver();
        return testCase;
    }

    private void openLoginPage() {
        driver().navigate().to(LOGIN_URL);
    }

    @Given("the user has not completed the checkout prerequisites in the current session")
    public void theUserHasNotCompletedTheCheckoutPrerequisitesInTheCurrentSession() {
        // No setup is needed here.
    }

    @When("the user navigates directly to the Payment page URL")
    public void theUserNavigatesDirectlyToThePaymentPageUrl() {
        paymentTestCase().tcPayment001_shouldBlockDirectAccessToPaymentWithoutCompletedCheckout();
    }

    @Then("the Payment page is not usable")
    public void thePaymentPageIsNotUsable() {
        // Verified inside TC_Payment_001.
    }

    @And("the user is redirected to an earlier step or shown an invalid state consistent with website behavior")
    public void theUserIsRedirectedToAnEarlierStepOrShownAnInvalidStateConsistentWithWebsiteBehavior() {
        // Verified inside TC_Payment_001.
    }

    @Given("the user has completed the checkout prerequisites and opened the Payment page")
    public void theUserHasCompletedTheCheckoutPrerequisitesAndOpenedThePaymentPage() {
        // Intentionally left empty.
        // Each mapped TestCase method performs its own setup.
    }

    @Then("the Payment page title is {string}")
    public void thePaymentPageTitleIs(String ignoredExpectedTitle) throws InterruptedException {
        openLoginPage();
        paymentTestCase().tcPayment002_shouldDisplayRequiredPaymentFormAfterCompletedCheckout();
    }

    @And("the Name on Card field is displayed and enabled")
    public void theNameOnCardFieldIsDisplayedAndEnabled() {
        // Verified inside TC_Payment_002.
    }

    @And("the Card Number field is displayed and enabled")
    public void theCardNumberFieldIsDisplayedAndEnabled() {
        // Verified inside TC_Payment_002.
    }

    @And("the CVC field is displayed and enabled")
    public void theCvcFieldIsDisplayedAndEnabled() {
        // Verified inside TC_Payment_002.
    }

    @And("the Expiry Month field is displayed and enabled")
    public void theExpiryMonthFieldIsDisplayedAndEnabled() {
        // Verified inside TC_Payment_002.
    }

    @And("the Expiry Year field is displayed and enabled")
    public void theExpiryYearFieldIsDisplayedAndEnabled() {
        // Verified inside TC_Payment_002.
    }

    @And("the {string} button is displayed and enabled")
    public void theButtonIsDisplayedAndEnabled(String ignoredButtonText) {
        // Verified inside TC_Payment_002.
    }

    @When("the payment form is submitted with all required fields empty")
    public void thePaymentFormIsSubmittedWithAllRequiredFieldsEmpty() throws InterruptedException {
        openLoginPage();
        paymentTestCase().tcPayment003_shouldBlockSubmissionWhenAllRequiredPaymentFieldsAreEmpty();
    }

    @When("only one required payment field is filled and the others remain empty")
    public void onlyOneRequiredPaymentFieldIsFilledAndTheOthersRemainEmpty() throws InterruptedException {
        openLoginPage();
        paymentTestCase().tcPayment004_shouldBlockSubmissionWhenOnlyOneRequiredPaymentFieldIsFilled();
    }

    @When("valid payment details are entered except one required field")
    public void validPaymentDetailsAreEnteredExceptOneRequiredField() throws InterruptedException {
        openLoginPage();
        paymentTestCase().tcPayment005_shouldBlockSubmissionWhenOneRequiredFieldIsEmpty();
    }

    @When("valid payment details are entered except two required fields")
    public void validPaymentDetailsAreEnteredExceptTwoRequiredFields() throws InterruptedException {
        openLoginPage();
        paymentTestCase().tcPayment006_shouldBlockSubmissionWhenTwoRequiredFieldsAreEmpty();
    }

    @When("the Name on Card field is validated with empty, valid, numeric, and special-character inputs")
    public void theNameOnCardFieldIsValidatedWithEmptyValidNumericAndSpecialCharacterInputs() throws InterruptedException {
        openLoginPage();
        paymentTestCase().tcPayment007_shouldValidateNameOnCardFieldCorrectly();
    }

    @When("the Card Number field is validated with empty, valid, alphabetic, special-character, and spaced inputs")
    public void theCardNumberFieldIsValidatedWithEmptyValidAlphabeticSpecialCharacterAndSpacedInputs() throws InterruptedException {
        openLoginPage();
        paymentTestCase().tcPayment008_shouldValidateCardNumberFieldCorrectly();
    }

    @When("the CVC field is validated with empty, valid, short, long, alphabetic, spaced, and special-character inputs")
    public void theCvcFieldIsValidatedWithEmptyValidShortLongAlphabeticSpacedAndSpecialCharacterInputs() throws InterruptedException {
        openLoginPage();
        paymentTestCase().tcPayment009_shouldValidateCvcFieldCorrectly();
    }

    @When("the Expiration Date fields are validated with empty, valid, invalid-format, invalid-value, incomplete, and past-date inputs")
    public void theExpirationDateFieldsAreValidatedWithEmptyValidInvalidFormatInvalidValueIncompleteAndPastDateInputs() throws InterruptedException {
        openLoginPage();
        paymentTestCase().tcPayment010_shouldValidateExpiryDateFieldsCorrectly();
    }

    @When("valid payment details are submitted")
    public void validPaymentDetailsAreSubmitted() throws InterruptedException {
        openLoginPage();
        paymentTestCase().tcPayment011_shouldPlaceOrderSuccessfullyWithValidPaymentDetails();
    }

    @Then("the user remains on the Payment page")
    public void theUserRemainsOnThePaymentPage() {
        // Verified inside the mapped TestCase/Page method.
    }

    @And("submission does not proceed to the order confirmation page")
    public void submissionDoesNotProceedToTheOrderConfirmationPage() {
        // Verified inside the mapped TestCase/Page method.
    }

    @Then("the payment form enforces Name on Card validation correctly")
    public void thePaymentFormEnforcesNameOnCardValidationCorrectly() {
        // Verified inside TC_Payment_007.
    }

    @Then("the payment form enforces Card Number validation correctly")
    public void thePaymentFormEnforcesCardNumberValidationCorrectly() {
        // Verified inside TC_Payment_008.
    }

    @Then("the payment form enforces CVC validation correctly")
    public void thePaymentFormEnforcesCvcValidationCorrectly() {
        // Verified inside TC_Payment_009.
    }

    @Then("the payment form enforces Expiration Date validation correctly")
    public void thePaymentFormEnforcesExpirationDateValidationCorrectly() {
        // Verified inside TC_Payment_010.
    }

    @Then("the user is redirected to the order confirmation page")
    public void theUserIsRedirectedToTheOrderConfirmationPage() {
        // Verified inside TC_Payment_011.
    }

    @And("the page URL contains {string}")
    public void thePageUrlContains(String ignoredExpectedUrlPart) {
        // Verified inside TC_Payment_011.
    }

    @And("the page title is {string}")
    public void thePageTitleIs(String ignoredExpectedTitle) {
        // Verified inside TC_Payment_011.
    }
}