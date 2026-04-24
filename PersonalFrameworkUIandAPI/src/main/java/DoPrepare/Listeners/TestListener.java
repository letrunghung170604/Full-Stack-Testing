package DoPrepare.Listeners;

import DoPrepare.Globals.ConfigsGlobal;
import DoPrepare.Helpers.RecordHelp;
import DoPrepare.Utils.LogUtils;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    public String getTestName(ITestResult iTestResult) {
        return iTestResult.getTestName() != null
                ? iTestResult.getTestName()
                : iTestResult.getMethod().getConstructorOrMethod().getName();
    }

    public String getTestDescription(ITestResult iTestResult) {
        return iTestResult.getMethod().getDescription() != null
                ? iTestResult.getMethod().getDescription()
                : getTestName(iTestResult);
    }

    @Override
    public void onStart(ITestContext iTestContext) {
        LogUtils.info("Start testing: " + iTestContext.getName());

        try {
            RecordHelp.startRecord(iTestContext.getName());
            LogUtils.info("Screen recording started for test context: " + iTestContext.getName());
        } catch (Exception e) {
            LogUtils.warn("Could not start screen recording for test context: " + iTestContext.getName());
            LogUtils.error(e);
        }
    }

    @Override
    public void onFinish(ITestContext iTestContext) {
        LogUtils.info("End testing: " + iTestContext.getName());

        try {
            RecordHelp.stopRecord();
            LogUtils.info("Screen recording stopped for test context: " + iTestContext.getName());

            if (RecordHelp.getLatestAviFile() != null) {
                LogUtils.info("Latest AVI video: " + RecordHelp.getLatestAviFile().getAbsolutePath());
            }
        } catch (Exception e) {
            LogUtils.warn("Could not stop screen recording for test context: " + iTestContext.getName());
            LogUtils.error(e);
        }

        LogUtils.info("Total test cases executed: " + ConfigsGlobal.TCS_TOTAL);
        LogUtils.info("Total test cases passed: " + ConfigsGlobal.PASSED_TOTAL);
        LogUtils.info("Total test cases failed: " + ConfigsGlobal.FAILED_TOTAL);
        LogUtils.info("Total test cases skipped: " + ConfigsGlobal.SKIPPED_TOTAL);
    }

    @Override
    public void onTestStart(ITestResult iTestResult) {
        ConfigsGlobal.TCS_TOTAL++;
        LogUtils.info(getTestName(iTestResult) + " test is starting");
    }

    @Override
    public void onTestSuccess(ITestResult iTestResult) {
        ConfigsGlobal.PASSED_TOTAL++;
        LogUtils.info(getTestName(iTestResult) + " test is passed");
    }

    @Override
    public void onTestFailure(ITestResult iTestResult) {
        ConfigsGlobal.FAILED_TOTAL++;
        LogUtils.error(getTestName(iTestResult) + " test is failed");

        if (iTestResult.getThrowable() != null) {
            LogUtils.error(iTestResult.getThrowable());
        }
    }

    @Override
    public void onTestSkipped(ITestResult iTestResult) {
        ConfigsGlobal.SKIPPED_TOTAL++;
        LogUtils.warn(getTestName(iTestResult) + " test is skipped");
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult iTestResult) {
        LogUtils.error("Test failed but it is in defined success ratio: " + getTestName(iTestResult));
    }
}