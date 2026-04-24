package DoProject.TestCases.UI;

import DoPrepare.Commons.SetUp;
import DoPrepare.Helpers.CaptureHelp;
import DoPrepare.Keywords.UiKeywords;
import DoProject.Pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Map;

public class LoginUI extends SetUp {

    private static final String EXCEL_FILE_PATH = System.getProperty("user.dir") + "/src/test/resources/TestData/DataUI.xlsx";
    private static final String SHEET_NAME = "LoginData";

    private WebDriver driver;
    private UiKeywords uiKeywords;
    private LoginPage loginPage;

    @BeforeMethod
    public void setUpDriver() {
        driver = getDriver();
        uiKeywords = new UiKeywords(driver);
        loginPage = new LoginPage(driver);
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

    @Test(testName = "TC_Login_001 User logs in successfully with valid registered credentials")
    public void tcLogin001_shouldLoginSuccessfullyWithValidRegisteredCredentials() throws InterruptedException {
        Map<String, String> data = uiKeywords.getTestData("TC_Login_001", EXCEL_FILE_PATH, SHEET_NAME);
        loginPage.tcLogin001_shouldLoginSuccessfullyWithValidRegisteredCredentials(
                data.get("emailValue"),
                data.get("passwordValue")
        );
    }

    @Test(testName = "TC_Login_002 Login is blocked when Email Address is empty")
    public void tcLogin002_shouldBlockLoginWhenEmailIsEmpty() throws InterruptedException {
        Map<String, String> data = uiKeywords.getTestData("TC_Login_002", EXCEL_FILE_PATH, SHEET_NAME);
        loginPage.tcLogin002_shouldBlockLoginWhenEmailIsEmpty(
                data.get("passwordValue")
        );
    }

    @Test(testName = "TC_Login_003 Login is blocked when Password is empty")
    public void tcLogin003_shouldBlockLoginWhenPasswordIsEmpty() throws InterruptedException {
        Map<String, String> data = uiKeywords.getTestData("TC_Login_003", EXCEL_FILE_PATH, SHEET_NAME);
        loginPage.tcLogin003_shouldBlockLoginWhenPasswordIsEmpty(
                data.get("emailValue")
        );
    }

    @Test(testName = "TC_Login_004 Login is blocked when Email Address is missing @")
    public void tcLogin004_shouldRejectLoginWhenEmailDoesNotContainAtSymbol() throws InterruptedException {
        Map<String, String> data = uiKeywords.getTestData("TC_Login_004", EXCEL_FILE_PATH, SHEET_NAME);
        loginPage.tcLogin004_shouldRejectLoginWhenEmailDoesNotContainAtSymbol(
                data.get("emailValue"),
                data.get("passwordValue")
        );
    }

    @Test(testName = "TC_Login_005 Login is blocked when Email Address is incomplete after @")
    public void tcLogin005_shouldRejectLoginWhenEmailDomainAfterAtIsIncomplete() throws InterruptedException {
        Map<String, String> data = uiKeywords.getTestData("TC_Login_005", EXCEL_FILE_PATH, SHEET_NAME);
        loginPage.tcLogin005_shouldRejectLoginWhenEmailDomainAfterAtIsIncomplete(
                data.get("emailValue"),
                data.get("passwordValue")
        );
    }

    @Test(testName = "TC_Login_006 Application shows business error for incorrect credentials")
    public void tcLogin006_shouldShowIncorrectCredentialsErrorWhenPasswordIsWrong() throws InterruptedException {
        Map<String, String> data = uiKeywords.getTestData("TC_Login_006", EXCEL_FILE_PATH, SHEET_NAME);
        loginPage.tcLogin006_shouldShowIncorrectCredentialsErrorWhenPasswordIsWrong(
                data.get("emailValue"),
                data.get("passwordValue")
        );
    }

    @Test(testName = "TC_Login_007 Login page displays required UI elements correctly")
    public void tcLogin007_shouldDisplayAllRequiredElementsOnLoginPage() {
        loginPage.tcLogin007_shouldDisplayAllRequiredElementsOnLoginPage();
    }

    @Test(testName = "TC_Login_008 Login is blocked when both Email Address and Password are empty")
    public void tcLogin008_shouldBlockLoginWhenBothEmailAndPasswordAreEmpty() throws InterruptedException {
        loginPage.tcLogin008_shouldBlockLoginWhenBothEmailAndPasswordAreEmpty();
    }
}