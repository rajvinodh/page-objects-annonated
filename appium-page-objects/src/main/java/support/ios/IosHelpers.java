package support.ios;

import base.DriverManager;
import com.google.common.collect.ImmutableMap;
import config.EnvConfig;
import io.appium.java_client.InteractsWithApps;
import io.appium.java_client.ios.IOSDriver;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriverException;
import support.IHelpers;

import java.util.List;

@Slf4j
public class IosHelpers implements IHelpers {

    @Override
    public void keyPadTyping(Character character) {
        if (!((IOSDriver) DriverManager.getDriver()).isKeyboardShown()) {
            throw new WebDriverException("Key board not up, so typing using keypad wont happen");
        }

        DriverManager.getDriver().findElement(By.id(String.valueOf(character))).click();
    }

    public void clearAppData(List<String> permissionsToIgnore) {
        log.info("Removing IOS app : {}", EnvConfig.getInstance().getAppIdentifier());
        ((InteractsWithApps) DriverManager.getDriver()).removeApp(EnvConfig.getInstance().getAppIdentifier());

        log.info("Installing IOS app from path [{}]", EnvConfig.getInstance().getAppPath());
        DriverManager.getDriver().executeScript("mobile: installApp", ImmutableMap.of(
                "command", EnvConfig.getInstance().getAppPath()));
    }
}
