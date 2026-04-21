package base;

import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public final class WaitFactory {
    private static final ThreadLocal<WebDriverWait> WEB_DRIVER_WAIT_THREAD_LOCAL = ThreadLocal.withInitial(() -> new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(30)));

    private WaitFactory() {}

    public static WebDriverWait getInstance() {
        return WEB_DRIVER_WAIT_THREAD_LOCAL.get();
    }
}
