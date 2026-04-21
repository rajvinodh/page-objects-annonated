package support.actions;

import base.DriverManager;
import base.Platform;
import config.EnvConfig;
import org.openqa.selenium.Dimension;
import support.android.AndroidHelpers;
import support.IHelpers;
import support.ios.IosHelpers;

// This class provides thread-safe access to various util actions.
public class ThreadActions {
    private ThreadActions() {
        /* This utility class should not be instantiated */
    }

    private static final ThreadLocal<Dimension> deviceDimension =
            ThreadLocal.withInitial(() -> DriverManager.getDriver().manage().window().getSize());

    private static final ThreadLocal<IHelpers> helpers =
            ThreadLocal.withInitial(() ->
                    EnvConfig.getInstance().getPlatform().equals(Platform.ANDROID) ?
                            new AndroidHelpers() : new IosHelpers());

    public static Dimension getDeviceDimension() {
        return deviceDimension.get();
    }

    public static IHelpers getTestHelper() {
        return helpers.get();
    }

    public static void cleanup() {
        deviceDimension.remove();
        helpers.remove();
    }
}
