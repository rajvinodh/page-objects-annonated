package support;

import base.DriverManager;
import config.EnvConfig;
import io.appium.java_client.InteractsWithApps;
import io.appium.java_client.android.appmanagement.AndroidTerminateApplicationOptions;
import org.openqa.selenium.WebDriverException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.Objects;
import java.util.regex.Pattern;

public interface IAppStateHelper {
    Logger log = LoggerFactory.getLogger(IAppStateHelper.class);

    default void terminateApp() {
        terminateApp(EnvConfig.getInstance().getAppIdentifier());
    }

    default void terminateApp(String packageName) {
        try {
            ((InteractsWithApps) DriverManager.getDriver()).terminateApp(packageName,
                    new AndroidTerminateApplicationOptions().withTimeout(Duration.ofSeconds(10)));
        } catch (WebDriverException e) {
            String errorPattern = "An unknown server-side error occurred while processing the command. Original error: '[a-z.]*' is still running after \\d*ms";

            String messagePrefix = Objects.requireNonNull(e.getMessage()).split("timeout")[0].trim();
            if (Pattern.matches(errorPattern, messagePrefix)) {
                log.warn(messagePrefix);
            } else {
                throw e;
            }
        }
    }

    default void activateApp() {
        activateApp(EnvConfig.getInstance().getAppIdentifier());
    }

    default void activateApp(String packageName) {
        ((InteractsWithApps) DriverManager.getDriver()).activateApp(packageName);
    }

    default void relaunchApp() {
        relaunchApp(EnvConfig.getInstance().getAppIdentifier());
    }

    default void relaunchApp(String packageName) {
        terminateApp(packageName);
        activateApp(packageName);
    }

}
