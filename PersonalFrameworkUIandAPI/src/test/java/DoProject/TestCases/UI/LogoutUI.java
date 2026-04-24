package DoProject.TestCases.UI;

import DoPrepare.Commons.SetUp;
import DoPrepare.Helpers.CaptureHelp;
import DoPrepare.Keywords.UiKeywords;
import DoProject.Pages.LogoutPage;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Map;

public class LogoutUI extends SetUp {

    private static final String EXCEL_FILE_PATH = System.getProperty("user.dir") + "/src/test/resources/TestData/DataUI.xlsx";
    private static final String SHEET_NAME = "LogoutData";

    private WebDriver driver;
    private UiKeywords uiKeywords;
    private LogoutPage logout;

    @BeforeMethod
    public void setUpDriver() {
        driver = getDriver();
        uiKeywords = new UiKeywords(driver);
        logout = new LogoutPage(driver);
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

    @Test(testName = "TC_Logout_001 User logs out successfully from the header")
    public void tcLogout001_shouldLogoutSuccessfullyFromHeaderAndReturnToLoginPage() {
        Map<String, String> data = uiKeywords.getTestData("TC_Logout_001", EXCEL_FILE_PATH, SHEET_NAME);
        logout.tcLogout001_shouldLogoutSuccessfullyFromHeaderAndReturnToLoginPage(
                data.get("emailValue"),
                data.get("passwordValue")
        );
    }

    @Test(testName = "TC_Logout_002 Logout is available from pages other than Home")
    public void tcLogout002_shouldAllowLogoutFromNonHomeAuthenticatedPage() {
        Map<String, String> data = uiKeywords.getTestData("TC_Logout_002", EXCEL_FILE_PATH, SHEET_NAME);
        logout.tcLogout002_shouldAllowLogoutFromNonHomeAuthenticatedPage(
                data.get("emailValue"),
                data.get("passwordValue")
        );
    }

    @Test(testName = "TC_Logout_003 Protected page access is blocked after logout (direct URL)")
    public void tcLogout003_shouldBlockProtectedPageAccessAfterLogoutViaDirectUrl() {
        Map<String, String> data = uiKeywords.getTestData("TC_Logout_003", EXCEL_FILE_PATH, SHEET_NAME);
        logout.tcLogout003_shouldBlockProtectedPageAccessAfterLogoutViaDirectUrl(
                data.get("emailValue"),
                data.get("passwordValue")
        );
    }

    @Test(testName = "TC_Logout_004 Browser Back does not restore a usable authenticated state")
    public void tcLogout004_shouldNotRestoreUsableAuthenticatedStateWhenNavigatingBackAfterLogout() {
        Map<String, String> data = uiKeywords.getTestData("TC_Logout_004", EXCEL_FILE_PATH, SHEET_NAME);
        logout.tcLogout004_shouldNotRestoreUsableAuthenticatedStateWhenNavigatingBackAfterLogout(
                data.get("emailValue"),
                data.get("passwordValue")
        );
    }
}