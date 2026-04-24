package DoProject.TestCases.UI;

import DoPrepare.Commons.SetUp;
import DoPrepare.Helpers.CaptureHelp;
import DoPrepare.Keywords.UiKeywords;
import DoProject.Pages.PaymentPage;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Map;

public class PaymentUI extends SetUp {

    private static final String EXCEL_FILE_PATH = System.getProperty("user.dir") + "/src/test/resources/TestData/DataUI.xlsx";
    private static final String SHEET_NAME = "PaymentData";

    private WebDriver driver;
    private UiKeywords uiKeywords;
    private PaymentPage payment;

    @BeforeMethod
    public void setUpDriver() {
        driver = getDriver();
        uiKeywords = new UiKeywords(driver);
        payment = new PaymentPage(driver);
    }


    @AfterMethod
    public void takeScreenshot(ITestResult result) throws InterruptedException {
        Thread.sleep(1000);
        if (ITestResult.FAILURE == result.getStatus()) {
            try {
                CaptureHelp.captureScreenshot(driver, result.getName());
            } catch (Exception e) {
                System.out.println("Exception while taking screenshot " + e.getMessage());
            }
        }
    }

    @Test(testName = "TC_Payment_001 Direct access to /payment is blocked without completed checkout")
    public void tcPayment001_shouldBlockDirectAccessToPaymentWithoutCompletedCheckout() {
        payment.tcPayment001_shouldBlockDirectAccessToPaymentWithoutCompletedCheckout();
    }

    @Test(testName = "TC_Payment_002 Payment page displays the required form after completed checkout")
    public void tcPayment002_shouldDisplayRequiredPaymentFormAfterCompletedCheckout() throws InterruptedException {
        Map<String, String> data = uiKeywords.getTestData("TC_Payment_002", EXCEL_FILE_PATH, SHEET_NAME);
        payment.tcPayment002_shouldDisplayRequiredPaymentFormAfterCompletedCheckout(
                data.get("emailValue"),
                data.get("passwordValue")
        );
    }

    @Test(testName = "TC_Payment_003 Submission is blocked when all required fields are empty")
    public void tcPayment003_shouldBlockSubmissionWhenAllRequiredPaymentFieldsAreEmpty() throws InterruptedException {
        Map<String, String> data = uiKeywords.getTestData("TC_Payment_003", EXCEL_FILE_PATH, SHEET_NAME);
        payment.tcPayment003_shouldBlockSubmissionWhenAllRequiredPaymentFieldsAreEmpty(
                data.get("emailValue"),
                data.get("passwordValue")
        );
    }

    @Test(testName = "TC_Payment_004 Submission is blocked when only one required field is filled")
    public void tcPayment004_shouldBlockSubmissionWhenOnlyOneRequiredPaymentFieldIsFilled() throws InterruptedException {
        Map<String, String> data = uiKeywords.getTestData("TC_Payment_004", EXCEL_FILE_PATH, SHEET_NAME);
        payment.tcPayment004_shouldBlockSubmissionWhenOnlyOneRequiredPaymentFieldIsFilled(
                data.get("emailValue"),
                data.get("passwordValue"),
                data.get("nameOnCardValue"),
                data.get("cardNumberValue"),
                data.get("cvcValue"),
                data.get("expiryMonthValue"),
                data.get("expiryYearValue")
        );
    }

    @Test(testName = "TC_Payment_005 Submission is blocked when one required field is empty")
    public void tcPayment005_shouldBlockSubmissionWhenOneRequiredFieldIsEmpty() throws InterruptedException {
        Map<String, String> data = uiKeywords.getTestData("TC_Payment_005", EXCEL_FILE_PATH, SHEET_NAME);
        payment.tcPayment005_shouldBlockSubmissionWhenOneRequiredFieldIsEmpty(
                data.get("emailValue"),
                data.get("passwordValue"),
                data.get("nameOnCardValue"),
                data.get("cardNumberValue"),
                data.get("cvcValue"),
                data.get("expiryMonthValue"),
                data.get("expiryYearValue")
        );
    }

    @Test(testName = "TC_Payment_006 Submission is blocked when two required fields are empty")
    public void tcPayment006_shouldBlockSubmissionWhenTwoRequiredFieldsAreEmpty() throws InterruptedException {
        Map<String, String> data = uiKeywords.getTestData("TC_Payment_006", EXCEL_FILE_PATH, SHEET_NAME);
        payment.tcPayment006_shouldBlockSubmissionWhenTwoRequiredFieldsAreEmpty(
                data.get("emailValue"),
                data.get("passwordValue"),
                data.get("nameOnCardValue"),
                data.get("cardNumberValue"),
                data.get("cvcValue"),
                data.get("expiryMonthValue"),
                data.get("expiryYearValue")
        );
    }

    @Test(testName = "TC_Payment_007 Name on Card validation")
    public void tcPayment007_shouldValidateNameOnCardFieldCorrectly() throws InterruptedException {
        Map<String, String> data = uiKeywords.getTestData("TC_Payment_007", EXCEL_FILE_PATH, SHEET_NAME);
        payment.tcPayment007_shouldValidateNameOnCardFieldCorrectly(
                data.get("emailValue"),
                data.get("passwordValue"),
                data.get("nameOnCardValidValue"),
                data.get("nameOnCardInvalidNumericValue"),
                data.get("nameOnCardInvalidSpecialValue"),
                data.get("cardNumberValue"),
                data.get("cvcValue"),
                data.get("expiryMonthValue"),
                data.get("expiryYearValue")
        );
    }

    @Test(testName = "TC_Payment_008 Card Number validation")
    public void tcPayment008_shouldValidateCardNumberFieldCorrectly() throws InterruptedException {
        Map<String, String> data = uiKeywords.getTestData("TC_Payment_008", EXCEL_FILE_PATH, SHEET_NAME);
        payment.tcPayment008_shouldValidateCardNumberFieldCorrectly(
                data.get("emailValue"),
                data.get("passwordValue"),
                data.get("nameOnCardValue"),
                data.get("cardNumberValidValue"),
                data.get("cardNumberAlphabeticValue"),
                data.get("cardNumberSpecialValue"),
                data.get("cardNumberSpacedValue"),
                data.get("cvcValue"),
                data.get("expiryMonthValue"),
                data.get("expiryYearValue")
        );
    }

    @Test(testName = "TC_Payment_009 CVC validation")
    public void tcPayment009_shouldValidateCvcFieldCorrectly() throws InterruptedException {
        Map<String, String> data = uiKeywords.getTestData("TC_Payment_009", EXCEL_FILE_PATH, SHEET_NAME);
        payment.tcPayment009_shouldValidateCvcFieldCorrectly(
                data.get("emailValue"),
                data.get("passwordValue"),
                data.get("nameOnCardValue"),
                data.get("cardNumberValue"),
                data.get("cvcValidValue"),
                data.get("cvcShortValue"),
                data.get("cvcLongValue"),
                data.get("cvcValidAgainValue"),
                data.get("cvcAlphabeticValue"),
                data.get("cvcSpacedValue"),
                data.get("cvcSpecialValue"),
                data.get("expiryMonthValue"),
                data.get("expiryYearValue")
        );
    }

    @Test(testName = "TC_Payment_010 Expiration Date validation")
    public void tcPayment010_shouldValidateExpiryDateFieldsCorrectly() throws InterruptedException {
        Map<String, String> data = uiKeywords.getTestData("TC_Payment_010", EXCEL_FILE_PATH, SHEET_NAME);
        payment.tcPayment010_shouldValidateExpiryDateFieldsCorrectly(
                data.get("emailValue"),
                data.get("passwordValue"),
                data.get("nameOnCardValue"),
                data.get("cardNumberValue"),
                data.get("cvcValue"),
                data.get("validExpiryMonthValue"),
                data.get("validExpiryYearValue"),
                data.get("incompleteExpiryMonthValue"),
                data.get("incompleteExpiryYearValue"),
                data.get("invalidExpiryMonthValue"),
                data.get("invalidExpiryYearValue"),
                data.get("pastExpiryMonthValue"),
                data.get("pastExpiryYearValue")
        );
    }

    @Test(testName = "TC_Payment_011 Valid payment details place the order successfully")
    public void tcPayment011_shouldPlaceOrderSuccessfullyWithValidPaymentDetails() throws InterruptedException {
        Map<String, String> data = uiKeywords.getTestData("TC_Payment_011", EXCEL_FILE_PATH, SHEET_NAME);
        payment.tcPayment011_shouldPlaceOrderSuccessfullyWithValidPaymentDetails(
                data.get("emailValue"),
                data.get("passwordValue"),
                data.get("nameOnCardValue"),
                data.get("cardNumberValue"),
                data.get("cvcValue"),
                data.get("expiryMonthValue"),
                data.get("expiryYearValue")
        );
    }
}