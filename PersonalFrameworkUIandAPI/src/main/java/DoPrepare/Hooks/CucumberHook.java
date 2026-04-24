package DoPrepare.Hooks;

import DoPrepare.Commons.SetUp;
import DoPrepare.Commons.UiRunContext;
import DoPrepare.Helpers.CaptureHelp;
import DoPrepare.Helpers.PropertiesHelper;
import DoPrepare.Helpers.RecordHelp;
import DoPrepare.Reports.AllureManager;
import DoPrepare.Utils.LogUtils;
import io.cucumber.java.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.nio.charset.StandardCharsets;

public class CucumberHook {

    private static final ThreadLocal<Boolean> failureScreenshotCaptured =
            ThreadLocal.withInitial(() -> false);

    @BeforeAll
    public static void beforeAll() {
        PropertiesHelper.loadAllFiles();
        LogUtils.info("==================================================");
        LogUtils.info("CUCUMBER TEST RUN STARTED");
        LogUtils.info("==================================================");
    }

    @AfterAll
    public static void afterAll() {
        LogUtils.info("==================================================");
        LogUtils.info("CUCUMBER TEST RUN ENDED");
        LogUtils.info("==================================================");
    }

    @Before(order = 0)
    public void beforeScenario(Scenario scenario) {
        ScenarioContext.clear();
        failureScreenshotCaptured.set(false);

        if (isUiScenario(scenario)) {
            String browserType = UiRunContext.getBrowserType();
            String webURL = UiRunContext.getWebURL();

            if (isBlank(browserType)) {
                browserType = "chrome";
            }
            if (isBlank(webURL)) {
                webURL = "https://automationexercise.com";
            }

            try {
                new SetUp().initializeTestBaseSetup(browserType, webURL);
                LogUtils.info("Initialized UI WebDriver. Browser = " + browserType + ", URL = " + webURL);
            } catch (Exception e) {
                LogUtils.error("Failed to initialize UI WebDriver: " + e.getMessage());
                throw new RuntimeException(e);
            }
        }

        LogUtils.info("--------------------------------------------------");
        LogUtils.info("START SCENARIO: " + scenario.getName());
        LogUtils.info("TAGS: " + scenario.getSourceTagNames());
        LogUtils.info("--------------------------------------------------");
    }

    @Before(order = 1)
    public void startVideoRecording(Scenario scenario) {
        if (!isUiScenario(scenario)) {
            return;
        }

        String videoName = sanitizeScenarioNameForFile(scenario.getName());

        try {
            RecordHelp.startRecord(videoName);
            LogUtils.info("Started video recording for scenario: " + videoName);
        } catch (Exception e) {
            LogUtils.error("Failed to start video recording: " + e.getMessage());
        }
    }

    @BeforeStep
    public void beforeStep(Scenario scenario) {
        // Keep empty
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        if (!isUiScenario(scenario)) {
            return;
        }

        if (scenario.isFailed() && !failureScreenshotCaptured.get()) {
            captureFailedStepEvidence(scenario);
            failureScreenshotCaptured.set(true);
        }
    }

    @After(order = 90)
    public void stopVideoRecording(Scenario scenario) {
        if (!isUiScenario(scenario)) {
            return;
        }

        try {
            RecordHelp.stopRecord();

            File latestVideo = RecordHelp.getLatestAviFile();
            if (latestVideo != null && latestVideo.exists()) {
                LogUtils.info("Saved video file: " + latestVideo.getAbsolutePath());
                attachToReports(scenario, "Video File", latestVideo.getAbsolutePath());
            } else {
                LogUtils.warn("Video file was not found after stopping recorder for scenario: " + scenario.getName());
            }
        } catch (Exception e) {
            LogUtils.error("Failed to stop video recording: " + e.getMessage());
        }
    }

    @After(order = 100)
    public void afterScenario(Scenario scenario) {
        try {
            attachToReports(scenario, "Request", ScenarioContext.getRequest());
            attachToReports(scenario, "Response", ScenarioContext.getResponse());
            attachToReports(scenario, "Error Message", ScenarioContext.getErrorMessage());

            if (scenario.isFailed() && isUiScenario(scenario) && !failureScreenshotCaptured.get()) {
                captureFailedStepEvidence(scenario);
                failureScreenshotCaptured.set(true);
            }

            LogUtils.info("SCENARIO STATUS: " + scenario.getStatus());
            LogUtils.info("END SCENARIO: " + scenario.getName());
            LogUtils.info("--------------------------------------------------");

        } finally {
            try {
                if (isUiScenario(scenario)) {
                    new SetUp().tearDown();
                }
            } catch (Exception e) {
                LogUtils.error("Failed to tear down UI WebDriver: " + e.getMessage());
            }

            ScenarioContext.clear();
            failureScreenshotCaptured.remove();
        }
    }

    private void captureFailedStepEvidence(Scenario scenario) {
        WebDriver driver = SetUp.getDriver();

        if (driver == null) {
            LogUtils.warn("WebDriver is null. Cannot capture failed step screenshot for scenario: " + scenario.getName());
            return;
        }

        try {
            Thread.sleep(1000);

            String screenshotFileName = buildScreenshotFileName(scenario);
            CaptureHelp.captureScreenshot(driver, screenshotFileName);

            LogUtils.info("Saved failure screenshot file: " + screenshotFileName);

            byte[] screenshotBytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            if (screenshotBytes != null && screenshotBytes.length > 0) {
                scenario.attach(screenshotBytes, "image/png", screenshotFileName);
                AllureManager.saveScreenshotPNG("Failed Step Screenshot - " + screenshotFileName, driver);
            }

            attachToAllureOnly("Failed Step Context", ScenarioContext.getErrorMessage());

        } catch (Exception e) {
            LogUtils.error("Exception while capturing failed step screenshot: " + e.getMessage());
            System.out.println("Exception while taking screenshot " + e.getMessage());
        }
    }

    private String buildScreenshotFileName(Scenario scenario) {
        return sanitizeScenarioNameForFile(scenario.getName());
    }

    private String sanitizeScenarioNameForFile(String scenarioName) {
        if (scenarioName == null || scenarioName.trim().isEmpty()) {
            return "UnnamedScenario";
        }

        return scenarioName
                .trim()
                .replace("/", " ")
                .replaceAll("[\\\\:*?\"<>|]", "")
                .replaceAll("\\s+", " ");
    }

    private void attachToReports(Scenario scenario, String name, String content) {
        if (isBlank(content)) {
            return;
        }

        AllureManager.saveTextLog(name, content);
        scenario.attach(content.getBytes(StandardCharsets.UTF_8), "text/plain", name);
    }

    private void attachToAllureOnly(String name, String content) {
        if (isBlank(content)) {
            return;
        }

        AllureManager.saveTextLog(name, content);
    }

    private boolean isUiScenario(Scenario scenario) {
        return scenario.getSourceTagNames().contains("@ui");
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}