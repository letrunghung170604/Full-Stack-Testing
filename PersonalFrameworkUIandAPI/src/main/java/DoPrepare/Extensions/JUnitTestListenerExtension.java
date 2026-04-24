package DoPrepare.Extensions;

import DoPrepare.Reports.AllureManager;
import DoPrepare.Utils.LogUtils;
import org.junit.jupiter.api.extension.AfterAllCallback;
import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.BeforeTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;

import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

public class JUnitTestListenerExtension implements BeforeAllCallback, AfterAllCallback,
        BeforeTestExecutionCallback, TestWatcher {

    private static final ExtensionContext.Namespace NAMESPACE =
            ExtensionContext.Namespace.create(JUnitTestListenerExtension.class);

    private static final String PASSED = "PASSED";
    private static final String FAILED = "FAILED";
    private static final String SKIPPED = "SKIPPED";

    @Override
    public void beforeAll(ExtensionContext context) {
        store(context).put(PASSED, new AtomicInteger(0));
        store(context).put(FAILED, new AtomicInteger(0));
        store(context).put(SKIPPED, new AtomicInteger(0));

        LogUtils.info("Preparing to run test cases (JUnit5). Test class: "
                + context.getRequiredTestClass().getSimpleName());
    }

    @Override
    public void beforeTestExecution(ExtensionContext context) {
        LogUtils.info("Starting test case: " + testName(context));
    }

    @Override
    public void testSuccessful(ExtensionContext context) {
        inc(context, PASSED);
        LogUtils.info("Test case " + testName(context) + " has passed.");
        AllureManager.saveTextLog("Test case " + testName(context) + " has passed.");
    }

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        inc(context, FAILED);
        LogUtils.error("Test case " + testName(context) + " has failed.");
        LogUtils.error(cause);
        AllureManager.saveTextLog("Test case " + testName(context) + " has failed.");
    }

    @Override
    public void testAborted(ExtensionContext context, Throwable cause) {
        inc(context, SKIPPED);
        LogUtils.info("Test case skipped/aborted: " + testName(context));
        if (cause != null) LogUtils.error(cause);
        AllureManager.saveTextLog("Test case skipped/aborted: " + testName(context));
    }

    @Override
    public void testDisabled(ExtensionContext context, Optional<String> reason) {
        inc(context, SKIPPED);
        LogUtils.info("Test case skipped/disabled: " + testName(context)
                + (reason.isPresent() ? " | Reason: " + reason.get() : ""));
        AllureManager.saveTextLog("Test case skipped/disabled: " + testName(context));
    }

    @Override
    public void afterAll(ExtensionContext context) {
        int passed = get(context, PASSED);
        int failed = get(context, FAILED);
        int skipped = get(context, SKIPPED);
        int total = passed + failed + skipped;

        LogUtils.info("Finished running all test cases (JUnit5). Test class: "
                + context.getRequiredTestClass().getSimpleName());
        LogUtils.info("Total test cases executed: " + total);
        LogUtils.info("Total test cases passed: " + passed);
        LogUtils.info("Total test cases failed: " + failed);
        LogUtils.info("Total test cases skipped: " + skipped);
    }

    private ExtensionContext.Store store(ExtensionContext context) {
        return context.getStore(NAMESPACE);
    }

    private void inc(ExtensionContext context, String key) {
        AtomicInteger counter = store(context).get(key, AtomicInteger.class);
        if (counter == null) {
            counter = new AtomicInteger(0);
            store(context).put(key, counter);
        }
        counter.incrementAndGet();
    }

    private int get(ExtensionContext context, String key) {
        AtomicInteger counter = store(context).get(key, AtomicInteger.class);
        return counter == null ? 0 : counter.get();
    }

    private String testName(ExtensionContext context) {
        return context.getDisplayName();
    }
}
