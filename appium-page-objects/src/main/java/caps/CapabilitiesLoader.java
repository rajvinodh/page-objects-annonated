package caps;

import config.EnvConfig;
import base.Platform;
import config.SessionConfig;
import config.TestSpecificConfig;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

@Slf4j
public final class CapabilitiesLoader {
    private static final String SESSION_FILE        = "config/session.json";
    private static final String CLIENT_SESSION_FILE = "config/client_session.json";
    private static final String TEST_SPECIFIC_FILE  = "config/test_specific_session.json";

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private static final Map<Platform, String> PLATFORM_NAMES = Map.of(
            Platform.ANDROID, "Android",
            Platform.IOS,     "iOS"
    );
    private static final Map<Platform, String> AUTOMATION_NAMES = Map.of(
            Platform.ANDROID, "UiAutomator2",
            Platform.IOS,     "XCUITest"
    );

    private static final List<String> MANDATORY_COMMON  = List.of("appium:newCommandTimeout");
    private static final List<String> MANDATORY_ANDROID = List.of("appium:appActivity", "appium:appPackage");
    private static final List<String> MANDATORY_IOS = List.of("appium:bundleId");


    private CapabilitiesLoader() {}

    public static Map<String, Object> load() {
        return load(null);
    }

    public static Map<String, Object> load(String testKey) {
        log.info("Loading capabilities for platform: {}", EnvConfig.getInstance().getPlatform());

        // Layer 1: session.json (required)
        SessionConfig session = parseRequired();
        PlatformCapabilities merged = extractPlatform(session, SESSION_FILE);

        // Layer 2: client_session.json (optional)
        SessionConfig clientSession = parseOptional(CLIENT_SESSION_FILE, SessionConfig.class);
        if (clientSession != null) {
            PlatformCapabilities clientCaps = extractPlatform(clientSession, CLIENT_SESSION_FILE);
            log.debug("Merging client_session.json caps");
            merged.mergeFrom(clientCaps);
        }

        // Layer 3: test_specific_session.json[key] (optional)
        if (testKey != null && !testKey.isBlank()) {
            TestSpecificConfig testSpecific = parseOptional(TEST_SPECIFIC_FILE, TestSpecificConfig.class);
            if (testSpecific != null) {
                if (!testSpecific.hasEntry(testKey)) {
                    throw new IllegalArgumentException(
                            "Test key '" + testKey + "' not found in " + TEST_SPECIFIC_FILE);
                }
                PlatformCapabilities testCaps = extractPlatform(
                        testSpecific.getEntry(testKey),
                        TEST_SPECIFIC_FILE + "[" + testKey + "]");
                log.debug("Merging test_specific_session.json key='{}' caps", testKey);
                merged.mergeFrom(testCaps);
            }
        }

        // Auto-inject platformName + automationName
        merged.set("appium:platformName",   PLATFORM_NAMES.get(EnvConfig.getInstance().getPlatform()));
        merged.set("appium:automationName", AUTOMATION_NAMES.get(EnvConfig.getInstance().getPlatform()));
        log.debug("Injected appium:platformName='{}', appium:automationName='{}'",
                PLATFORM_NAMES.get(EnvConfig.getInstance().getPlatform()), AUTOMATION_NAMES.get(EnvConfig.getInstance().getPlatform()));

        // Validate mandatory caps
        validateMandatory(merged);

        if (EnvConfig.getInstance().getPlatform() == Platform.ANDROID)
            EnvConfig.getInstance().setAppIdentifier((String) merged.get("appium:appPackage"));
        else if (EnvConfig.getInstance().getPlatform() == Platform.IOS)
            EnvConfig.getInstance().setAppIdentifier((String) merged.get("appium:bundleId"));

        appState(merged);

        // Seal — no further modifications
        merged.seal();

        log.info("Final capabilities for [{}]: {}", EnvConfig.getInstance().getPlatform(), merged);
        return merged.asMap();
    }

    private static void validateMandatory(PlatformCapabilities caps) {
        for (String key : MANDATORY_COMMON) {
            if (!caps.has(key)) {
                throw new MissingCapabilityException(key, SESSION_FILE);
            }
        }
        if (EnvConfig.getInstance().getPlatform() == Platform.ANDROID) {
            for (String key : MANDATORY_ANDROID) {
                if (!caps.has(key)) {
                    throw new MissingCapabilityException(key, SESSION_FILE);
                }
            }
        }

        if (EnvConfig.getInstance().getPlatform() == Platform.IOS) {
            for (String key : MANDATORY_IOS) {
                if (!caps.has(key)) {
                    throw new MissingCapabilityException(key, SESSION_FILE);
                }
            }
        }
    }

    private static PlatformCapabilities extractPlatform(SessionConfig config,
                                                         String sourceFile) {
        PlatformCapabilities caps = switch (EnvConfig.getInstance().getPlatform()) {
            case ANDROID -> config.getAndroid();
            case IOS     -> config.getIos();
        };
        if (caps == null) {
            throw new MissingCapabilityException(
                    "Platform block '" + EnvConfig.getInstance().getPlatform().name().toLowerCase() + "' is missing in "
                    + sourceFile + ". At least one platform must be defined.");
        }
        return caps;
    }

    private static SessionConfig parseRequired() {
        try (InputStream is = getResource(SESSION_FILE)) {
            if (is == null) {
                throw new MissingCapabilityException(
                        "Required config file not found on classpath: " + SESSION_FILE);
            }
            return MAPPER.readValue(is, SessionConfig.class);
        } catch (IOException e) {
            throw new MissingCapabilityException("Failed to parse " + SESSION_FILE + ": " + e.getMessage(), e);
        }
    }

    private static <T> T parseOptional(String classpathResource, Class<T> type) {
        try (InputStream is = getResource(classpathResource)) {
            if (is == null) {
                log.debug("Optional config file not found, skipping: {}", classpathResource);
                return null;
            }
            return MAPPER.readValue(is, type);
        } catch (IOException e) {
            throw new MissingCapabilityException("Failed to parse " + classpathResource + ": " + e.getMessage(), e);
        }
    }

    private static void appState(PlatformCapabilities caps) {
        if(EnvConfig.getInstance().isDevMode()) {
            caps.set("appium:noReset", true);
        } else {
            caps.set("appium:fullReset", true);
            caps.set("appium:app", EnvConfig.getInstance().getAppPath());
        }

        if (EnvConfig.getInstance().getPlatform() == Platform.ANDROID) {
            caps.set("appium:forceAppLaunch", true);
            caps.set("appium:shouldTerminateApp", true);
            caps.set("appium:unicodeKeyboard", true);
            caps.set("appium:mockLocationApp", "");
        }

        caps.set("appium:autoLaunch", false);
    }

    private static InputStream getResource(String path) {
        return CapabilitiesLoader.class.getClassLoader().getResourceAsStream(path);
    }

}
