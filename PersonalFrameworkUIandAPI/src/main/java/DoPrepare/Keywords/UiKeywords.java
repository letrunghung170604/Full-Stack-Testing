package DoPrepare.Keywords;

import DoPrepare.Helpers.ExcelHelp;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;
import java.util.Map;

public class UiKeywords {

    private WebDriver driver;

    public UiKeywords(WebDriver driver)
    {
        this.driver = driver;
    }

    public void Clear(By Site)
    {
        driver.findElement(Site).clear();
    }

    public void CLearWE(WebElement Site)
    {
        Site.clear();
    }

    public void ClearAC()
    {
        Actions action = new Actions(driver);
        action.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.BACK_SPACE).build().perform();
    }

    public void Click(By Site)
    {
        driver.findElement(Site).click();
    }

    public void ClickWE(WebElement Site)
    {
        Site.click();
    }

    public  void sendKeys(By Site, String Data)
    {
        driver.findElement(Site).sendKeys(Data);
    }

    public  void sendKeysWE(WebElement Site, String Data)
    {
        Site.sendKeys(Data);
    }

    public  void Submit(By Site)
    {
        driver.findElement(Site).submit();
    }

    public  void SubmitWE(WebElement Site)
    {
        Site.submit();
    }

    public String getTextBy(By Site)
    {
        return driver.findElement(Site).getText();
    }

    public String getAttributeBy(By Site, String ValueAttribute)
    {
        return driver.findElement(Site).getAttribute(ValueAttribute);
    }

    public void moveToElementByOffset(WebElement element, int x, int y) {
        Actions actions = new Actions(driver);
        actions.moveToElement(element, x, y).perform();
    }


    public void moveToPoint(int x, int y) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        WebElement targetElement = (WebElement) js.executeScript(
                "return document.elementFromPoint(arguments[0], arguments[1]);", x, y);

        Assert.assertNotNull(targetElement,
                "No element found at coordinates (" + x + ", " + y + ").");

        Long elementLeft = (Long) js.executeScript(
                "return Math.round(arguments[0].getBoundingClientRect().left);", targetElement);

        Long elementTop = (Long) js.executeScript(
                "return Math.round(arguments[0].getBoundingClientRect().top);", targetElement);

        Long elementWidth = (Long) js.executeScript(
                "return Math.round(arguments[0].getBoundingClientRect().width);", targetElement);

        Long elementHeight = (Long) js.executeScript(
                "return Math.round(arguments[0].getBoundingClientRect().height);", targetElement);

        int offsetX = x - (elementLeft.intValue() + elementWidth.intValue() / 2);
        int offsetY = y - (elementTop.intValue() + elementHeight.intValue() / 2);

        Actions actions = new Actions(driver);
        actions.moveToElement(targetElement, offsetX, offsetY).perform();
    }

    public void clickAtPositionAC(int x, int y) {
        Actions actions = new Actions(driver);
        actions.moveByOffset(x, y).click().perform();
        actions.moveByOffset(-x, -y).perform();
    }

    public void clickAtPositionJS(int x, int y) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.elementFromPoint(arguments[0], arguments[1]).click();", x, y);
    }


    public void waitElementToBeClickable(By Site)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(Site));
    }

    public void waitVisibilityOfElementLocated(By Site)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(Site));
    }

    public void waitVisibilityOfAllElementLocatedBy(By Site)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(Site));
    }

    public void waitUrlContains(String String)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.urlContains(String));
    }

    public void waitUrlTobe(String string)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.urlToBe(string));
    }

    public void assertTrueC(Boolean Condition)
    {
        Assert.assertTrue(Condition);
    }

    public void assertTrueCaM(Boolean Condition, String Message)
    {
        Assert.assertTrue(Condition,Message);
    }

    public void assertFalseC(Boolean Condition)
    {
        Assert.assertFalse(Condition);
    }

    public void assertFalseCaM(Boolean Condition, String Message)
    {
        Assert.assertFalse(Condition,Message);
    }

    public void assertEqualsC(String Actual, String Expected)
    {
        Assert.assertEquals(Actual, Expected);
    }

    public void assertEqualsCaM(String Actual, String Expected, String Message)
    {
        Assert.assertEquals(Actual, Expected, Message);
    }

    public void assertNotEqualsC(String Actual, String Expected)
    {
        Assert.assertNotEquals(Actual, Expected);
    }

    public void assertNotEqualsCaM(String Actual, String Expected, String Message)
    {
        Assert.assertNotEquals(Actual, Expected, Message);
    }

    public void assertNullC(String Condition, String Message)
    {
        Assert.assertNull(Condition, Message);
    }

    public void assertNullCaM(String Condition, String Message)
    {
        Assert.assertNull(Condition, Message);
    }

    public void asserNottNullC(String Condition, String Message)
    {
        Assert.assertNotNull(Condition, Message);
    }

    public void assertNotNullCaM(String Condition, String Message)
    {
        Assert.assertNotNull(Condition, Message);
    }

    public void checkAllValueInTable(int ColumnNumber, String Value) throws InterruptedException {

        Thread.sleep(2000);
        List<WebElement> ListRow = driver.findElements(By.xpath("//div[@class='oxd-table-card']"));
        int TotalRow = ListRow.size();
        for(int i = 1; i <= TotalRow; i++)
        {
            WebElement SiteCheck = driver.findElement(By.xpath("//div[@class='oxd-table-card']["+i+"]//div[@role='cell']["+ColumnNumber+"]"));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", SiteCheck);
            Assert.assertTrue(SiteCheck.getText().contains(Value),"Site row "+i+" column "+ColumnNumber+" don't find search value");
        }
    }

    public void checkOneValueInTable(int ColumnNumber, String Value) throws InterruptedException {
        Thread.sleep(2000);
        List<WebElement> ListRow = driver.findElements(By.xpath("//div[@class='oxd-table-card']"));
        int TotalRow = ListRow.size();
        boolean found = false;

        for (int i = 1; i <= TotalRow; i++) {
            WebElement SiteCheck = driver.findElement(By.xpath("//div[@class='oxd-table-card'][" + i + "]//div[@role='cell'][" + ColumnNumber + "]"));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", SiteCheck);
            if (SiteCheck.getText().equals(Value)) {
                System.out.println("Was found value check: " + Value);
                found = true;
                break;
            }
        }
        if (!found) {
            throw new AssertionError("Value '" + Value + "' was NOT found in column " + ColumnNumber);
        }
    }

    public void checkOneValueInTableAndDelete(int ColumnNumber, String Value) throws InterruptedException {
        Thread.sleep(2000);
        List<WebElement> ListRow = driver.findElements(By.xpath("//div[@class='oxd-table-card']"));
        int TotalRow = ListRow.size();
        boolean found = false;

        for (int i = 1; i <= TotalRow; i++) {
            WebElement SiteCheck = driver.findElement(By.xpath("//div[@class='oxd-table-card'][" + i + "]//div[@role='cell'][" + ColumnNumber + "]"));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(false);", SiteCheck);
            if (SiteCheck.getText().equals(Value)) {
                driver.findElement(By.xpath("//div[@class='oxd-table-card'][" + i + "]//button[@type='button'][1]")).click();
                driver.findElement(By.xpath("//button[normalize-space()='Yes, Delete']")).click();
                found = true;
                break;
            }
        }
        if (!found) {
            throw new AssertionError("Row not exist in table");
        }
    }

    public void checkAllValueInTableAfterDelete() throws InterruptedException {
        Thread.sleep(2000);
        List<WebElement> ListRow = driver.findElements(By.xpath("//div[@class='oxd-table-card']"));
        Assert.assertTrue(ListRow.isEmpty(), "Row still not delete");
    }

    public void checkOneValueInTableAfterEdit(int ColumnNumber, String EditValue) throws InterruptedException {
        Thread.sleep(2000);
        List<WebElement> ListRow = driver.findElements(By.xpath("//div[@class='oxd-table-card']"));
        int TotalRow = ListRow.size();
        boolean found = false;

        for (int i = 1; i <= TotalRow; i++) {
            WebElement SiteCheck = driver.findElement(By.xpath("//div[@class='oxd-table-card'][" + i + "]//div[@role='cell'][" + ColumnNumber + "]"));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(false);", SiteCheck);
            if (SiteCheck.getText().equals(EditValue)) {
                System.out.println("Row was being edit value: " + EditValue);
                found = true;
                break;
            }
        }
        if (!found) {
            throw new AssertionError("Row still not edit in table");
        }
    }

    public void checkOneValueInTableAfterDelete(int ColumnNumber, String Value) throws InterruptedException {
        Thread.sleep(2000);
        List<WebElement> ListRow = driver.findElements(By.xpath("//div[@class='oxd-table-card']"));
        int TotalRow = ListRow.size();

        for (int i = 1; i <= TotalRow; i++) {
            WebElement SiteCheck = driver.findElement(By.xpath("//div[@class='oxd-table-card'][" + i + "]//div[@role='cell'][" + ColumnNumber + "]"));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", SiteCheck);
            Assert.assertFalse(SiteCheck.getText().equals(Value),"Row still not delete");
        }
    }


    public void upLoadFile(String Path, By InputField) throws InterruptedException {

        String filePath = System.getProperty("user.dir") + Path;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement uploadElement = wait.until(ExpectedConditions.presenceOfElementLocated(InputField));
        uploadElement.sendKeys(filePath);
    }

    public String getValidationMessage(WebElement element) {
        return (String) ((JavascriptExecutor) driver)
                .executeScript("return arguments[0].validationMessage;", element);
    }

    public boolean isElementDisplayedSafe(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException | TimeoutException e) {
            return false;
        }
    }

    public boolean isElementEnabledSafe(WebElement element) {
        try {
            return element.isEnabled();
        } catch (NoSuchElementException | StaleElementReferenceException | TimeoutException e) {
            return false;
        }
    }

    public void assertUrlToBe(String expectedUrl, String failureMessage) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        try {
            wait.until(webDriver ->
                    normalizeUrl(webDriver.getCurrentUrl()).equals(normalizeUrl(expectedUrl)));
        } catch (TimeoutException e) {
            String currentUrl = driver.getCurrentUrl();

            assertEqualsCaM(
                    normalizeUrl(currentUrl),
                    normalizeUrl(expectedUrl),
                    failureMessage + " Current URL: " + currentUrl
            );
        }
    }

    public void assertUrlContains(String expectedUrlPart, String failureMessage) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        try {
            wait.until(ExpectedConditions.urlContains(expectedUrlPart));
        } catch (TimeoutException e) {
            String currentUrl = driver.getCurrentUrl();

            assertTrueCaM(
                    currentUrl.contains(expectedUrlPart),
                    failureMessage + " Current URL: " + currentUrl
            );
        }
    }

    public String normalizeUrl(String url) {
        return url == null ? "" : url.replaceAll("/+$", "");
    }

    public Map<String, String> getTestData(String testCaseId, String EXCEL_FILE_PATH, String SHEET_NAME) {
        ExcelHelp excel = new ExcelHelp();
        try {
            excel.setExcelFile(EXCEL_FILE_PATH, SHEET_NAME);
            return excel.getRowDataByTestCaseId(testCaseId);
        } catch (Exception e) {
            throw new RuntimeException("Unable to read test data for " + testCaseId, e);
        } finally {
            excel.closeWorkbook();
        }
    }
}
