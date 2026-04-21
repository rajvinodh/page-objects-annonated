package support.android;

import base.DriverManager;
import com.google.common.collect.ImmutableMap;
import lombok.extern.slf4j.Slf4j;
import support.IHelpers;

import java.util.Arrays;

@Slf4j
public class AndroidAppData {

    public void shellClear(String appPackage) {
        log.info(String.format("[mobile: shell pm clear %s] app clearing", appPackage));
        DriverManager.getDriver().executeScript("mobile: shell", ImmutableMap.of(
                "command", "pm",
                "args", Arrays.asList("clear", appPackage),
                "includeStderr", true
        ));
    }

    public void clear(String appPackage) {
        log.info(String.format("[mobile: clearApp %s] app clearing", appPackage));
        DriverManager.getDriver().executeScript("mobile: clearApp", ImmutableMap.of(
                "appId", appPackage
        ));
    }
}
