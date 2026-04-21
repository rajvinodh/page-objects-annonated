package base;

import caps.CapabilitiesLoader;
import config.EnvConfig;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.remote.DesiredCapabilities;

@Slf4j
public final class DriverManager {

    private static final ThreadLocal<AppiumDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {}

    public static void create() {
        if (DRIVER.get() == null)
            create(null);
    }

    public static void create(String testKey) {
        DesiredCapabilities caps = new DesiredCapabilities(CapabilitiesLoader.load(testKey));
        AppiumDriver driver = switch (EnvConfig.getInstance().getPlatform()) {
            case ANDROID -> new AndroidDriver(EnvConfig.getInstance().getAppiumUrl(), caps);
            case IOS     -> new IOSDriver(EnvConfig.getInstance().getAppiumUrl(), caps);
        };
        DRIVER.set(driver);
        log.info("[Thread-{}] Driver created for platform: {}",
                Thread.currentThread().getId(), EnvConfig.getInstance().getPlatform());
    }

    public static AppiumDriver getDriver() {
        if (DRIVER.get() == null) {
            throw new IllegalStateException("Driver not initialised for thread: "
                    + Thread.currentThread().getId());
        }
        return DRIVER.get();
    }

    public static void initDriver(String testKey) {
        if (DRIVER.get() == null) {
           create(testKey);
        }
    }

    public static void quit() {
        if (DRIVER.get() != null) {
            DRIVER.get().quit();
            DRIVER.remove();
            log.info("[Thread-{}] Driver quit.", Thread.currentThread().getId());
        }
    }
}
