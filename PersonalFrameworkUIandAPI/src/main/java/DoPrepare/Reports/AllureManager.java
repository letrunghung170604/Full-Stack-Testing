package DoPrepare.Reports;

import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public final class AllureManager {

    private AllureManager() {
    }

    // Backward-compatible text attachment
    @Attachment(value = "Text Log", type = "text/plain")
    public static String saveTextLog(String message) {
        return message == null ? "" : message;
    }

    // Preferred text attachment with explicit name
    @Attachment(value = "{0}", type = "text/plain")
    public static String saveTextLog(String attachmentName, String message) {
        return message == null ? "" : message;
    }

    // Backward-compatible HTML attachment
    @Attachment(value = "HTML Attachment", type = "text/html")
    public static String attachHtml(String html) {
        return html == null ? "" : html;
    }

    // Preferred HTML attachment with explicit name
    @Attachment(value = "{0}", type = "text/html")
    public static String attachHtml(String attachmentName, String html) {
        return html == null ? "" : html;
    }

    // Backward-compatible screenshot attachment
    @Attachment(value = "Page screenshot", type = "image/png")
    public static byte[] saveScreenshotPNG(WebDriver driver) {
        if (driver == null || !(driver instanceof TakesScreenshot)) {
            return new byte[0];
        }
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    // Preferred screenshot attachment with explicit name
    @Attachment(value = "{0}", type = "image/png")
    public static byte[] saveScreenshotPNG(String attachmentName, WebDriver driver) {
        if (driver == null || !(driver instanceof TakesScreenshot)) {
            return new byte[0];
        }
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }
}