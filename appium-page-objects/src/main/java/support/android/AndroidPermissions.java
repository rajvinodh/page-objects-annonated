package support.android;

import base.DriverManager;
import com.google.common.collect.ImmutableMap;
import config.EnvConfig;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.WebDriverException;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Slf4j
public class AndroidPermissions {
    public List<String> getAppPermission() {
        return getAppPermission(EnvConfig.getInstance().getAppIdentifier());
    }

    public List<String> getAppPermission(String packageName) {
        Object result = DriverManager.getDriver()
                .executeScript("mobile: getPermissions",
                        ImmutableMap.of(
                                "appPackage",
                                packageName));


        if (Objects.requireNonNull(result) instanceof List<?> tempList) {
            return tempList.stream()
                    .filter(String.class::isInstance)
                    .map(String.class::cast)
                    .toList();
        }
        throw new IllegalStateException("Unexpected executeScript [mobile: getPermissions] result type: " + result.getClass());
    }

    public void grantPermission(String permission) {
        grantPermission(EnvConfig.getInstance().getAppIdentifier(), permission);
    }

    public void grantPermission(String packageName, String permission) {
        try {
            DriverManager.getDriver()
                    .executeScript("mobile: shell",
                            ImmutableMap.of("command", "pm",
                                    "args", Arrays.asList("grant", packageName, permission),
                                    "includeStderr", true));
            log.info("Granted [{}] permission", permission);
        } catch (WebDriverException webDriverException) {
            /* some permission will not have access, so ignoring the exception as it is expected. */
            log.trace("[{}] may not have access, so ignoring the exception as it is expected.", permission);
        }
    }


    public void revokePermission(String packageName, String permission) {
        try {
            DriverManager.getDriver()
                    .executeScript("mobile: shell",
                            ImmutableMap.of("command", "pm",
                                    "args", Arrays.asList("revoke", packageName, permission),
                                    "includeStderr", true));
            log.info("Revoked [{}] permission", permission);
        } catch (WebDriverException webDriverException) {
            /* some permission will not have access, so ignoring the exception as it is expected. */
            log.trace("[{}] may not have access, so ignoring the exception as it is expected.", permission);
        }

    }

    public void revokePermission(String permission) {
        revokePermission(EnvConfig.getInstance().getAppIdentifier(), permission);
    }

    public void revokePermissions(List<String> permissionsToRevoke) {
        for (String permission : permissionsToRevoke) {
            revokePermission(permission);
        }
    }

    public void grantPermissions(List<String> permissionsToGrant, List<String> permissionsToIgnore) {
        grantPermissions(EnvConfig.getInstance().getAppIdentifier(), permissionsToGrant, permissionsToIgnore);
    }

    public void grantPermissions(String packageName, List<String> permissionsToGrant, List<String> permissionsToIgnore) {
        for (String permission : permissionsToGrant) {
            if (permissionsToIgnore != null && permissionsToIgnore.contains(permission)) {
                log.warn("Ignoring [{}] permission as requested", permission);
                continue;
            }
            grantPermission(packageName, permission);
        }
    }
}

