package DoProject.Pages;

import DoPrepare.Keywords.UiKeywords;
import DoProject.Locators.PaymentLocator;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PaymentPage extends PaymentLocator {

    public PaymentPage(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        uiKeywords = new UiKeywords(driver);
    }

    public void loginSuccessfully(String emailValue, String passwordValue) throws InterruptedException {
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

    private void addFirstFeaturedProductToCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Actions actions = new Actions(driver);

        // Scroll the real product card into a stable viewport position.
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", firstFeaturedProductCard);
        wait.until(ExpectedConditions.visibilityOf(firstFeaturedProductCard));

        // Hover the actual product card instead of using hard-coded screen coordinates.
        actions.moveToElement(firstFeaturedProductCard)
                .pause(Duration.ofMillis(800))
                .perform();

        // Click the real Add to Cart control with mouse behavior.
        wait.until(ExpectedConditions.visibilityOf(addToCartButton));
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));

        actions.moveToElement(addToCartButton)
                .pause(Duration.ofMillis(300))
                .click()
                .perform();
    }

    private void clickViewCartFromModal() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Actions actions = new Actions(driver);

        // Wait until the modal and its link are fully ready.
        wait.until(ExpectedConditions.visibilityOf(cartModal));
        wait.until(ExpectedConditions.visibilityOf(viewCart));

        js.executeScript("arguments[0].scrollIntoView({block:'center'});", viewCart);

        try {
            // First attempt: standard native click.
            wait.until(ExpectedConditions.elementToBeClickable(viewCart)).click();
        } catch (WebDriverException e) {
            // Firefox can be stricter with modal links, so retry with Actions click.
            actions.moveToElement(viewCart)
                    .pause(Duration.ofMillis(300))
                    .click()
                    .perform();
        }
    }

    public void completeCheckout() throws InterruptedException {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        addFirstFeaturedProductToCart();
        clickViewCartFromModal();

        uiKeywords.assertUrlContains(cartUrl, "You not in cart page - wrong flow");
        uiKeywords.assertTrueCaM(proceedToCheckoutButton.isEnabled(), "Proceed To Checkout Button not enable to interact");
        proceedToCheckoutButton.click();

        uiKeywords.assertUrlContains(checkoutUrl, "You not in checkout page - wrong flow");
        uiKeywords.assertTrueCaM(placeOrderButton.isEnabled(), "Place Order Button not enable to interact");

        js.executeScript("arguments[0].scrollIntoView({block:'center'});", placeOrderButton);
        placeOrderButton.click();

        uiKeywords.assertUrlToBe(paymentUrl, "User is not on Payment page after completed checkout prerequisites.");
        uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "Payment page title is incorrect.");
    }

    public void tcPayment001_shouldBlockDirectAccessToPaymentWithoutCompletedCheckout() {

        driver.navigate().to(paymentUrl);

        String currentUrl = driver.getCurrentUrl();

        boolean redirectedToEarlierStep = currentUrl.contains("/checkout") || currentUrl.contains("/view_cart");

        boolean paymentFormUsable =
                uiKeywords.isElementDisplayedSafe(paymentTitle) &&
                        uiKeywords.isElementDisplayedSafe(nameOnCardField) &&
                        uiKeywords.isElementDisplayedSafe(cardNumberField) &&
                        uiKeywords.isElementDisplayedSafe(cvcField) &&
                        uiKeywords.isElementDisplayedSafe(expiryMonthField) &&
                        uiKeywords.isElementDisplayedSafe(expiryYearField) &&
                        uiKeywords.isElementDisplayedSafe(payAndConfirmOrderButton) &&
                        payAndConfirmOrderButton.isEnabled();

        uiKeywords.assertTrueCaM(redirectedToEarlierStep && !paymentFormUsable, "Wrong behavior - User can access usable Payment page directly without completed checkout");
    }

    public void tcPayment002_shouldDisplayRequiredPaymentFormAfterCompletedCheckout(String emailValue, String passwordValue) throws InterruptedException {

        loginSuccessfully(emailValue, passwordValue);
        completeCheckout();

        uiKeywords.assertTrueCaM(uiKeywords.isElementDisplayedSafe(paymentTitle), "Payment title is not displayed.");
        uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "Payment title text is incorrect.");

        uiKeywords.assertTrueCaM(uiKeywords.isElementDisplayedSafe(nameOnCardField), "Name on Card field is not displayed.");
        uiKeywords.assertTrueCaM(nameOnCardField.isEnabled(), "Name on Card field is displayed but not enabled.");

        uiKeywords.assertTrueCaM(uiKeywords.isElementDisplayedSafe(cardNumberField), "Card Number field is not displayed.");
        uiKeywords.assertTrueCaM(cardNumberField.isEnabled(), "Card Number field is displayed but not enabled.");

        uiKeywords.assertTrueCaM(uiKeywords.isElementDisplayedSafe(cvcField), "CVC field is not displayed.");
        uiKeywords.assertTrueCaM(cvcField.isEnabled(), "CVC field is displayed but not enabled.");

        uiKeywords.assertTrueCaM(uiKeywords.isElementDisplayedSafe(expiryMonthField), "Expiry Month field is not displayed.");
        uiKeywords.assertTrueCaM(expiryMonthField.isEnabled(), "Expiry Month field is displayed but not enabled.");

        uiKeywords.assertTrueCaM(uiKeywords.isElementDisplayedSafe(expiryYearField), "Expiry Year field is not displayed.");
        uiKeywords.assertTrueCaM(expiryYearField.isEnabled(), "Expiry Year field is displayed but not enabled.");

        uiKeywords.assertTrueCaM(uiKeywords.isElementDisplayedSafe(payAndConfirmOrderButton), "'Pay and Confirm Order' button is not displayed.");
        uiKeywords.assertTrueCaM(payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button is displayed but not enabled.");
        uiKeywords.assertTrueCaM(payAndConfirmOrderButton.getText().trim().equals("Pay and Confirm Order"), "Pay and Confirm Order button text is incorrect.");
    }

    public void tcPayment003_shouldBlockSubmissionWhenAllRequiredPaymentFieldsAreEmpty(String emailValue, String passwordValue) throws InterruptedException {

        loginSuccessfully(emailValue, passwordValue);
        completeCheckout();

        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(""), "Name on Card field is not empty.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(""), "Card Number field is not empty.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(""), "CVC field is not empty.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(""), "Expiry Month field is not empty.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(""), "Expiry Year field is not empty.");

        if (!payAndConfirmOrderButton.isEnabled())
        {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when all required fields are empty.");
        }
        else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when all required payment fields are empty.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when all required fields are empty.");
        }
    }

    public void tcPayment004_shouldBlockSubmissionWhenOnlyOneRequiredPaymentFieldIsFilled(String emailValue, String passwordValue, String nameOnCardValue, String cardNumberValue, String cvcValue, String expiryMonthValue, String expiryYearValue) throws InterruptedException {

        loginSuccessfully(emailValue, passwordValue);
        completeCheckout();

        // Case 1: Only Name on Card is filled
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(nameOnCardValue), "Name on Card field does not accept the entered value.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when only Name on Card is filled.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when only Name on Card is filled.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when only Name on Card is filled.");
        }

        // Case 2: Only Card Number is filled
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        cardNumberField.sendKeys(cardNumberValue);

        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(cardNumberValue), "Card Number field does not accept the entered value.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when only Card Number is filled.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when only Card Number is filled.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when only Card Number is filled.");
        }

        // Case 3: Only CVC is filled
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        cvcField.sendKeys(cvcValue);

        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(cvcValue), "CVC field does not accept the entered value.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when only CVC is filled.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when only CVC is filled.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when only CVC is filled.");
        }

        // Case 4: Only Expiry Month is filled
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        expiryMonthField.sendKeys(expiryMonthValue);

        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(expiryMonthValue), "Expiry Month field does not accept the entered value.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when only Expiry Month is filled.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when only Expiry Month is filled.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when only Expiry Month is filled.");
        }

        // Case 5: Only Expiry Year is filled
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        expiryYearField.sendKeys(expiryYearValue);

        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(expiryYearValue), "Expiry Year field does not accept the entered value.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when only Expiry Year is filled.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when only Expiry Year is filled.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when only Expiry Year is filled.");
        }
    }

    public void tcPayment005_shouldBlockSubmissionWhenOneRequiredFieldIsEmpty(String emailValue, String passwordValue, String nameOnCardValue, String cardNumberValue, String cvcValue, String expiryMonthValue, String expiryYearValue) throws InterruptedException {

        loginSuccessfully(emailValue, passwordValue);
        completeCheckout();

        // Case 1: Name on Card is empty
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        cardNumberField.sendKeys(cardNumberValue);
        cvcField.sendKeys(cvcValue);
        expiryMonthField.sendKeys(expiryMonthValue);
        expiryYearField.sendKeys(expiryYearValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(""), "Name on Card field is not empty.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(cardNumberValue), "Card Number field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(cvcValue), "CVC field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(expiryMonthValue), "Expiry Month field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(expiryYearValue), "Expiry Year field does not accept the entered value.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when Name on Card is empty.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when Name on Card is empty.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when Name on Card is empty.");
        }

        // Case 2: Card Number is empty
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        cvcField.sendKeys(cvcValue);
        expiryMonthField.sendKeys(expiryMonthValue);
        expiryYearField.sendKeys(expiryYearValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(nameOnCardValue), "Name on Card field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(""), "Card Number field is not empty.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(cvcValue), "CVC field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(expiryMonthValue), "Expiry Month field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(expiryYearValue), "Expiry Year field does not accept the entered value.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when Card Number is empty.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when Card Number is empty.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when Card Number is empty.");
        }

        // Case 3: CVC is empty
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        cardNumberField.sendKeys(cardNumberValue);
        expiryMonthField.sendKeys(expiryMonthValue);
        expiryYearField.sendKeys(expiryYearValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(nameOnCardValue), "Name on Card field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(cardNumberValue), "Card Number field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(""), "CVC field is not empty.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(expiryMonthValue), "Expiry Month field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(expiryYearValue), "Expiry Year field does not accept the entered value.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when CVC is empty.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when CVC is empty.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when CVC is empty.");
        }

        // Case 4: Expiry Month is empty
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        cardNumberField.sendKeys(cardNumberValue);
        cvcField.sendKeys(cvcValue);
        expiryYearField.sendKeys(expiryYearValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(nameOnCardValue), "Name on Card field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(cardNumberValue), "Card Number field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(cvcValue), "CVC field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(""), "Expiry Month field is not empty.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(expiryYearValue), "Expiry Year field does not accept the entered value.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when Expiry Month is empty.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when Expiry Month is empty.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when Expiry Month is empty.");
        }

        // Case 5: Expiry Year is empty
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        cardNumberField.sendKeys(cardNumberValue);
        cvcField.sendKeys(cvcValue);
        expiryMonthField.sendKeys(expiryMonthValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(nameOnCardValue), "Name on Card field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(cardNumberValue), "Card Number field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(cvcValue), "CVC field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(expiryMonthValue), "Expiry Month field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(""), "Expiry Year field is not empty.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when Expiry Year is empty.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when Expiry Year is empty.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when Expiry Year is empty.");
        }
    }

    public void tcPayment006_shouldBlockSubmissionWhenTwoRequiredFieldsAreEmpty(String emailValue, String passwordValue, String nameOnCardValue, String cardNumberValue, String cvcValue, String expiryMonthValue, String expiryYearValue) throws InterruptedException {

        loginSuccessfully(emailValue, passwordValue);
        completeCheckout();

        // Case 1: CVC and Expiry Month are empty
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        cardNumberField.sendKeys(cardNumberValue);
        expiryYearField.sendKeys(expiryYearValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(nameOnCardValue), "Name on Card field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(cardNumberValue), "Card Number field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(""), "CVC field is not empty.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(""), "Expiry Month field is not empty.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(expiryYearValue), "Expiry Year field does not accept the entered value.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when CVC and Expiry Month are empty.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when CVC and Expiry Month are empty.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when CVC and Expiry Month are empty.");
        }

        // Case 2: Card Number and CVC are empty
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        expiryMonthField.sendKeys(expiryMonthValue);
        expiryYearField.sendKeys(expiryYearValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(nameOnCardValue), "Name on Card field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(""), "Card Number field is not empty.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(""), "CVC field is not empty.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(expiryMonthValue), "Expiry Month field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(expiryYearValue), "Expiry Year field does not accept the entered value.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when Card Number and CVC are empty.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when Card Number and CVC are empty.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when Card Number and CVC are empty.");
        }

        // Case 3: Expiry Month and Expiry Year are empty
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        cardNumberField.sendKeys(cardNumberValue);
        cvcField.sendKeys(cvcValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(nameOnCardValue), "Name on Card field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(cardNumberValue), "Card Number field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(cvcValue), "CVC field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(""), "Expiry Month field is not empty.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(""), "Expiry Year field is not empty.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when Expiry Month and Expiry Year are empty.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when Expiry Month and Expiry Year are empty.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when Expiry Month and Expiry Year are empty.");
        }
    }


    public void tcPayment007_shouldValidateNameOnCardFieldCorrectly(String emailValue, String passwordValue, String validNameOnCardValue, String invalidNameWithNumberValue, String invalidNameWithSpecialCharacterValue, String cardNumberValue, String cvcValue, String expiryMonthValue, String expiryYearValue) throws InterruptedException {

        loginSuccessfully(emailValue, passwordValue);
        completeCheckout();

        // Case 1: Name on Card is empty
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        cardNumberField.sendKeys(cardNumberValue);
        cvcField.sendKeys(cvcValue);
        expiryMonthField.sendKeys(expiryMonthValue);
        expiryYearField.sendKeys(expiryYearValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(""), "Name on Card field is not empty.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(cardNumberValue), "Card Number field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(cvcValue), "CVC field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(expiryMonthValue), "Expiry Month field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(expiryYearValue), "Expiry Year field does not accept the entered value.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when Name on Card is empty.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when Name on Card is empty.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when Name on Card is empty.");
        }

        // Case 2: Name on Card contains valid alphabetic value
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(validNameOnCardValue);
        cardNumberField.sendKeys(cardNumberValue);
        cvcField.sendKeys(cvcValue);
        expiryMonthField.sendKeys(expiryMonthValue);
        expiryYearField.sendKeys(expiryYearValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(validNameOnCardValue), "Name on Card field does not accept valid value.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(cardNumberValue), "Card Number field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(cvcValue), "CVC field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(expiryMonthValue), "Expiry Month field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(expiryYearValue), "Expiry Year field does not accept the entered value.");

        uiKeywords.assertTrueCaM(payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should be enabled when Name on Card is valid and other fields are valid.");

        // Case 3: Name on Card contains number
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(invalidNameWithNumberValue);
        cardNumberField.sendKeys(cardNumberValue);
        cvcField.sendKeys(cvcValue);
        expiryMonthField.sendKeys(expiryMonthValue);
        expiryYearField.sendKeys(expiryYearValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(invalidNameWithNumberValue), "Name on Card field does not accept the entered value with number.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(cardNumberValue), "Card Number field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(cvcValue), "CVC field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(expiryMonthValue), "Expiry Month field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(expiryYearValue), "Expiry Year field does not accept the entered value.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when Name on Card contains number.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when Name on Card contains number.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when Name on Card contains number.");
        }

        // Case 4: Name on Card contains special character
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(invalidNameWithSpecialCharacterValue);
        cardNumberField.sendKeys(cardNumberValue);
        cvcField.sendKeys(cvcValue);
        expiryMonthField.sendKeys(expiryMonthValue);
        expiryYearField.sendKeys(expiryYearValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(invalidNameWithSpecialCharacterValue), "Name on Card field does not accept the entered value with special character.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(cardNumberValue), "Card Number field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(cvcValue), "CVC field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(expiryMonthValue), "Expiry Month field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(expiryYearValue), "Expiry Year field does not accept the entered value.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when Name on Card contains special character.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when Name on Card contains special character.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when Name on Card contains special character.");
        }
    }

    public void tcPayment008_shouldValidateCardNumberFieldCorrectly(String emailValue, String passwordValue, String nameOnCardValue, String validCardNumberValue, String invalidCardNumberWithAlphabetValue, String invalidCardNumberWithSpecialCharacterValue, String spacedCardNumberValue, String cvcValue, String expiryMonthValue, String expiryYearValue) throws InterruptedException {

        loginSuccessfully(emailValue, passwordValue);
        completeCheckout();

        // Case 1: Card Number is empty
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        cvcField.sendKeys(cvcValue);
        expiryMonthField.sendKeys(expiryMonthValue);
        expiryYearField.sendKeys(expiryYearValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(nameOnCardValue), "Name on Card field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(""), "Card Number field is not empty.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(cvcValue), "CVC field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(expiryMonthValue), "Expiry Month field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(expiryYearValue), "Expiry Year field does not accept the entered value.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when Card Number is empty.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when Card Number is empty.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when Card Number is empty.");
        }

        // Case 2: Card Number contains valid numeric value
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        cardNumberField.sendKeys(validCardNumberValue);
        cvcField.sendKeys(cvcValue);
        expiryMonthField.sendKeys(expiryMonthValue);
        expiryYearField.sendKeys(expiryYearValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(nameOnCardValue), "Name on Card field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(validCardNumberValue), "Card Number field does not accept valid numeric value.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(cvcValue), "CVC field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(expiryMonthValue), "Expiry Month field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(expiryYearValue), "Expiry Year field does not accept the entered value.");

        uiKeywords.assertTrueCaM(payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should be enabled when Card Number is valid and other fields are valid.");

        // Case 3: Card Number contains alphabetic characters
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        cardNumberField.sendKeys(invalidCardNumberWithAlphabetValue);
        cvcField.sendKeys(cvcValue);
        expiryMonthField.sendKeys(expiryMonthValue);
        expiryYearField.sendKeys(expiryYearValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(nameOnCardValue), "Name on Card field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(invalidCardNumberWithAlphabetValue), "Card Number field does not accept alphabetic input as entered.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(cvcValue), "CVC field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(expiryMonthValue), "Expiry Month field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(expiryYearValue), "Expiry Year field does not accept the entered value.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when Card Number contains alphabetic characters.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when Card Number contains alphabetic characters.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when Card Number contains alphabetic characters.");
        }

        // Case 4: Card Number contains special characters
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        cardNumberField.sendKeys(invalidCardNumberWithSpecialCharacterValue);
        cvcField.sendKeys(cvcValue);
        expiryMonthField.sendKeys(expiryMonthValue);
        expiryYearField.sendKeys(expiryYearValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(nameOnCardValue), "Name on Card field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(invalidCardNumberWithSpecialCharacterValue), "Card Number field does not accept special-character input as entered.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(cvcValue), "CVC field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(expiryMonthValue), "Expiry Month field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(expiryYearValue), "Expiry Year field does not accept the entered value.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when Card Number contains special characters.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when Card Number contains special characters.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when Card Number contains special characters.");
        }

        // Case 5: Card Number contains spaces / spaced format
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        cardNumberField.sendKeys(spacedCardNumberValue);
        cvcField.sendKeys(cvcValue);
        expiryMonthField.sendKeys(expiryMonthValue);
        expiryYearField.sendKeys(expiryYearValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(nameOnCardValue), "Name on Card field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(cvcValue), "CVC field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(expiryMonthValue), "Expiry Month field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(expiryYearValue), "Expiry Year field does not accept the entered value.");

        String actualCardNumberValue = cardNumberField.getAttribute("value").trim();

        if (actualCardNumberValue.equals(spacedCardNumberValue)) {
            if (!payAndConfirmOrderButton.isEnabled()) {
                uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when Card Number contains spaces.");
            } else {
                payAndConfirmOrderButton.click();
                uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when Card Number contains spaces.");
                uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when Card Number contains spaces.");
            }
        } else {
            uiKeywords.assertTrueCaM(actualCardNumberValue.equals(validCardNumberValue), "Spaced Card Number is neither preserved as entered nor normalized to the valid supported numeric format.");
            uiKeywords.assertTrueCaM(payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should be enabled when spaced Card Number is normalized to a valid supported numeric format.");
        }
    }

    public void tcPayment009_shouldValidateCvcFieldCorrectly(String emailValue, String passwordValue, String nameOnCardValue, String cardNumberValue, String validCvcValue, String lessThanThreeDigitsCvcValue, String moreThanThreeDigitsCvcValue, String boundaryValidCvcValue, String alphabeticCvcValue, String spacedCvcValue, String specialCharacterCvcValue, String expiryMonthValue, String expiryYearValue) throws InterruptedException {

        loginSuccessfully(emailValue, passwordValue);
        completeCheckout();

        // Case 1: CVC is empty
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        cardNumberField.sendKeys(cardNumberValue);
        expiryMonthField.sendKeys(expiryMonthValue);
        expiryYearField.sendKeys(expiryYearValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(nameOnCardValue), "Name on Card field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(cardNumberValue), "Card Number field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(""), "CVC field is not empty.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(expiryMonthValue), "Expiry Month field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(expiryYearValue), "Expiry Year field does not accept the entered value.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when CVC is empty.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when CVC is empty.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when CVC is empty.");
        }

        // Case 2: CVC contains valid 3-digit value
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        cardNumberField.sendKeys(cardNumberValue);
        cvcField.sendKeys(validCvcValue);
        expiryMonthField.sendKeys(expiryMonthValue);
        expiryYearField.sendKeys(expiryYearValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(nameOnCardValue), "Name on Card field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(cardNumberValue), "Card Number field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(validCvcValue), "CVC field does not accept valid 3-digit value.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(expiryMonthValue), "Expiry Month field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(expiryYearValue), "Expiry Year field does not accept the entered value.");

        uiKeywords.assertTrueCaM(payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should be enabled when CVC is valid and other fields are valid.");

        // Case 3: CVC contains fewer than 3 digits
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        cardNumberField.sendKeys(cardNumberValue);
        cvcField.sendKeys(lessThanThreeDigitsCvcValue);
        expiryMonthField.sendKeys(expiryMonthValue);
        expiryYearField.sendKeys(expiryYearValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(nameOnCardValue), "Name on Card field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(cardNumberValue), "Card Number field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(lessThanThreeDigitsCvcValue), "CVC field does not accept the entered value with fewer than 3 digits.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(expiryMonthValue), "Expiry Month field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(expiryYearValue), "Expiry Year field does not accept the entered value.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when CVC has fewer than 3 digits.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when CVC has fewer than 3 digits.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when CVC has fewer than 3 digits.");
        }

        // Case 4: CVC contains more than 3 digits
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        cardNumberField.sendKeys(cardNumberValue);
        cvcField.sendKeys(moreThanThreeDigitsCvcValue);
        expiryMonthField.sendKeys(expiryMonthValue);
        expiryYearField.sendKeys(expiryYearValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(nameOnCardValue), "Name on Card field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(cardNumberValue), "Card Number field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(moreThanThreeDigitsCvcValue), "CVC field does not accept the entered value with more than 3 digits.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(expiryMonthValue), "Expiry Month field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(expiryYearValue), "Expiry Year field does not accept the entered value.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when CVC has more than 3 digits.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when CVC has more than 3 digits.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when CVC has more than 3 digits.");
        }

        // Case 5: CVC contains exactly 3 digits again as boundary confirmation
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        cardNumberField.sendKeys(cardNumberValue);
        cvcField.sendKeys(boundaryValidCvcValue);
        expiryMonthField.sendKeys(expiryMonthValue);
        expiryYearField.sendKeys(expiryYearValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(nameOnCardValue), "Name on Card field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(cardNumberValue), "Card Number field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(boundaryValidCvcValue), "CVC field does not accept boundary valid 3-digit value.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(expiryMonthValue), "Expiry Month field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(expiryYearValue), "Expiry Year field does not accept the entered value.");

        uiKeywords.assertTrueCaM(payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should be enabled when CVC contains exactly 3 valid digits.");

        // Case 6: CVC contains alphabetic characters
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        cardNumberField.sendKeys(cardNumberValue);
        cvcField.sendKeys(alphabeticCvcValue);
        expiryMonthField.sendKeys(expiryMonthValue);
        expiryYearField.sendKeys(expiryYearValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(nameOnCardValue), "Name on Card field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(cardNumberValue), "Card Number field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(alphabeticCvcValue), "CVC field does not accept alphabetic input as entered.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(expiryMonthValue), "Expiry Month field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(expiryYearValue), "Expiry Year field does not accept the entered value.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when CVC contains alphabetic characters.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when CVC contains alphabetic characters.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when CVC contains alphabetic characters.");
        }

        // Case 7: CVC contains spaces
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        cardNumberField.sendKeys(cardNumberValue);
        cvcField.sendKeys(spacedCvcValue);
        expiryMonthField.sendKeys(expiryMonthValue);
        expiryYearField.sendKeys(expiryYearValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(nameOnCardValue), "Name on Card field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(cardNumberValue), "Card Number field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(spacedCvcValue), "CVC field does not accept spaced input as entered.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(expiryMonthValue), "Expiry Month field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(expiryYearValue), "Expiry Year field does not accept the entered value.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when CVC contains spaces.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when CVC contains spaces.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when CVC contains spaces.");
        }

        // Case 8: CVC contains special characters
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        cardNumberField.sendKeys(cardNumberValue);
        cvcField.sendKeys(specialCharacterCvcValue);
        expiryMonthField.sendKeys(expiryMonthValue);
        expiryYearField.sendKeys(expiryYearValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(nameOnCardValue), "Name on Card field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(cardNumberValue), "Card Number field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(specialCharacterCvcValue), "CVC field does not accept special-character input as entered.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(expiryMonthValue), "Expiry Month field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(expiryYearValue), "Expiry Year field does not accept the entered value.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when CVC contains special characters.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when CVC contains special characters.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when CVC contains special characters.");
        }
    }

    public void tcPayment010_shouldValidateExpiryDateFieldsCorrectly(String emailValue, String passwordValue, String nameOnCardValue, String cardNumberValue, String cvcValue, String validExpiryMonthValue, String validFutureExpiryYearValue, String invalidExpiryMonthFormatValue, String invalidExpiryYearFormatValue, String invalidNonRealExpiryMonthValue, String invalidNonRealExpiryYearValue, String pastExpiryMonthValue, String pastExpiryYearValue) throws InterruptedException {

        loginSuccessfully(emailValue, passwordValue);
        completeCheckout();

        // Case 1: MM and YYYY are empty
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        cardNumberField.sendKeys(cardNumberValue);
        cvcField.sendKeys(cvcValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(nameOnCardValue), "Name on Card field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(cardNumberValue), "Card Number field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(cvcValue), "CVC field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(""), "Expiry Month field is not empty.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(""), "Expiry Year field is not empty.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when MM and YYYY are empty.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when MM and YYYY are empty.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when MM and YYYY are empty.");
        }

        // Case 2: Valid future expiry date
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        cardNumberField.sendKeys(cardNumberValue);
        cvcField.sendKeys(cvcValue);
        expiryMonthField.sendKeys(validExpiryMonthValue);
        expiryYearField.sendKeys(validFutureExpiryYearValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(nameOnCardValue), "Name on Card field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(cardNumberValue), "Card Number field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(cvcValue), "CVC field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(validExpiryMonthValue), "Expiry Month field does not accept valid future month value.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(validFutureExpiryYearValue), "Expiry Year field does not accept valid future year value.");

        uiKeywords.assertTrueCaM(payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should be enabled when MM and YYYY contain a valid future expiry date.");

        // Case 3: Invalid format values (example: MM = 1, YYYY = 20)
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        cardNumberField.sendKeys(cardNumberValue);
        cvcField.sendKeys(cvcValue);
        expiryMonthField.sendKeys(invalidExpiryMonthFormatValue);
        expiryYearField.sendKeys(invalidExpiryYearFormatValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(nameOnCardValue), "Name on Card field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(cardNumberValue), "Card Number field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(cvcValue), "CVC field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(invalidExpiryMonthFormatValue), "Expiry Month field does not accept invalid format value as entered.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(invalidExpiryYearFormatValue), "Expiry Year field does not accept invalid format value as entered.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when MM/YYYY format is invalid.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when MM/YYYY format is invalid.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when MM/YYYY format is invalid.");
        }

        // Case 4: Invalid non-real expiry values (example: MM = 13, YYYY = abcd)
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        cardNumberField.sendKeys(cardNumberValue);
        cvcField.sendKeys(cvcValue);
        expiryMonthField.sendKeys(invalidNonRealExpiryMonthValue);
        expiryYearField.sendKeys(invalidNonRealExpiryYearValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(nameOnCardValue), "Name on Card field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(cardNumberValue), "Card Number field does not accept the entered value.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(cvcValue), "CVC field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(invalidNonRealExpiryMonthValue), "Expiry Month field does not accept non-real invalid value as entered.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(invalidNonRealExpiryYearValue), "Expiry Year field does not accept non-real invalid value as entered.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when MM/YYYY values are not valid real expiry values.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when MM/YYYY values are not valid real expiry values.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when MM/YYYY values are not valid real expiry values.");
        }

        // Case 5a: MM is filled, YYYY is empty
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        cardNumberField.sendKeys(cardNumberValue);
        cvcField.sendKeys(cvcValue);
        expiryMonthField.sendKeys(validExpiryMonthValue);

        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(validExpiryMonthValue), "Expiry Month field does not accept the entered value.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(""), "Expiry Year field is not empty when only MM should be filled.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when MM is filled but YYYY is empty.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when MM is filled but YYYY is empty.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when MM is filled but YYYY is empty.");
        }

        // Case 5b: YYYY is filled, MM is empty
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        cardNumberField.sendKeys(cardNumberValue);
        cvcField.sendKeys(cvcValue);
        expiryYearField.sendKeys(validFutureExpiryYearValue);

        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(""), "Expiry Month field is not empty when only YYYY should be filled.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(validFutureExpiryYearValue), "Expiry Year field does not accept the entered value.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when YYYY is filled but MM is empty.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when YYYY is filled but MM is empty.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when YYYY is filled but MM is empty.");
        }

        // Case 6: Past expiry date
        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        cardNumberField.sendKeys(cardNumberValue);
        cvcField.sendKeys(cvcValue);
        expiryMonthField.sendKeys(pastExpiryMonthValue);
        expiryYearField.sendKeys(pastExpiryYearValue);

        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(pastExpiryMonthValue), "Expiry Month field does not accept the past month value.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(pastExpiryYearValue), "Expiry Year field does not accept the past year value.");

        if (!payAndConfirmOrderButton.isEnabled()) {
            uiKeywords.assertTrueCaM(!payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button should remain disabled when expiry date is in the past.");
        } else {
            payAndConfirmOrderButton.click();
            uiKeywords.assertUrlToBe(paymentUrl, "Submission should not proceed when expiry date is in the past.");
            uiKeywords.assertTrueCaM(paymentTitle.getText().trim().equals("Payment"), "User should remain on Payment page when expiry date is in the past.");
        }
    }

    public void tcPayment011_shouldPlaceOrderSuccessfullyWithValidPaymentDetails(String emailValue, String passwordValue, String nameOnCardValue, String cardNumberValue, String cvcValue, String expiryMonthValue, String expiryYearValue) throws InterruptedException {

        loginSuccessfully(emailValue, passwordValue);
        completeCheckout();

        nameOnCardField.clear();
        cardNumberField.clear();
        cvcField.clear();
        expiryMonthField.clear();
        expiryYearField.clear();

        nameOnCardField.sendKeys(nameOnCardValue);
        cardNumberField.sendKeys(cardNumberValue);
        cvcField.sendKeys(cvcValue);
        expiryMonthField.sendKeys(expiryMonthValue);
        expiryYearField.sendKeys(expiryYearValue);

        uiKeywords.assertTrueCaM(nameOnCardField.getAttribute("value").trim().equals(nameOnCardValue), "Name on Card field does not accept the entered valid value.");
        uiKeywords.assertTrueCaM(cardNumberField.getAttribute("value").trim().equals(cardNumberValue), "Card Number field does not accept the entered valid value.");
        uiKeywords.assertTrueCaM(cvcField.getAttribute("value").trim().equals(cvcValue), "CVC field does not accept the entered valid value.");
        uiKeywords.assertTrueCaM(expiryMonthField.getAttribute("value").trim().equals(expiryMonthValue), "Expiry Month field does not accept the entered valid value.");
        uiKeywords.assertTrueCaM(expiryYearField.getAttribute("value").trim().equals(expiryYearValue), "Expiry Year field does not accept the entered valid value.");

        uiKeywords.assertTrueCaM(uiKeywords.isElementDisplayedSafe(payAndConfirmOrderButton), "'Pay and Confirm Order' button is not displayed.");
        uiKeywords.assertTrueCaM(payAndConfirmOrderButton.isEnabled(), "'Pay and Confirm Order' button is not enabled when all payment details are valid.");

        payAndConfirmOrderButton.click();

        uiKeywords.assertUrlContains(orderPlacedUrl, "User is not redirected to payment_done page after successful payment submission.");


        uiKeywords.assertTrueCaM(uiKeywords.isElementDisplayedSafe(orderPlacedTitle), "Order Placed title is not displayed after successful payment submission.");
        uiKeywords.assertTrueCaM(orderPlacedTitle.getText().trim().equals("ORDER PLACED!"), "Order Placed title text is incorrect after successful payment submission.");

    }
}
