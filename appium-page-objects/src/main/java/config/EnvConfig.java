package config;

import base.Platform;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import server.AppiumServerArgs;
import support.Constants;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.SerializationFeature;
import tools.jackson.databind.json.JsonMapper;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Properties;

@Slf4j
@Getter
public final class EnvConfig {

    private static final String SERVER_ARGS_FILE = "config/server_args.json";
    private static final ObjectMapper MAPPER = JsonMapper.builder().enable(SerializationFeature.INDENT_OUTPUT).build();

    private static volatile EnvConfig INSTANCE;

    public static EnvConfig getInstance() {
      if (INSTANCE == null) {
          synchronized (EnvConfig.class) {
              INSTANCE = new EnvConfig();
          }
      }
      return INSTANCE;
    }

    private final AppiumServerArgs serverArgs;
    private final String appPath;

    private final Platform platform;
    private final boolean mock;
    private final boolean devMode;
    private final boolean staleLog;

    @Setter
    private URL appiumUrl;

    @Setter
    private String appIdentifier;

    private EnvConfig() {
        Properties fileProps = loadPropertiesFile();
        this.serverArgs = loadServerArgs();
        this.platform  = Platform.fromString(resolve("platform",  fileProps, "android"));
        this.mock      = Boolean.parseBoolean(resolve("mock",      fileProps, Constants.FALSE));
        this.devMode   = Boolean.parseBoolean(resolve("devMode",   fileProps, Constants.FALSE));
        this.staleLog  = Boolean.parseBoolean(resolve("staleLog",  fileProps, Constants.FALSE));
        // appPath is only required when devMode=false (installing a fresh build).
        // In devMode the app is already on the device — skip path resolution.
        this.appPath  = devMode ? null : getBuildPath(fileProps);
        printEnv();
    }

    private void printEnv() {
        log.info("  Test Environment Configuration");
        log.info("  platform      : {}", platform);
        log.info("  mock          : {}", mock);
        log.info("  devMode      : {}", devMode);
        log.info("  staleLog      : {}", staleLog);
        log.info("  appPath      : {}", appPath);

        if (serverArgs != null) {
            log.info("  serverArgs :\n{}", MAPPER.writerWithDefaultPrettyPrinter().writeValueAsString(serverArgs));
        }
    }

    private static AppiumServerArgs loadServerArgs() {
        try (InputStream is = EnvConfig.class.getClassLoader().getResourceAsStream(SERVER_ARGS_FILE)) {
            if (is == null) {
                log.debug("{} not found on classpath — skipping server args.", SERVER_ARGS_FILE);
                return new AppiumServerArgs();
            }
            AppiumServerArgs args = MAPPER.readValue(is, AppiumServerArgs.class);
            log.debug("{} loaded successfully.", SERVER_ARGS_FILE);
            return args;
        } catch (IOException e) {
            log.warn("Failed to read {}: {} — using empty server args.", SERVER_ARGS_FILE, e.getMessage());
            return new AppiumServerArgs();
        }
    }

    private static Properties loadPropertiesFile() {
        Properties props = new Properties();
        try (InputStream is = EnvConfig.class
                .getClassLoader()
                .getResourceAsStream("env.properties")) {
            if (is == null) {
                log.warn("env.properties not found on classpath — relying on -D system properties.");
            } else {
                props.load(is);
                log.debug("env.properties loaded successfully.");
            }
        } catch (IOException e) {
            log.warn("Failed to read env.properties: {} — relying on -D system properties.", e.getMessage());
        }
        return props;
    }

    private static String resolve(String key, Properties fileProps, String defaultValue) {
        String systemValue = System.getProperty(key);
        if (systemValue != null && !systemValue.isBlank()) {
            log.debug("Property '{}' resolved from system property: {}", key, systemValue);
            return systemValue.trim();
        }
        String fileValue = fileProps.getProperty(key);
        if (fileValue != null && !fileValue.isBlank()) {
            log.debug("Property '{}' resolved from env.properties: {}", key, fileValue);
            return fileValue.trim();
        }
        if (defaultValue != null && !defaultValue.isBlank()) {
            throw new IllegalStateException(String.format("Property '%s' is empty", key));
        }
        log.debug("Property '{}' not set — using default: {}", key, defaultValue);
        return defaultValue;
    }

    private static String getBuildPath(Properties fileProps) {
        String appPath = resolve("appPath", fileProps, null);
        File file = new File(appPath);
        if (!file.exists()) {
            file = new File(System.getProperty("user.dir") + File.separator + appPath);
            if (!file.exists()) {
                throw new IllegalStateException(String.format("File path [%s] given is incorrect", appPath));
            }
        }
        return file.getAbsolutePath();
    }
}
