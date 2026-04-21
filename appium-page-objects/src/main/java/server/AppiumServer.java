package server;

import base.Platform;
import config.EnvConfig;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServerHasNotBeenStartedLocallyException;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.service.local.flags.GeneralServerFlag;
import io.appium.java_client.service.local.flags.ServerArgument;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.time.Duration;
import java.util.Map;

@SuppressWarnings("java:S3776")
@Slf4j
public final class AppiumServer {
    private static AppiumDriverLocalService appiumService;

    private AppiumServer() {}

    public static void start() {
        if (isRunning()) {
            log.warn("Appium server is already running on {}", appiumService.getUrl());
            return;
        }

        log.info("Starting Appium server ");

        final AppiumServiceBuilder appiumServiceBuilder = new AppiumServiceBuilder()
                .usingAnyFreePort()
                .withLogFile(new File("./appium.log"))
                .withTimeout(Duration.ofMinutes(1));

        if(!EnvConfig.getInstance().getServerArgs().getServerArgs().isEmpty()) {
            for (ServerArgument serverArgument : EnvConfig.getInstance().getServerArgs().getServerArgs()) {
                log.info("Appium server argument is {}", serverArgument.getArgument());
                appiumServiceBuilder.withArgument(serverArgument);
            }
        }

        if(!EnvConfig.getInstance().getServerArgs().getServerKeyMap().isEmpty()) {
            for (Map.Entry<RuntimeServerArgument, String> entry :
                    EnvConfig.getInstance().getServerArgs().getServerKeyMap().entrySet()) {
                log.info("Appium server key-value argument: {} = {}", entry.getKey().getArgument(), entry.getValue());
                appiumServiceBuilder.withArgument(entry.getKey(), entry.getValue());
            }
        }

        if (EnvConfig.getInstance().getPlatform() == Platform.ANDROID) {
            appiumServiceBuilder.withArgument(GeneralServerFlag.USE_DRIVERS, "uiautomator2");
            if (!EnvConfig.getInstance().getServerArgs().getAndroidPlugins().isEmpty()) {
                appiumServiceBuilder.withArgument(GeneralServerFlag.USE_PLUGINS,
                        EnvConfig.getInstance().getServerArgs().getAndroidPluginsAsText());
            }

            if(!EnvConfig.getInstance().getServerArgs().getAndroidPluginsArguments().isEmpty()) {
                for (Map.Entry<RuntimeServerArgument, String> entry :
                        EnvConfig.getInstance().getServerArgs().getAndroidPluginsArguments().entrySet()) {
                    log.info("Appium server Android plugin key-value argument: {} = {}", entry.getKey().getArgument(), entry.getValue());
                    appiumServiceBuilder.withArgument(entry.getKey(), entry.getValue());
                }
            }
        } else if (EnvConfig.getInstance().getPlatform() == Platform.IOS) {
            appiumServiceBuilder.withArgument(GeneralServerFlag.USE_DRIVERS, "xcuitest");
            if (!EnvConfig.getInstance().getServerArgs().getAndroidPlugins().isEmpty()) {
                appiumServiceBuilder.withArgument(GeneralServerFlag.USE_PLUGINS,
                        EnvConfig.getInstance().getServerArgs().getAndroidPluginsAsText());
            }

            if(!EnvConfig.getInstance().getServerArgs().getAndroidPluginsArguments().isEmpty()) {
                for (Map.Entry<RuntimeServerArgument, String> entry :
                        EnvConfig.getInstance().getServerArgs().getAndroidPluginsArguments().entrySet()) {
                    log.info("Appium server IOS plugin key-value argument: {} = {}", entry.getKey().getArgument(), entry.getValue());
                    appiumServiceBuilder.withArgument(entry.getKey(), entry.getValue());
                }
            }
        }

        appiumService = AppiumDriverLocalService.buildService(appiumServiceBuilder);
        appiumService.start();
        appiumService.clearOutPutStreams();

        if (!appiumService.isRunning()) {
            throw new AppiumServerHasNotBeenStartedLocallyException("An appium server node is not started!");
        }

        EnvConfig.getInstance().setAppiumUrl(appiumService.getUrl());
        log.info("Appium server started successfully at {}", appiumService.getUrl());
    }

    public static void stop() {
        if (!isRunning()) {
            log.warn("Appium server is not running — nothing to stop.");
            return;
        }
        log.info("Stopping Appium server at {}", appiumService.getUrl());
        appiumService.stop();
        log.info("Appium server stopped.");
    }

    public static boolean isRunning() {
        return appiumService != null && appiumService.isRunning();
    }
}