package DoPrepare.Listeners;

import DoPrepare.Utils.LogUtils;
import io.cucumber.plugin.ConcurrentEventListener;
import io.cucumber.plugin.event.EventPublisher;
import io.cucumber.plugin.event.PickleStepTestStep;
import io.cucumber.plugin.event.Status;
import io.cucumber.plugin.event.TestCaseFinished;
import io.cucumber.plugin.event.TestCaseStarted;
import io.cucumber.plugin.event.TestRunFinished;
import io.cucumber.plugin.event.TestStepFinished;
import io.cucumber.plugin.event.TestStepStarted;

import java.util.concurrent.atomic.AtomicInteger;

public class CucumberListener implements ConcurrentEventListener {

    private static final AtomicInteger TOTAL_SCENARIOS = new AtomicInteger(0);
    private static final AtomicInteger PASSED_SCENARIOS = new AtomicInteger(0);
    private static final AtomicInteger FAILED_SCENARIOS = new AtomicInteger(0);
    private static final AtomicInteger SKIPPED_SCENARIOS = new AtomicInteger(0);

    @Override
    public void setEventPublisher(EventPublisher publisher) {
        resetCounters();

        publisher.registerHandlerFor(TestCaseStarted.class, this::scenarioStarted);
        publisher.registerHandlerFor(TestCaseFinished.class, this::scenarioFinished);
        publisher.registerHandlerFor(TestStepStarted.class, this::stepStarted);
        publisher.registerHandlerFor(TestStepFinished.class, this::stepFinished);
        publisher.registerHandlerFor(TestRunFinished.class, this::runFinished);
    }

    private void resetCounters() {
        TOTAL_SCENARIOS.set(0);
        PASSED_SCENARIOS.set(0);
        FAILED_SCENARIOS.set(0);
        SKIPPED_SCENARIOS.set(0);
    }

    private void scenarioStarted(TestCaseStarted event) {
        String scenarioName = event.getTestCase().getName();
        TOTAL_SCENARIOS.incrementAndGet();

        LogUtils.info("==================================================");
        LogUtils.info("SCENARIO: " + scenarioName);
        LogUtils.info("==================================================");
    }

    private void scenarioFinished(TestCaseFinished event) {
        String scenarioName = event.getTestCase().getName();
        Status status = event.getResult().getStatus();

        updateScenarioCounter(status);

        LogUtils.info("[RESULT] " + status + " - " + scenarioName);

        if (status != Status.PASSED && event.getResult().getError() != null) {
            LogUtils.error("[ERROR] " + event.getResult().getError().getMessage());
        }

        LogUtils.info("--------------------------------------------------");
    }

    private void stepStarted(TestStepStarted event) {
        if (event.getTestStep() instanceof PickleStepTestStep) {
            PickleStepTestStep step = (PickleStepTestStep) event.getTestStep();
            String fullStep = step.getStep().getKeyword() + step.getStep().getText();
            LogUtils.info("[STEP] " + fullStep);
        }
    }

    private void stepFinished(TestStepFinished event) {
        if (event.getTestStep() instanceof PickleStepTestStep) {
            PickleStepTestStep step = (PickleStepTestStep) event.getTestStep();
            String fullStep = step.getStep().getKeyword() + step.getStep().getText();
            Status status = event.getResult().getStatus();

            switch (status) {
                case PASSED:
                    LogUtils.info("[PASS] " + fullStep);
                    break;

                case SKIPPED:
                    LogUtils.warn("[SKIP] " + fullStep);
                    break;

                default:
                    LogUtils.error("[FAIL] " + fullStep);
                    if (event.getResult().getError() != null) {
                        LogUtils.error("[DETAIL] " + event.getResult().getError().getMessage());
                    }
                    break;
            }
        }
    }

    private void runFinished(TestRunFinished event) {
        LogUtils.info("==================================================");
        LogUtils.info("EXECUTION SUMMARY");
        LogUtils.info("Total Scenarios  : " + TOTAL_SCENARIOS.get());
        LogUtils.info("Passed Scenarios : " + PASSED_SCENARIOS.get());
        LogUtils.info("Failed Scenarios : " + FAILED_SCENARIOS.get());
        LogUtils.info("Skipped Scenarios: " + SKIPPED_SCENARIOS.get());
        LogUtils.info("==================================================");
    }

    private void updateScenarioCounter(Status status) {
        switch (status) {
            case PASSED:
                PASSED_SCENARIOS.incrementAndGet();
                break;

            case SKIPPED:
                SKIPPED_SCENARIOS.incrementAndGet();
                break;

            default:
                FAILED_SCENARIOS.incrementAndGet();
                break;
        }
    }
}