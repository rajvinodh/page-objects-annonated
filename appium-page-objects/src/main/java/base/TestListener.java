package base;

import lombok.extern.slf4j.Slf4j;
import org.testng.*;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Slf4j
public class TestListener implements ITestListener, IConfigurationListener, ISuiteListener {

    private static final String TEST_LIST_SEPARATOR = "\n  - ";

    private static final AtomicInteger remainingCount = new AtomicInteger(0);
    private static final CopyOnWriteArrayList<String> pendingTests = new CopyOnWriteArrayList<>();

    // ── Test methods ──────────────────────────────────────────────────────────

    @Override
    public void onTestStart(ITestResult result) {
        log.info("[TEST START]  {}", fullName(result));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log.info("[TEST PASSED] {} ({}ms)", fullName(result), elapsed(result));
        trackCompletion(result);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        log.error("[TEST FAILED] {} ({}ms) — {}", fullName(result), elapsed(result),
                result.getThrowable().getMessage());
        trackCompletion(result);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        log.warn("[TEST SKIPPED] {}", fullName(result));
        trackCompletion(result);
    }

    // ── Configuration methods (@Before* / @After*) ────────────────────────────

    @Override
    public void onConfigurationSuccess(ITestResult result) {
        log.info("[CONFIG OK]   [{}] {}", configType(result), result.getName());
    }

    @Override
    public void onConfigurationFailure(ITestResult result) {
        log.error("[CONFIG FAIL] [{}] {} — {}", configType(result), result.getName(),
                result.getThrowable().getMessage());
    }

    @Override
    public void onConfigurationSkip(ITestResult result) {
        log.warn("[CONFIG SKIP] [{}] {}", configType(result), result.getName());
    }

    // ── Suite / Context ───────────────────────────────────────────────────────

    @Override
    public void onStart(ISuite suite) {
        suite.getAllMethods().stream()
                .filter(ITestNGMethod::isTest)
                .map(m -> m.getTestClass().getName() + "#" + m.getMethodName())
                .forEach(pendingTests::add);
        remainingCount.set(pendingTests.size());
        log.info("[SUITE LEVEL START] {} — {} test(s) scheduled:{}",
                suite.getName(),
                remainingCount.get(),
                pendingTests.stream().collect(Collectors.joining(TEST_LIST_SEPARATOR, TEST_LIST_SEPARATOR, "")));
    }

    @Override
    public void onFinish(ISuite suite) {
        log.info("[SUITE LEVEL END] {}", suite.getName());
    }

    // ── Test / Context ───────────────────────────────────────────────────────

    @Override
    public void onStart(ITestContext context) {
        log.info("[TEST LEVEL START] {}", context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        log.info("[TEST LEVEL END]   {} — passed={} failed={} skipped={}",
                context.getName(),
                context.getPassedTests().size(),
                context.getFailedTests().size(),
                context.getSkippedTests().size());
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    static int getRemainingCount() {
        return remainingCount.get();
    }

    private static void trackCompletion(ITestResult result) {
        pendingTests.remove(fullName(result));
        int remaining = remainingCount.decrementAndGet();
        if (remaining == 0) {
            log.info("[PROGRESS] All tests completed.");
            DriverManager.quit();
        } else {
            log.info("[PROGRESS] {} test(s) remaining:{}",
                    remaining,
                    pendingTests.stream().collect(Collectors.joining(TEST_LIST_SEPARATOR, TEST_LIST_SEPARATOR, "")));
        }
    }

    private static String fullName(ITestResult result) {
        return result.getTestClass().getName() + "#" + result.getName();
    }

    private static long elapsed(ITestResult result) {
        return result.getEndMillis() - result.getStartMillis();
    }

    private static String configType(ITestResult result) {
        var m = result.getMethod();
        if (m.isBeforeSuiteConfiguration())   return "BeforeSuite";
        if (m.isAfterSuiteConfiguration())    return "AfterSuite";
        if (m.isBeforeTestConfiguration())    return "BeforeTest";
        if (m.isAfterTestConfiguration())     return "AfterTest";
        if (m.isBeforeClassConfiguration())   return "BeforeClass";
        if (m.isAfterClassConfiguration())    return "AfterClass";
        if (m.isBeforeMethodConfiguration())  return "BeforeMethod";
        if (m.isAfterMethodConfiguration())   return "AfterMethod";
        if (m.isBeforeGroupsConfiguration())  return "BeforeGroups";
        if (m.isAfterGroupsConfiguration())   return "AfterGroups";
        return "Config";
    }
}
