package support;

import base.DriverManager;
import io.appium.java_client.remote.SupportsContextSwitching;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Set;

public interface IAppContext {
    Logger log = LoggerFactory.getLogger(IAppContext.class);

    default void switchContext(String contextType) {
        Set<String> contextNames = ((SupportsContextSwitching) DriverManager.getDriver()).getContextHandles();
        log.info("Following are the context: {}", contextNames);
        for (String contextName : contextNames) {
            if (contextName.contains(contextType)) {
                log.trace("Switching to [{}] context", contextName);
                ((SupportsContextSwitching) DriverManager.getDriver()).context(contextName);
                return;
            }
        }
        throw new IllegalStateException(String.format("Unable to switch to %s context, Available contexts: %s", contextType, contextNames));
    }

    default void switchToWebView() {
        switchContext("WEBVIEW");
    }

    default void switchToNativeView() {
        switchContext("NATIVE");
    }

}
