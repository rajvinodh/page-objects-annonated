package base;

import assertion.AssertListener;
import config.EnvConfig;
import io.appium.java_client.InteractsWithApps;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import pageobjects.context.ScreenContext;
import server.AppiumServer;
import support.actions.PageUtils;
import support.actions.ThreadActions;

@Slf4j
@Listeners({TestListener.class, AssertListener.class})
public class BaseTest {

    @BeforeSuite(alwaysRun = true)
    public void startAppiumServer() {
        AppiumServer.start();
    }

    @AfterSuite(alwaysRun = true)
    public void stopAppiumServer() {
        AppiumServer.stop();
    }

    @BeforeMethod(alwaysRun = true)
    public void createDriverAndLaunchApp() throws InterruptedException {
        DriverManager.initDriver(null);

        if (EnvConfig.getInstance().getPlatform() == Platform.ANDROID) {
            ((AndroidDriver) DriverManager.getDriver()).pressKey(new KeyEvent().withKey(AndroidKey.HOME));
            Thread.sleep(3000);
        }
        ((InteractsWithApps) DriverManager.getDriver()).activateApp(EnvConfig.getInstance().getAppIdentifier());
    }

    @AfterMethod(alwaysRun = true)
    public void terminateApp() {
        if (TestListener.getRemainingCount() != 0)
            ((InteractsWithApps) DriverManager.getDriver()).terminateApp(EnvConfig.getInstance().getAppIdentifier());

        PageUtils.cleanup();
        ThreadActions.cleanup();
        ScreenContext.clear();
    }
}
